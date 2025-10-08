package com.tencent.mm.plugin.ipcall.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class x implements com.tencent.mm.sdk.platformtools.k6 {

    /* renamed from: d */
    public boolean f134586d = false;

    /* renamed from: e */
    public final /* synthetic */ String f134587e;

    /* renamed from: f */
    public final /* synthetic */ String f134588f;

    /* renamed from: g */
    public final /* synthetic */ ImageView f134589g;

    /* renamed from: h */
    public final /* synthetic */ String f134590h;

    /* renamed from: i */
    public final /* synthetic */ c0 f134591i;

    public x(c0 c0Var, String str, String str2, ImageView imageView, String str3) {
        this.f134591i = c0Var;
        this.f134587e = str;
        this.f134588f = str2;
        this.f134589g = imageView;
        this.f134590h = str3;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        c0 c0Var = this.f134591i;
        Bitmap bitmapD = cz2.c.d(c0Var.f134294d, this.f134587e, false);
        if (bitmapD != null) {
            com.tencent.mm.sdk.platformtools.u2 u2Var = c0Var.f134292b;
            WeakReference weakReference = new WeakReference(bitmapD);
            String str = this.f134588f;
            u2Var.put(str, weakReference);
            this.f134586d = true;
            c0.a(c0Var, this.f134589g, str, bitmapD);
        }
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        if (this.f134586d) {
            return true;
        }
        c0 c0Var = this.f134591i;
        c0Var.getClass();
        String str = this.f134587e;
        String str2 = this.f134590h;
        c0Var.f134291a.a(new y(c0Var, str2, this.f134589g, c0.b(str, str2)));
        return true;
    }
}
