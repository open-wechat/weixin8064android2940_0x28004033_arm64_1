package com.tencent.mm.ui;

/* loaded from: classes7.dex */
public class f3 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f195455a;

    /* renamed from: b, reason: collision with root package name */
    public int f195456b;

    /* renamed from: c, reason: collision with root package name */
    public Object f195457c;

    public f3(Object obj, int i16, Object obj2) {
        this.f195455a = obj;
        this.f195456b = i16;
        this.f195457c = obj2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f3.class != obj.getClass()) {
            return false;
        }
        f3 f3Var = (f3) obj;
        if (this.f195456b != f3Var.f195456b) {
            return false;
        }
        Object obj2 = f3Var.f195455a;
        Object obj3 = this.f195455a;
        if (obj3 == null) {
            if (obj2 != null) {
                return false;
            }
        } else if (!obj3.equals(obj2)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i16 = (this.f195456b + 31) * 31;
        Object obj = this.f195455a;
        return i16 + (obj == null ? 0 : obj.hashCode());
    }
}
