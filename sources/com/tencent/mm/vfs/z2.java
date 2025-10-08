package com.tencent.mm.vfs;

import java.util.Arrays;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class z2 {

    /* renamed from: a, reason: collision with root package name */
    public final q2 f199952a;

    /* renamed from: b, reason: collision with root package name */
    public final String f199953b;

    /* renamed from: c, reason: collision with root package name */
    public final int f199954c;

    public z2(q2 q2Var, String str, int i16, r2 r2Var) {
        this.f199952a = q2Var;
        this.f199953b = str;
        this.f199954c = i16;
    }

    public boolean a() {
        return this.f199952a != null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z2)) {
            return false;
        }
        z2 z2Var = (z2) obj;
        if (a() != z2Var.a()) {
            return false;
        }
        return e8.e(this.f199952a, z2Var.f199952a) && e8.e(this.f199953b, z2Var.f199953b);
    }

    public int hashCode() {
        if (!a()) {
            return 0;
        }
        Object[] objArr = {this.f199952a, this.f199953b};
        Pattern pattern = e8.f199603a;
        return Arrays.deepHashCode(objArr);
    }

    public String toString() {
        if (!a()) {
            return "[INVALID]";
        }
        return this.f199953b + " -> " + this.f199952a;
    }
}
