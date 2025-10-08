package com.tencent.mm.plugin.finder.view;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class sk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f125019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f125020e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk(kotlin.jvm.internal.h0 h0Var, Bitmap bitmap) {
        super(0);
        this.f125019d = h0Var;
        this.f125020e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        ((ImageView) this.f125019d.f292782d).setImageBitmap(this.f125020e);
        return oh5.f0.f319900a;
    }
}
