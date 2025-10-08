package uj5;

import java.io.IOException;

/* loaded from: classes14.dex */
public class z extends IOException {

    /* renamed from: d, reason: collision with root package name */
    public h0 f373541d;

    public z(String str) {
        super(str);
        this.f373541d = null;
    }

    public static z b() {
        return new z("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    public z a(h0 h0Var) {
        this.f373541d = h0Var;
        return this;
    }
}
