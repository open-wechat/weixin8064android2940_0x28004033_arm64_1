package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class j8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f98070e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ od f98071f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(c75.s0 s0Var, LinearLayout linearLayout, od odVar) {
        super(0);
        this.f98069d = s0Var;
        this.f98070e = linearLayout;
        this.f98071f = odVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewN = this.f98069d.n(R.id.jdk);
        ViewGroup viewGroup = viewN instanceof ViewGroup ? (ViewGroup) viewN : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.f98070e);
        }
        this.f98071f.f98493r = null;
        return oh5.f0.f319900a;
    }
}
