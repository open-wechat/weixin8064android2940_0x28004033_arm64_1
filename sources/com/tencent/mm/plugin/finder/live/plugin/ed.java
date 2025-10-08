package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ed extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wc f106500d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(wc wcVar) {
        super(0);
        this.f106500d = wcVar;
    }

    @Override // di5.a
    public Object invoke() {
        wc wcVar = this.f106500d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(wcVar.f3734d.getContext());
        ViewGroup viewGroup = wcVar.f3734d;
        r1Var.g(viewGroup.getContext().getResources().getString(R.string.d_8));
        r1Var.n(viewGroup.getContext().getResources().getString(R.string.d9w));
        r1Var.j(viewGroup.getContext().getResources().getString(R.string.f46319sg));
        r1Var.l(new dd(wcVar));
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
