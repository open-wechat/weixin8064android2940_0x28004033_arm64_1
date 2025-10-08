package com.tencent.mm.ui.chatting.component;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class gk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kk f187458d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk(kk kkVar) {
        super(0);
        this.f187458d = kkVar;
    }

    @Override // di5.a
    public Object invoke() {
        View rootView = ((n8) ((hx4.k0) this.f187458d.f186947d.f315255c.a(hx4.k0.class))).f187816e.getRootView();
        kotlin.jvm.internal.o.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        return ((ViewGroup) rootView).findViewById(R.id.bkk);
    }
}
