package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class kd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f98185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98186e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f98187f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(di5.a aVar, c75.s0 s0Var, FrameLayout frameLayout) {
        super(0);
        this.f98185d = aVar;
        this.f98186e = s0Var;
        this.f98187f = frameLayout;
    }

    @Override // di5.a
    public Object invoke() {
        this.f98185d.invoke();
        View viewN = this.f98186e.n(R.id.jdk);
        ViewGroup viewGroup = viewN instanceof ViewGroup ? (ViewGroup) viewN : null;
        if (viewGroup == null) {
            return null;
        }
        viewGroup.removeView(this.f98187f);
        return oh5.f0.f319900a;
    }
}
