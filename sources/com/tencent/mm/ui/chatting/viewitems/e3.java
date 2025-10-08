package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes7.dex */
public class e3 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a2 f190864a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nx4.c f190865b;

    public e3(t2 t2Var, a2 a2Var, nx4.c cVar) {
        this.f190864a = a2Var;
        this.f190865b = cVar;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        Bitmap bitmap = bVar.f439715d;
        if (bitmap != null) {
            this.f190864a.f190520r.getViewTreeObserver().addOnPreDrawListener(new d3(this, bitmap));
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
