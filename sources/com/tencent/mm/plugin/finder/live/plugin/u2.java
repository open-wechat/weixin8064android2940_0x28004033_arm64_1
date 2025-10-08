package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f108486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f108487e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f108488f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(ImageView imageView, l3 l3Var, int i16) {
        super(0);
        this.f108486d = imageView;
        this.f108487e = l3Var;
        this.f108488f = i16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        this.f108486d.setImageDrawable(this.f108487e.f3734d.getContext().getResources().getDrawable(this.f108488f));
        return oh5.f0.f319900a;
    }
}
