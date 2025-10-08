package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class u9 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f192784a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z9 f192785b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f192786c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f192787d;

    public u9(ImageView imageView, z9 z9Var, View view, String str) {
        this.f192784a = imageView;
        this.f192785b = z9Var;
        this.f192786c = view;
        this.f192787d = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new t9((Bitmap) obj, this.f192784a, this.f192785b, this.f192786c, this.f192787d));
    }
}
