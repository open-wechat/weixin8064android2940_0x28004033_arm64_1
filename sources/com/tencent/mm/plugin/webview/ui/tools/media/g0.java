package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import q90.z4;
import r90.s4;
import wq4.gd;

/* loaded from: classes3.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f175720a = new g0();

    public final void a(gd gdVar, MMActivity mMActivity, int i16) {
        if (gdVar == null || mMActivity == null) {
            m2.s("MicroMsg.MPVideoShareToSns", "doShareToSns msgInfo is null", null);
            return;
        }
        Intent intent = new Intent();
        ((z4) ((s4) bv4.n0.c(s4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("createSnsMpVideoShareObject", "com.tencent.mm.feature.sns.SnsShareObjectService");
        tv0.q qVar = new tv0.q();
        qVar.f367133a = gdVar;
        SnsMethodCalculate.markEndTimeMs("createSnsMpVideoShareObject", "com.tencent.mm.feature.sns.SnsShareObjectService");
        intent.putExtra("ksnsupload_mp_video_xml", qVar.a());
        intent.putExtra("Ksnsupload_type", 19);
        intent.putExtra("need_result", true);
        oq4.l.w(mMActivity, ".plugin.sns.ui.SnsUploadUI", intent, 209, new f0(mMActivity, gdVar, i16));
    }
}
