package com.tencent.mm.sdk.platformtools;

/* loaded from: classes8.dex */
public class a8 {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f181975a;

    /* renamed from: b, reason: collision with root package name */
    public int f181976b;

    public a8(int i16) {
        if (i16 <= 0) {
            m2.e("MicroMsg.SimpleObjectPool", "The max pool size must be > 0", null);
        } else {
            this.f181975a = new Object[i16];
        }
    }

    public Object a() {
        int i16;
        Object[] objArr = this.f181975a;
        if (objArr == null || (i16 = this.f181976b) <= 0) {
            return null;
        }
        int i17 = i16 - 1;
        Object obj = objArr[i17];
        objArr[i17] = null;
        this.f181976b = i16 - 1;
        return obj;
    }

    public boolean b(Object obj) {
        boolean z16;
        Object[] objArr = this.f181975a;
        if (objArr == null) {
            return false;
        }
        if (objArr == null) {
            z16 = false;
        } else {
            for (int i16 = 0; i16 < this.f181976b; i16++) {
                if (objArr[i16] == obj) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        if (z16) {
            return false;
        }
        int i17 = this.f181976b;
        if (i17 >= objArr.length || i17 < 0) {
            m2.e("MicroMsg.SimpleObjectPool", "error index %d %d", Integer.valueOf(i17), Integer.valueOf(objArr.length));
            return false;
        }
        objArr[i17] = obj;
        this.f181976b = i17 + 1;
        return true;
    }
}
