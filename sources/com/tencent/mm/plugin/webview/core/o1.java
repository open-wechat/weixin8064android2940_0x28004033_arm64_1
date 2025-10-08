package com.tencent.mm.plugin.webview.core;

import vj.ma;

/* loaded from: classes.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o1 f171870d = new o1();

    public o1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p1 p1Var = r1.f171936a;
        if (ma.a()) {
            return Boolean.valueOf(s1.a().getInt("disablewxjscodecache", -1) == 1);
        }
        return Boolean.FALSE;
    }
}
