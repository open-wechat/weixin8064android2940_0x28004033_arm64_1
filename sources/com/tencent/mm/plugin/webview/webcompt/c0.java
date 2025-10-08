package com.tencent.mm.plugin.webview.webcompt;

import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f177580d = new c0();

    public c0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = f1.f177608e;
        lf0.e jSONArray = ((lf0.g) ((oh5.n) f1.f177609f).getValue()).getJSONArray("matrix");
        kotlin.jvm.internal.o.f(jSONArray, "getJSONArray(...)");
        LinkedList linkedList = new LinkedList();
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            linkedList.add(Integer.valueOf(jSONArray.getInt(i16)));
        }
        return linkedList;
    }
}
