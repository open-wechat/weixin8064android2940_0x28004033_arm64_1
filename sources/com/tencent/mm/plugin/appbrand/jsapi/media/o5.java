package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class o5 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 733;
    public static final String NAME = "compressVideo";

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f77129g = new AtomicBoolean(false);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws Throwable {
        int i17;
        int i18;
        n7 n7Var;
        AtomicBoolean atomicBoolean = this.f77129g;
        n7 n7Var2 = null;
        if (atomicBoolean.get()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCompressVideo", "is compressing now", null);
            lVar.a(i16, o("fail:is compressing now"));
            return;
        }
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCompressVideo", "fail:component is null", null);
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressVideo", "fail:data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        String strOptString = jSONObject.optString("src");
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressVideo", "fail:data src is empty", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        if (!strOptString.startsWith("wxfile://")) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressVideo", "fail:src path not supported", null);
            lVar.a(i16, o("fail:src path not be supported"));
            return;
        }
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = lVar.getFileSystem();
        if (fileSystem == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressVideo", "fail:runtime fileSystem is null", null);
            lVar.a(i16, o("fail:internal error"));
            return;
        }
        com.tencent.mm.vfs.r6 absoluteFile = fileSystem.getAbsoluteFile(strOptString);
        if (absoluteFile == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressVideo", "fail:srcFile is null", null);
            lVar.a(i16, o("fail:file doesn't exist"));
            return;
        }
        String strO = absoluteFile.o();
        if (!com.tencent.mm.vfs.w6.k(strO)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressVideo", "fail:filePath is null or without exist file", null);
            lVar.a(i16, o("fail:file doesn't exist"));
            return;
        }
        if (!jSONObject.has("quality") && !jSONObject.has(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) && !jSONObject.has(V2TXJSAdapterConstants.PUSHER_KEY_FPS) && !jSONObject.has(TPReportKeys.Common.COMMON_DEVICE_RESOLUTION)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressVideo", "no quality config", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        if (!jSONObject.has("quality")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCompressVideo", "compress with advance config", null);
            float fOptDouble = (float) jSONObject.optDouble(TPReportKeys.Common.COMMON_DEVICE_RESOLUTION, 1.0d);
            float fRound = (fOptDouble <= 0.0f || fOptDouble > 1.0f) ? 1.0f : (Math.round(fOptDouble * 10.0f) * 1.0f) / 10.0f;
            o7 o7VarC = p7.c(strO);
            if (o7VarC == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressVideo", "fail:videoInfo is null", null);
                lVar.a(i16, o("fail:can't get info from video file"));
                return;
            }
            int iRound = Math.round(o7VarC.f77135e * fRound);
            int iRound2 = Math.round(o7VarC.f77136f * fRound);
            int i19 = p7.f77147a;
            int iOptInt = jSONObject.optInt(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, Math.round((i19 * 1.0f) / 1000.0f)) * 1000;
            if (iOptInt <= 0 || iOptInt >= o7VarC.f77137g) {
                iOptInt = i19;
            }
            float fOptDouble2 = (float) jSONObject.optDouble(V2TXJSAdapterConstants.PUSHER_KEY_FPS, com.tencent.mm.plugin.sight.base.d.f152657d);
            if (fOptDouble2 < 1.0f || fOptDouble2 > o7VarC.f77138h) {
                fOptDouble2 = com.tencent.mm.plugin.sight.base.d.f152657d;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCompressVideo", "ratio: %f, bitrate: %d, fps: %f", Float.valueOf(fRound), Integer.valueOf(iOptInt), Float.valueOf(fOptDouble2));
            n7 n7Var3 = (iRound == 0 || iRound2 == 0) ? new n7(strO, TAVExporter.VIDEO_EXPORT_WIDTH, TAVPlayer.VIDEO_PLAYER_WIDTH, 0, 0, iOptInt, fOptDouble2) : new n7(strO, 0, 0, iRound, iRound2, iOptInt, fOptDouble2);
            atomicBoolean.compareAndSet(false, true);
            zc1.k0.a().postToWorker(new n5(this, n7Var3, lVar, i16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCompressVideo", "compress with quality config", null);
        String strOptString2 = jSONObject.optString("quality");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCompressVideo", "quality: %s", strOptString2);
        o7 o7VarC2 = p7.c(strO);
        i17 = o7VarC2 == null ? TAVExporter.VIDEO_EXPORT_WIDTH : o7VarC2.f77135e;
        i18 = o7VarC2 == null ? TAVPlayer.VIDEO_PLAYER_WIDTH : o7VarC2.f77136f;
        strOptString2.getClass();
        switch (strOptString2) {
            case "medium":
                n7Var = new n7(strO, 0, 0, Math.round(i17 * 0.5f), Math.round(i18 * 0.5f), Math.round(p7.f77147a * 1.5f), com.tencent.mm.plugin.sight.base.d.f152657d);
                break;
            case "low":
                n7Var = new n7(strO, 0, 0, Math.round(i17 * 0.3f), Math.round(i18 * 0.3f), p7.f77147a, com.tencent.mm.plugin.sight.base.d.f152657d);
                break;
            case "high":
                n7Var = new n7(strO, 0, 0, Math.round(i17 * 0.8f), Math.round(i18 * 0.8f), Math.round(p7.f77147a * 2.0f), com.tencent.mm.plugin.sight.base.d.f152657d);
                break;
            default:
                atomicBoolean.compareAndSet(false, true);
                zc1.k0.a().postToWorker(new n5(this, n7Var2, lVar, i16));
        }
        n7Var2 = n7Var;
        atomicBoolean.compareAndSet(false, true);
        zc1.k0.a().postToWorker(new n5(this, n7Var2, lVar, i16));
    }
}
