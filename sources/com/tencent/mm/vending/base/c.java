package com.tencent.mm.vending.base;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public int f199329a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f199330b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f199331c = false;

    public c(b bVar) {
    }

    public int[] a(int i16, int i17) {
        if (!this.f199331c) {
            this.f199329a = i16;
            this.f199330b = i17;
            this.f199331c = true;
            return new int[]{i16, i17};
        }
        int i18 = this.f199329a;
        int i19 = this.f199330b;
        if (i18 > i17 || i19 < i16) {
            if (i18 > i17 + 1 || i19 < i16 - 1) {
                this.f199329a = i16;
                this.f199330b = i17;
            }
            return new int[]{i16, i17};
        }
        if (i16 >= i18) {
            if (i17 <= i19) {
                return null;
            }
            this.f199329a = i18;
            this.f199330b = i17;
            return new int[]{i19 + 1, i17};
        }
        if (i17 > i19) {
            this.f199329a = i16;
            this.f199330b = i17;
            return new int[]{i16, i18 - 1, i19 + 1, i17};
        }
        this.f199329a = i16;
        this.f199330b = i19;
        return new int[]{i16, i18 - 1};
    }
}
