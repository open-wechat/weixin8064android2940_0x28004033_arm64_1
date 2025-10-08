package com.tencent.mm.ui.chatting.component;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public long[] f188317a;

    /* renamed from: b, reason: collision with root package name */
    public int f188318b;

    public x(int i16) {
        this.f188317a = new long[i16];
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append('#');
        long[] jArrCopyOf = Arrays.copyOf(this.f188317a, this.f188318b);
        kotlin.jvm.internal.o.f(jArrCopyOf, "copyOf(...)");
        String string = Arrays.toString(jArrCopyOf);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        return sb6.toString();
    }
}
