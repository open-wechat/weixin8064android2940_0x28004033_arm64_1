package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class d7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f95002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f95003e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f95004f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f95005g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o55.r f95006h;

    public d7(q7 q7Var, String str, int i16, int i17, o55.r rVar) {
        this.f95002d = q7Var;
        this.f95003e = str;
        this.f95004f = i16;
        this.f95005g = i17;
        this.f95006h = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        p8 p8Var = this.f95002d.f95688o;
        if (p8Var != null) {
            String tag = this.f95003e;
            kotlin.jvm.internal.o.f(tag, "$tag");
            int i17 = this.f95004f;
            kotlinx.coroutines.l.d(p8Var.f95655f, null, null, new m8(tag, p8Var, this.f95005g, i17, null), 3, null);
        }
        ql3.f.INSTANCE.c(29434, 4);
        this.f95006h.a();
    }
}
