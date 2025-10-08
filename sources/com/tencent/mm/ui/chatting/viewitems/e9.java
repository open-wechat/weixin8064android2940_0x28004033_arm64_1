package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class e9 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f190880a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j9 f190881b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f190882c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f190883d;

    public e9(ImageView imageView, j9 j9Var, View view, String str) {
        this.f190880a = imageView;
        this.f190881b = j9Var;
        this.f190882c = view;
        this.f190883d = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new d9((Bitmap) obj, this.f190880a, this.f190881b, this.f190882c, this.f190883d));
    }
}
