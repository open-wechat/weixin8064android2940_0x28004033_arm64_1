package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class t2 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f108344a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f108345b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f108346c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f108347d;

    public t2(ImageView imageView, int i16, String str, l3 l3Var) {
        this.f108344a = imageView;
        this.f108345b = i16;
        this.f108346c = str;
        this.f108347d = l3Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new s2((Bitmap) obj, this.f108344a, this.f108345b, this.f108346c, this.f108347d));
    }
}
