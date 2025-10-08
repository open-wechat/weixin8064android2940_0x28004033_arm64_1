package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes7.dex */
public class c2 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rn0.f f190685a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a2 f190686b;

    public c2(rn0.f fVar, a2 a2Var) {
        this.f190685a = fVar;
        this.f190686b = a2Var;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        Bitmap bitmap;
        if ((bVar == null || bVar.f439712a != 0 || (bitmap = bVar.f439715d) == null || bitmap.isRecycled()) && str != null && str.equals(this.f190685a.f347267n)) {
            i1.i(new b2(this));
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
