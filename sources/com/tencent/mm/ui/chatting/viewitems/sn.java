package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes7.dex */
public class sn implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ un f192427a;

    public sn(vn vnVar, un unVar) {
        this.f192427a = unVar;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        this.f192427a.f192825k.post(new rn(this, bVar));
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
