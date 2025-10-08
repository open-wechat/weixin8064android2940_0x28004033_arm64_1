package com.tencent.mm.plugin.webview.webcompt;

import java.util.Arrays;

/* loaded from: classes6.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b1 f177576d = new b1();

    public b1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
