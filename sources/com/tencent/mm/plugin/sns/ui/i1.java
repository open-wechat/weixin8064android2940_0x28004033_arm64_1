package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsFeedOwnerDeleteCommentReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;

/* loaded from: classes4.dex */
public class i1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f158741d;

    public i1(j1 j1Var) {
        this.f158741d = j1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int i17;
        String str;
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener$2");
        int itemId = menuItem.getItemId();
        j1 j1Var = this.f158741d;
        if (itemId == 0) {
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
            CharSequence charSequence = j1Var.f159554f;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
            boolean zF = com.tencent.mm.sdk.platformtools.b0.f(charSequence);
            l1 l1Var = j1Var.f159556h;
            if (zF) {
                tw4.e1.S(l1.a(l1Var), l1.a(l1Var).getString(R.string.f46332st));
                if (j1.a(j1Var) != null) {
                    String strQ0 = com.tencent.mm.sdk.platformtools.x8.q0(com.tencent.mm.plugin.sns.storage.r2.n(j1.b(j1Var).f159360d));
                    yo3.a aVar = yo3.a.INSTANCE;
                    String str2 = strQ0 + ":" + j1.a(j1Var).f405210m;
                    SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
                    SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
                    aVar.C8(4, str2, com.tencent.mm.sdk.platformtools.x8.n0(j1Var.f159554f.toString()));
                }
            } else {
                tw4.e1.S(l1.a(l1Var), l1.a(l1Var).getString(R.string.f46331ss));
            }
        } else if (itemId == 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseTimeLine", "del snsId:" + j1.b(j1Var).f159360d + " commentId:" + j1.a(j1Var), null);
            com.tencent.mm.plugin.sns.model.q2 q2Var = new com.tencent.mm.plugin.sns.model.q2(com.tencent.mm.plugin.sns.storage.r2.n(j1.b(j1Var).f159360d), com.tencent.mm.plugin.sns.storage.r2.e(j1.b(j1Var).f159360d) ? 6 : 4, j1.a(j1Var));
            rg0.j1.i();
            rg0.j1.n().f345592b.g(q2Var);
            l1 l1Var2 = j1Var.f159556h;
            l1Var2.f159710y = tw4.e1.P(l1.a(l1Var2), l1.a(l1Var2).getString(R.string.f46545yv), l1.a(l1Var2).getString(R.string.j9z), true, true, new h1(this, q2Var));
            if (j1.a(j1Var) != null) {
                i17 = j1.a(j1Var).f405210m;
                str = j1.a(j1Var).f405204d;
            } else {
                i17 = 0;
                str = "";
            }
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            SnsObject snsObject = j1.b(j1Var).snsobj;
            l0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("reportCommentDelete", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            if (snsObject != null) {
                int i18 = com.tencent.mm.sdk.platformtools.x8.D0(snsObject.Username, nt0.w1.s()) ? com.tencent.mm.sdk.platformtools.x8.D0(str, nt0.w1.s()) ? 2 : 3 : 1;
                int i19 = snsObject.CommentCount;
                int i26 = snsObject.LikeCount;
                SnsFeedOwnerDeleteCommentReportStruct snsFeedOwnerDeleteCommentReportStruct = new SnsFeedOwnerDeleteCommentReportStruct();
                snsFeedOwnerDeleteCommentReportStruct.f57648d = snsFeedOwnerDeleteCommentReportStruct.b("PublishId", pw3.x0.s0(snsObject.Id), true);
                snsFeedOwnerDeleteCommentReportStruct.f57650f = snsFeedOwnerDeleteCommentReportStruct.b("CommentId", String.valueOf(i17), true);
                snsFeedOwnerDeleteCommentReportStruct.f57651g = i18;
                snsFeedOwnerDeleteCommentReportStruct.f57649e = snsFeedOwnerDeleteCommentReportStruct.b("FriendUsername", str, true);
                snsFeedOwnerDeleteCommentReportStruct.f57654j = 1;
                snsFeedOwnerDeleteCommentReportStruct.f57652h = i26;
                snsFeedOwnerDeleteCommentReportStruct.f57653i = i19;
                snsFeedOwnerDeleteCommentReportStruct.k();
            }
            SnsMethodCalculate.markEndTimeMs("reportCommentDelete", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener$2");
    }
}
