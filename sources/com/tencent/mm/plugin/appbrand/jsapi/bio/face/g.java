package com.tencent.mm.plugin.appbrand.jsapi.bio.face;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.utils.y4;
import com.tencent.mm.plugin.facedetect.model.k0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes8.dex */
public class g implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ boolean f75408a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.nfc.e f75409b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75410c;

    /* renamed from: d */
    public final /* synthetic */ int f75411d;

    /* renamed from: e */
    public final /* synthetic */ h f75412e;

    public g(h hVar, boolean z16, com.tencent.mm.plugin.appbrand.jsapi.nfc.e eVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f75412e = hVar;
        this.f75408a = z16;
        this.f75409b = eVar;
        this.f75410c = lVar;
        this.f75411d = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.JsApiStartFaceAction", "onResult", null);
        if (this.f75408a) {
            ((y4) this.f75409b).a(true);
        }
        h hVar = this.f75412e;
        int i18 = this.f75411d;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75410c;
        if (intent == null) {
            m2.e("MicroMsg.JsApiStartFaceAction", "mmOnActivityResult NULL data, appId[%s], callbackId[%d]", lVar.getAppId(), Integer.valueOf(i18));
            h.C(hVar, lVar, i18, null, "fail:internal error");
            return true;
        }
        int iA = k0.a(intent.getIntExtra("err_code", 0));
        int intExtra = intent.getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        int intExtra2 = intent.getIntExtra("countFace", 0);
        long longExtra = intent.getLongExtra("totalTime", 0L);
        int intExtra3 = intent.getIntExtra("err_type", 6);
        m2.j("MicroMsg.JsApiStartFaceAction", "errCode:%s\uff0cscene:%s,countFace:%s,totalTime:%s,errorType:%s", Integer.valueOf(iA), Integer.valueOf(intExtra), Integer.valueOf(intExtra2), Long.valueOf(longExtra), Integer.valueOf(intExtra3));
        if (i16 != 63) {
            return false;
        }
        m2.j("MicroMsg.JsApiStartFaceAction", "REQUEST_FACE_VERIFY_FOR_PAY resultCode: %d", Integer.valueOf(i17));
        if (i17 == -1) {
            g0.INSTANCE.c(15711, Integer.valueOf(intExtra), 0, Integer.valueOf(intExtra2), Long.valueOf(longExtra), 3, 0, Integer.valueOf(iA));
            h.C(hVar, lVar, i18, intent.getExtras(), "ok");
            return true;
        }
        if (i17 == 1) {
            g0.INSTANCE.c(15711, Integer.valueOf(intExtra), 3, Integer.valueOf(intExtra2), Long.valueOf(longExtra), 3, Integer.valueOf(intExtra3), Integer.valueOf(iA));
            h.C(hVar, lVar, i18, intent.getExtras(), "fail");
            return true;
        }
        if (i17 != 0) {
            return true;
        }
        g0.INSTANCE.c(15711, Integer.valueOf(intExtra), 2, Integer.valueOf(intExtra2), Long.valueOf(longExtra), 3, 1, Integer.valueOf(iA));
        h.C(hVar, lVar, i18, intent.getExtras(), "cancel");
        return true;
    }
}
