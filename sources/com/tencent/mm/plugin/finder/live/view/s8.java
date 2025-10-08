package com.tencent.mm.plugin.finder.live.view;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class s8 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w8 f110276a;

    public s8(w8 w8Var) {
        this.f110276a = w8Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            this.f110276a.f110359a.m(bitmap);
        }
    }
}
