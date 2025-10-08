package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class mo implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsStrangerCommentDetailUI f159933a;

    public mo(SnsStrangerCommentDetailUI snsStrangerCommentDetailUI) {
        this.f159933a = snsStrangerCommentDetailUI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$4");
        if (i16 == 0) {
            SnsStrangerCommentDetailUI snsStrangerCommentDetailUI = this.f159933a;
            if (SnsStrangerCommentDetailUI.L6(snsStrangerCommentDetailUI).r2()) {
                nt0.b2.C0(SnsStrangerCommentDetailUI.L6(snsStrangerCommentDetailUI));
                SnsStrangerCommentDetailUI.L6(snsStrangerCommentDetailUI).r3();
                ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
            } else {
                nt0.b2.i0(SnsStrangerCommentDetailUI.L6(snsStrangerCommentDetailUI));
                SnsStrangerCommentDetailUI.L6(snsStrangerCommentDetailUI).H2();
                ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$4");
    }
}
