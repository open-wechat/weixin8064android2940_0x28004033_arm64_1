package com.tencent.mm.plugin.finder.storage;

import wq4.e92;

/* loaded from: classes2.dex */
public final class s40 {

    /* renamed from: a, reason: collision with root package name */
    public final e92 f120379a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f120380b;

    public s40(e92 localPb) {
        kotlin.jvm.internal.o.g(localPb, "localPb");
        this.f120379a = localPb;
        this.f120380b = oh5.h.a(new r40(this));
    }

    public final boolean a(s40 other) {
        kotlin.jvm.internal.o.g(other, "other");
        e92 e92Var = this.f120379a;
        int integer = e92Var.getInteger(0);
        e92 e92Var2 = other.f120379a;
        if (integer != e92Var2.getInteger(0)) {
            return false;
        }
        String string = e92Var.getString(1);
        if (string == null) {
            string = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            return false;
        }
        String string2 = e92Var.getString(1);
        if (string2 == null) {
            string2 = "";
        }
        String string3 = e92Var2.getString(1);
        return kotlin.jvm.internal.o.b(string2, string3 != null ? string3 : "");
    }
}
