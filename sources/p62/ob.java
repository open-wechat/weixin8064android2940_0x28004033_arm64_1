package p62;

import wq4.r12;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class ob {

    /* renamed from: a, reason: collision with root package name */
    public boolean f325027a;

    /* renamed from: b, reason: collision with root package name */
    public rv1 f325028b;

    /* renamed from: c, reason: collision with root package name */
    public r12 f325029c;

    public final String a() {
        String string;
        if (this.f325027a) {
            r12 r12Var = this.f325029c;
            if (r12Var == null || (string = r12Var.getString(3)) == null) {
                return "";
            }
        } else {
            rv1 rv1Var = this.f325028b;
            if (rv1Var == null || (string = rv1Var.getString(12)) == null) {
                return "";
            }
        }
        return string;
    }

    public final String b() {
        String string;
        if (this.f325027a) {
            r12 r12Var = this.f325029c;
            if (r12Var == null || (string = r12Var.getString(2)) == null) {
                return "";
            }
        } else {
            rv1 rv1Var = this.f325028b;
            if (rv1Var == null || (string = rv1Var.getString(3)) == null) {
                return "";
            }
        }
        return string;
    }

    public final String c() {
        String string;
        if (this.f325027a) {
            r12 r12Var = this.f325029c;
            if (r12Var == null || (string = r12Var.getString(9)) == null) {
                return "";
            }
        } else {
            rv1 rv1Var = this.f325028b;
            if (rv1Var == null || (string = rv1Var.getString(23)) == null) {
                return "";
            }
        }
        return string;
    }

    public final String d() {
        r12 r12Var;
        String string;
        return (!this.f325027a || (r12Var = this.f325029c) == null || (string = r12Var.getString(5)) == null) ? "" : string;
    }
}
