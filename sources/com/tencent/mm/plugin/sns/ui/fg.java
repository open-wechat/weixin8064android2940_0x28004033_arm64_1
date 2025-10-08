package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class fg implements k55.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsCommentUI f158571a;

    public fg(SnsCommentUI snsCommentUI) {
        this.f158571a = snsCommentUI;
    }

    @Override // k55.u
    public void a(View view, k55.t tVar, String str) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClicked", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$5");
        long jE = nt0.kc.e();
        if (tVar.f286518b == 2) {
            SnsCommentUI snsCommentUI = this.f158571a;
            SnsCommentUI.K6(snsCommentUI).getText().insert(SnsCommentUI.K6(snsCommentUI).getSelectionStart(), snsCommentUI.getContext().getString(R.string.jo7));
            SnsCommentFooter.E(snsCommentUI.getContext(), snsCommentUI.f157390o, false, "", 2, "", jE);
        }
        SnsMethodCalculate.markEndTimeMs("onMenuItemClicked", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$5");
    }

    @Override // k55.u
    public void b(List list, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMenuInit", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$5");
        long jE = nt0.kc.e();
        ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
        if (i16 != 8 && i16 != 1) {
            ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
            if (!mh4.l2.l()) {
                SnsCommentUI snsCommentUI = this.f158571a;
                list.add(new k55.t(snsCommentUI.getContext().getString(R.string.jo7), 2));
                if (snsCommentUI.f157390o == null) {
                    com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
                    SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
                    int i17 = snsCommentUI.f157385g;
                    SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
                    snsCommentUI.f157390o = a2VarIc.G1(i17);
                }
                SnsCommentFooter.E(snsCommentUI.getContext(), snsCommentUI.f157390o, false, "", 1, "", jE);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onMenuInit", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$5");
    }
}
