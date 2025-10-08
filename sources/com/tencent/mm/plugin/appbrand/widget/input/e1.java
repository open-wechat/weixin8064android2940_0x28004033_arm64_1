package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes3.dex */
public final class e1 implements CharSequence {

    /* renamed from: d, reason: collision with root package name */
    public final CharSequence f86162d;

    public e1(CharSequence charSequence) {
        this.f86162d = charSequence;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i16) {
        return '\u25cf';
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f86162d.length();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i16, int i17) {
        return this.f86162d.subSequence(i16, i17);
    }
}
