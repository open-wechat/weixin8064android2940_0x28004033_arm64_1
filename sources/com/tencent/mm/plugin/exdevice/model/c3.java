package com.tencent.mm.plugin.exdevice.model;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes7.dex */
public class c3 implements xu0.h {

    /* renamed from: a */
    public final /* synthetic */ e3 f93316a;

    /* renamed from: b */
    public final /* synthetic */ f3 f93317b;

    public c3(f3 f3Var, e3 e3Var) {
        this.f93317b = f3Var;
        this.f93316a = e3Var;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        f3 f3Var = this.f93317b;
        if (f3Var.f93358k) {
            f3Var.f93357j = false;
            return;
        }
        x3.h(new b3(this));
        this.f93316a.a(f3Var.a(bVar.f439715d));
        f3Var.f93357j = false;
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
