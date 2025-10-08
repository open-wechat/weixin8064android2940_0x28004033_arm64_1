package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import wq4.al2;
import wq4.rv1;
import wq4.xu4;
import wq4.ym2;

/* loaded from: classes2.dex */
public final class x8 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ rv1 f125301a;

    /* renamed from: b */
    public final /* synthetic */ FinderFeedLiveNoticeView f125302b;

    /* renamed from: c */
    public final /* synthetic */ String f125303c;

    public x8(rv1 rv1Var, FinderFeedLiveNoticeView finderFeedLiveNoticeView, String str) {
        this.f125301a = rv1Var;
        this.f125302b = finderFeedLiveNoticeView;
        this.f125303c = str;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            lf0.g gVar = new lf0.g();
            gVar.s("source_type", 4);
            rv1 rv1Var = this.f125301a;
            xu4 xu4Var = (xu4) rv1Var.getCustom(10);
            boolean z17 = false;
            gVar.s("pay_type", Integer.valueOf((xu4Var == null || !xu4Var.getBoolean(0)) ? 0 : 1));
            String string = rv1Var.getString(8);
            if (string != null) {
                if (string.length() > 0) {
                    z17 = true;
                }
            }
            gVar.s("page_type", z17 ? "get_ticket" : "");
            FinderFeedLiveNoticeView finderFeedLiveNoticeView = this.f125302b;
            Context context = finderFeedLiveNoticeView.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            al2 al2VarJ3 = ((jz) d05.z.f207384a.a((MMActivity) context).a(jz.class)).J3();
            lf0.g gVar2 = new lf0.g();
            gVar2.o("notice_type", 1);
            ym2 ym2VarA = md2.o.a(rv1Var);
            gVar2.h("coupon_id", ym2VarA != null ? ym2VarA.getString(1) : null);
            bv4.m mVarC = bv4.n0.c(y00.w0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            y00.w0 w0Var = (y00.w0) mVarC;
            yc2.n4 n4Var = yc2.n4.f434172e;
            String str = this.f125303c;
            String strValueOf = String.valueOf(al2VarJ3.getInteger(5));
            String string2 = rv1Var.getString(3);
            y00.w0.f4(w0Var, n4Var, str, 0L, 0, strValueOf, null, null, null, null, string2 == null ? "" : string2, gVar.toString(), rv1Var.getString(4), gVar2.toString(), finderFeedLiveNoticeView.f123306o, al2VarJ3.getInteger(5), null, 33248, null);
            fk2.i0 i0Var = fk2.i0.f230361a;
            FinderItem finderItemH = cl2.k.f24702a.h(finderFeedLiveNoticeView.f123306o);
            String string3 = rv1Var.getString(4);
            fk2.i0.e(i0Var, al2VarJ3, finderItemH, 82, string3 == null ? "" : string3, 0, 16, null);
        }
    }
}
