package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class jd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f98085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f98087f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ od f98088g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd(di5.a aVar, c75.s0 s0Var, FrameLayout frameLayout, od odVar) {
        super(0);
        this.f98085d = aVar;
        this.f98086e = s0Var;
        this.f98087f = frameLayout;
        this.f98088g = odVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f98085d.invoke();
        View viewN = this.f98086e.n(R.id.jdk);
        ViewGroup viewGroup = viewN instanceof ViewGroup ? (ViewGroup) viewN : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.f98087f);
        }
        this.f98088g.f98493r = null;
        return oh5.f0.f319900a;
    }
}
