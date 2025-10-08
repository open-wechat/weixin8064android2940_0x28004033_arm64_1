package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class oj0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f107735d;

    /* renamed from: e */
    public final /* synthetic */ mk0 f107736e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj0(ViewGroup viewGroup, mk0 mk0Var) {
        super(0);
        this.f107735d = viewGroup;
        this.f107736e = mk0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Context context = this.f107735d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        mk0 mk0Var = this.f107736e;
        ne2.h hVar = new ne2.h(context, mk0Var, mk0Var, mk0Var);
        w52.g gVar = hVar.f111735g;
        Context context2 = gVar.f389040a;
        gVar.f389043d.setBackgroundDrawable(context2.getResources().getDrawable(R.drawable.aji));
        gVar.f389049j.setTextColor(context2.getResources().getColor(R.color.BW_100_Alpha_0_8));
        gVar.f389050k.setTextColor(context2.getResources().getColor(R.color.BW_100_Alpha_0_8));
        gVar.f389051l.setTextColor(context2.getResources().getColor(R.color.BW_100_Alpha_0_5));
        gVar.f389046g.setBackground(context2.getResources().getDrawable(R.drawable.a6z));
        gVar.f389047h.setIconColor(context2.getResources().getColor(R.color.BW_100_Alpha_0_8));
        return hVar;
    }
}
