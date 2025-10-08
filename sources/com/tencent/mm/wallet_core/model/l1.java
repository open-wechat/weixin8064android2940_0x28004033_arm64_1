package com.tencent.mm.wallet_core.model;

/* loaded from: classes10.dex */
public class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f200575a;

    /* renamed from: b, reason: collision with root package name */
    public final String f200576b;

    public l1(int i16, String str) {
        this.f200575a = i16;
        this.f200576b = str;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        if (this.f200575a != l1Var.f200575a) {
            return false;
        }
        String str = l1Var.f200576b;
        String str2 = this.f200576b;
        return str2 == null ? str == null : str2.equals(str);
    }
}
