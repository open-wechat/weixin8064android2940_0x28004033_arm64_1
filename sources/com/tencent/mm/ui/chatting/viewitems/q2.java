package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes7.dex */
public class q2 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a2 f192145a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192146b;

    public q2(h2 h2Var, a2 a2Var, nx4.c cVar) {
        this.f192145a = a2Var;
        this.f192146b = cVar;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        Bitmap bitmap = bVar.f439715d;
        if (bitmap != null) {
            this.f192145a.f190520r.getViewTreeObserver().addOnPreDrawListener(new p2(this, bitmap));
        }
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
