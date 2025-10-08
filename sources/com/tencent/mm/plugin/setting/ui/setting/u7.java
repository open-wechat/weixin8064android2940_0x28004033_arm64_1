package com.tencent.mm.plugin.setting.ui.setting;

import wq4.ni6;

/* loaded from: classes4.dex */
public final class u7 {

    /* renamed from: a, reason: collision with root package name */
    public final int f152059a;

    /* renamed from: b, reason: collision with root package name */
    public final ni6 f152060b;

    public u7(int i16, ni6 ni6Var) {
        this.f152059a = i16;
        this.f152060b = ni6Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u7)) {
            return false;
        }
        u7 u7Var = (u7) obj;
        return this.f152059a == u7Var.f152059a && kotlin.jvm.internal.o.b(this.f152060b, u7Var.f152060b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f152059a) * 31;
        ni6 ni6Var = this.f152060b;
        return iHashCode + (ni6Var == null ? 0 : ni6Var.hashCode());
    }

    public String toString() {
        return "UserAuthAppWrapper(itemType=" + this.f152059a + ", userAuthApp=" + this.f152060b + ')';
    }
}
