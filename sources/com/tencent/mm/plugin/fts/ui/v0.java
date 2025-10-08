package com.tencent.mm.plugin.fts.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.List;
import tw4.d5;

/* loaded from: classes9.dex */
public class v0 implements gw0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FTSBaseVoiceSearchUI f129861a;

    public v0(FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI) {
        this.f129861a = fTSBaseVoiceSearchUI;
    }

    @Override // gw0.b
    public void a(String[] strArr, List list) {
        if (strArr == null || strArr.length <= 0 || si.f.f(strArr[0])) {
            return;
        }
        String str = strArr[0];
        FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f129861a;
        fTSBaseVoiceSearchUI.Q = str;
        FTSBaseVoiceSearchUI.L6(fTSBaseVoiceSearchUI);
        fTSBaseVoiceSearchUI.U.s(fTSBaseVoiceSearchUI.Q, false);
    }

    @Override // gw0.b
    public void b(List list) {
    }

    @Override // gw0.b
    public void d() {
    }

    @Override // gw0.b
    public void e(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseVoiceSearchUI", "onRecognize Finish", null);
        FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f129861a;
        FTSBaseVoiceSearchUI.L6(fTSBaseVoiceSearchUI);
        fTSBaseVoiceSearchUI.U.s(fTSBaseVoiceSearchUI.Q, false);
        fTSBaseVoiceSearchUI.Q = "";
    }

    @Override // gw0.b
    public void f(final int i16, final int i17, final int i18, long j16) {
        FTSBaseVoiceSearchUI.L6(this.f129861a);
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable(i16, i17, i18) { // from class: com.tencent.mm.plugin.fts.ui.v0$$a

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ int f129863e;

            @Override // java.lang.Runnable
            public final void run() {
                FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f129862d.f129861a;
                fTSBaseVoiceSearchUI.U.s(fTSBaseVoiceSearchUI.Q, false);
                fTSBaseVoiceSearchUI.U.q(fTSBaseVoiceSearchUI.getContext().getString(R.string.f46521y8));
                if (this.f129863e == 12) {
                    fTSBaseVoiceSearchUI.e7(fTSBaseVoiceSearchUI.getString(R.string.fh9));
                } else {
                    fTSBaseVoiceSearchUI.e7(fTSBaseVoiceSearchUI.getString(R.string.fh_));
                }
                d5 d5Var = fTSBaseVoiceSearchUI.f129607m;
                if (d5Var != null && d5Var.isShowing()) {
                    fTSBaseVoiceSearchUI.f129607m.dismiss();
                }
                fTSBaseVoiceSearchUI.b7(8);
            }
        });
    }

    @Override // gw0.b
    public void g() {
        FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f129861a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseVoiceSearchUI", "onRecordFin() onRecordFin currentState = %s", fTSBaseVoiceSearchUI.R);
        e4 e4Var = fTSBaseVoiceSearchUI.f129611p0;
        if (e4Var != null) {
            e4Var.d();
        }
    }
}
