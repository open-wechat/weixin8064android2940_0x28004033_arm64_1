package com.tencent.mm.storage;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes7.dex */
public final class w1 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.q f183850a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f183851b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f183852c;

    public w1(di5.q qVar, y0 y0Var, kotlin.jvm.internal.h0 h0Var) {
        this.f183850a = qVar;
        this.f183851b = y0Var;
        this.f183852c = h0Var;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        Bitmap bitmap;
        if (bVar == null || (bitmap = bVar.f439715d) == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new v1(this.f183850a, this.f183851b, this.f183852c, bitmap));
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
