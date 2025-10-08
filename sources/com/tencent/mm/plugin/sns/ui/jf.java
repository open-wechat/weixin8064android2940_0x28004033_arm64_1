package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class jf implements k55.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsCommentFooter f159576a;

    public jf(SnsCommentFooter snsCommentFooter) {
        this.f159576a = snsCommentFooter;
    }

    @Override // k55.u
    public void a(View view, k55.t tVar, String str) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClicked", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$11");
        long jE = nt0.kc.e();
        if (tVar.f286518b == 2) {
            SnsCommentFooter snsCommentFooter = this.f159576a;
            SnsCommentFooter.h(snsCommentFooter).getText().insert(SnsCommentFooter.h(snsCommentFooter).getSelectionStart(), SnsCommentFooter.e(snsCommentFooter).getString(R.string.jo7));
            SnsCommentFooter.E(snsCommentFooter.getContext(), snsCommentFooter.getTag(), SnsCommentFooter.f(snsCommentFooter), "", 2, "", jE);
        }
        SnsMethodCalculate.markEndTimeMs("onMenuItemClicked", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$11");
    }

    @Override // k55.u
    public void b(List list, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMenuInit", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$11");
        long jE = nt0.kc.e();
        ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
        if (i16 != 8 && i16 != 1) {
            ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
            if (!mh4.l2.l()) {
                SnsCommentFooter snsCommentFooter = this.f159576a;
                list.add(new k55.t(SnsCommentFooter.e(snsCommentFooter).getString(R.string.jo7), 2));
                SnsCommentFooter.E(snsCommentFooter.getContext(), snsCommentFooter.getTag(), SnsCommentFooter.f(snsCommentFooter), "", 1, "", jE);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onMenuInit", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$11");
    }
}
