package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final s2 f181420d = new s2();

    public s2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        String strA = tf1.a.a();
        kotlin.jvm.internal.o.f(strA, "username(...)");
        byte[] bytes = strA.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        sb6.append("FileSelectorUI_LastSelectedTab");
        return com.tencent.mm.sdk.platformtools.r4.I(sb6.toString(), 2, null);
    }
}
