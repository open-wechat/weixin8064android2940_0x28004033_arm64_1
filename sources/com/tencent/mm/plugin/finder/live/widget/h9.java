package com.tencent.mm.plugin.finder.live.widget;

import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public final class h9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p9 f111966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f111967e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(p9 p9Var, di5.a aVar) {
        super(0);
        this.f111966d = p9Var;
        this.f111967e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        p9 p9Var = this.f111966d;
        kotlinx.coroutines.q2 q2Var = p9Var.f112807q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        p9Var.f112795e.setVisibility(4);
        RelativeLayout relativeLayout = p9Var.f112791a;
        relativeLayout.animate().translationY(com.tencent.mm.ui.nk.b(relativeLayout.getContext()).y).setDuration(200L).setListener(new f9(this.f111967e)).start();
        relativeLayout.postDelayed(new g9(p9Var), 200L);
        kotlinx.coroutines.q2 q2Var2 = p9Var.f112807q;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
