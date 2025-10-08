package com.tencent.mm.ui.widget.dialog;

/* loaded from: classes7.dex */
public abstract class k2 extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final String[] f198502d;

    public k2(String[] strArr, int i16) {
        super(strArr[i16], i16);
        this.f198502d = strArr;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m2
    public int a() {
        return this.f198502d.length;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m2
    public CharSequence c(int i16) {
        return this.f198502d[i16];
    }
}
