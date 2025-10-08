package ai;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class c1 implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final String f3590d;

    /* renamed from: e, reason: collision with root package name */
    public final b1 f3591e;

    /* renamed from: f, reason: collision with root package name */
    public final a1 f3592f;

    /* renamed from: g, reason: collision with root package name */
    public final String f3593g;

    /* renamed from: h, reason: collision with root package name */
    public final String f3594h;

    /* renamed from: i, reason: collision with root package name */
    public final v0 f3595i;

    public c1(String str, b1 b1Var, a1 a1Var, String str2, String str3, v0 v0Var, List list) {
        this.f3590d = str;
        this.f3591e = b1Var;
        this.f3592f = a1Var;
        this.f3593g = str2;
        this.f3594h = str3;
        this.f3595i = v0Var;
        Collections.unmodifiableList(new ArrayList(list));
    }

    public final String a(boolean z16) {
        String str;
        String str2 = this.f3591e == b1.STATIC_FIELD ? "static " : "";
        a1 a1Var = a1.ARRAY;
        a1 a1Var2 = this.f3592f;
        if (a1Var2 == a1Var || a1Var2 == a1.THREAD) {
            str2 = str2 + a1Var2.name().toLowerCase(Locale.US) + " ";
        }
        String str3 = str2 + this.f3593g;
        String str4 = this.f3590d;
        if (str4 == null) {
            str = str3 + " instance";
        } else if (z16 && a1Var2 == a1Var) {
            str = str3 + " [*]";
        } else {
            str = str3 + " " + str4;
        }
        String str5 = this.f3594h;
        if (str5 != null) {
            str = str + " " + str5;
        }
        v0 v0Var = this.f3595i;
        if (v0Var == null) {
            return str;
        }
        return str + " , matching exclusion " + v0Var.f3610e;
    }

    public String toString() {
        return a(false);
    }
}
