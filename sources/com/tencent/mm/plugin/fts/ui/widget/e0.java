package com.tencent.mm.plugin.fts.ui.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class e0 extends r05.d {

    /* renamed from: r, reason: collision with root package name */
    public final s0 f129907r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f129908s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f129909t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f129910u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f129911v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f129912w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context, s0 proxy) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(proxy, "proxy");
        this.f129907r = proxy;
        this.f129908s = oh5.h.a(new d0(this, context));
        this.f129909t = oh5.h.a(new b0(this));
        this.f129910u = oh5.h.a(new x(this));
        this.f129911v = oh5.h.a(new c0(context, this));
        this.f129912w = oh5.h.a(new w(this));
    }

    @Override // r05.d, androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        oh5.g gVar = this.f129912w;
        View view = (View) ((oh5.n) gVar).getValue();
        if (view != null) {
            view.setContentDescription(getContext().getString(R.string.idl));
        }
        ((j0) ((oh5.n) this.f129911v).getValue()).f129940b = new y(this);
        View view2 = (View) ((oh5.n) gVar).getValue();
        if (view2 != null) {
            view2.setOnClickListener(new z(this));
        }
        this.f341338o = new a0(this);
    }

    @Override // r05.d
    public int x() {
        return is4.a.k(getContext()) - is4.a.b(getContext(), km.f31538e);
    }

    @Override // r05.d
    public View y() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bd7, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
