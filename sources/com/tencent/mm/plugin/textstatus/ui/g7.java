package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final g7 f163995d = new g7();

    public g7() {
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
        sb6.append("LastStatusId");
        return com.tencent.mm.sdk.platformtools.r4.I(sb6.toString(), 2, null);
    }
}
