package com.tencent.mm.sdk.platformtools;

import com.tencent.mm.pointers.PInt;

/* loaded from: classes9.dex */
public class n9 extends o9 {

    /* renamed from: b, reason: collision with root package name */
    public k9 f182383b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f182384c;

    public String toString() {
        k9 k9Var = this.f182383b;
        String str = this.f182415a;
        if (k9Var == null) {
            return String.valueOf(str);
        }
        PInt pInt = new PInt();
        String str2 = (String) this.f182383b.a(str, pInt);
        this.f182384c = pInt.value == 1;
        return str2;
    }
}
