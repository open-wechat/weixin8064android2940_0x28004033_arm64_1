package com.tencent.mm.plugin.voip.ui;

import android.util.Base64;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONArray f166938d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(JSONArray jSONArray) {
        super(1);
        this.f166938d = jSONArray;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        int i16;
        int i17;
        JSONObject it = (JSONObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = true;
        int i18 = 8;
        try {
            i16 = it.has("codec") ? it.getInt("codec") : 8;
        } catch (Exception e16) {
            m2.m("safeGetInt", "", e16);
            i16 = 8;
        }
        try {
            if (it.has("codecSize")) {
                i18 = it.getInt("codecSize");
            }
        } catch (Exception e17) {
            m2.m("safeGetInt", "", e17);
        }
        int i19 = i18;
        try {
            i17 = it.has(V2TXJSAdapterConstants.PUSHER_KEY_FPS) ? it.getInt(V2TXJSAdapterConstants.PUSHER_KEY_FPS) : 15;
        } catch (Exception e18) {
            m2.m("safeGetInt", "", e18);
            i17 = 15;
        }
        try {
        } catch (Exception e19) {
            m2.m("safeGetInt", "", e19);
        }
        int i26 = it.has("iPeriod") ? it.getInt("iPeriod") : 15;
        try {
        } catch (Exception e26) {
            m2.m("safeGetInt", "", e26);
        }
        int i27 = it.has("interval") ? it.getInt("interval") : 10;
        int i28 = i27;
        try {
        } catch (Exception e27) {
            m2.m("safeGetInt", "", e27);
        }
        int i29 = it.has("rsLevel") ? it.getInt("rsLevel") : 2;
        int i36 = i29;
        try {
            if (!it.has(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE)) {
                z16 = false;
            }
        } catch (Exception e28) {
            m2.m("safeGetInt", "", e28);
        }
        int i37 = z16 ? it.getInt(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) : 600;
        w wVar = new w(i16, i19, i17, i26, i28, i36, i37);
        this.f166938d.put(Base64.encodeToString(wVar.a(), 0));
        m2.j("MicroMsg.VoipAutomatedTestSetupShell", "add qos params " + wVar, null);
        return oh5.f0.f319900a;
    }
}
