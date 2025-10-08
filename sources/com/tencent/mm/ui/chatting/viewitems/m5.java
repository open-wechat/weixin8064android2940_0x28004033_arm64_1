package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes7.dex */
public class m5 implements xu0.h {

    /* renamed from: a */
    public final /* synthetic */ Context f191762a;

    /* renamed from: b */
    public final /* synthetic */ o5 f191763b;

    public m5(o5 o5Var, Context context) {
        this.f191763b = o5Var;
        this.f191762a = context;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        Bitmap bitmap = bVar.f439715d;
        if (bitmap != null) {
            this.f191763b.f191968f.getViewTreeObserver().addOnPreDrawListener(new l5(this, bitmap));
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
