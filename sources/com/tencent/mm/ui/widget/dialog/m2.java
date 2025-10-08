package com.tencent.mm.ui.widget.dialog;

/* loaded from: classes7.dex */
public abstract class m2 {

    /* renamed from: a, reason: collision with root package name */
    public t2 f198515a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f198516b;

    /* renamed from: c, reason: collision with root package name */
    public int f198517c;

    public m2(CharSequence charSequence, int i16) {
        this.f198516b = charSequence == null ? c(i16) : charSequence;
        this.f198517c = i16;
    }

    public abstract int a();

    public CharSequence b(int i16) {
        return null;
    }

    public abstract CharSequence c(int i16);

    public boolean d(int i16) {
        this.f198517c = i16;
        this.f198516b = c(i16);
        t2 t2Var = this.f198515a;
        if (t2Var == null) {
            return true;
        }
        t2Var.a(this);
        return true;
    }
}
