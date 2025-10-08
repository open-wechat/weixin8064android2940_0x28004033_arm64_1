package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        return (text.length() < 2 || !wk5.i0.w(text, "\t", false) || wk5.n0.f0(text.subSequence(1, 2), "\t", false, 2, null)) ? text : "\t\t\t".concat(text);
    }
}
