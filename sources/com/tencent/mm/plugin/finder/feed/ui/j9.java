package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes3.dex */
public final class j9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveDelManagerUI f104445d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9(FinderLiveDelManagerUI finderLiveDelManagerUI) {
        super(1);
        this.f104445d = finderLiveDelManagerUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        int i16 = FinderLiveDelManagerUI.f103566n;
        FinderLiveDelManagerUI finderLiveDelManagerUI = this.f104445d;
        finderLiveDelManagerUI.getClass();
        if (!(str == null || str.length() == 0)) {
            qb2.d4 d4Var = qb2.d4.f334257a;
            AppCompatActivity context = finderLiveDelManagerUI.getContext();
            tb2.e eVar = new tb2.e(null, 1, null);
            AppCompatActivity context2 = finderLiveDelManagerUI.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            qb2.d4.k(d4Var, context, eVar, false, str, ((jz) ((pp2.k9) d05.z.f207384a.a(context2).c(pp2.k9.class))).J3(), false, null, 96, null);
        }
        return oh5.f0.f319900a;
    }
}
