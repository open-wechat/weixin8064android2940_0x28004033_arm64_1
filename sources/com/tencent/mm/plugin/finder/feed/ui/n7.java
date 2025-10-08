package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes3.dex */
public final class n7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAnchorCommentManagerUI f104558d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(FinderLiveAnchorCommentManagerUI finderLiveAnchorCommentManagerUI) {
        super(1);
        this.f104558d = finderLiveAnchorCommentManagerUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        int i16 = FinderLiveAnchorCommentManagerUI.G;
        FinderLiveAnchorCommentManagerUI finderLiveAnchorCommentManagerUI = this.f104558d;
        finderLiveAnchorCommentManagerUI.getClass();
        if (!(str == null || str.length() == 0)) {
            qb2.d4 d4Var = qb2.d4.f334257a;
            AppCompatActivity context = finderLiveAnchorCommentManagerUI.getContext();
            tb2.e eVar = new tb2.e(null, 1, null);
            AppCompatActivity context2 = finderLiveAnchorCommentManagerUI.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            qb2.d4.k(d4Var, context, eVar, false, str, ((jz) ((pp2.k9) d05.z.f207384a.a(context2).c(pp2.k9.class))).J3(), false, null, 96, null);
        }
        return oh5.f0.f319900a;
    }
}
