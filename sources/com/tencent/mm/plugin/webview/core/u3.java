package com.tencent.mm.plugin.webview.core;

import tq4.kf;

/* loaded from: classes.dex */
public final class u3 {

    /* renamed from: a */
    public static final u3 f171966a = new u3();

    /* renamed from: b */
    public static final oh5.g f171967b = oh5.h.a(s3.f171950d);

    /* renamed from: c */
    public static final oh5.g f171968c = oh5.h.a(q3.f171934d);

    /* renamed from: d */
    public static final oh5.g f171969d = oh5.h.a(r3.f171939d);

    /* renamed from: e */
    public static final oh5.g f171970e = oh5.h.a(n3.f171867d);

    /* renamed from: f */
    public static final oh5.g f171971f = oh5.h.a(o3.f171873d);

    /* renamed from: g */
    public static final oh5.g f171972g = oh5.h.a(l3.f171852d);

    /* renamed from: h */
    public static final oh5.g f171973h = oh5.h.a(p3.f171877d);

    public final tq4.m a(String str) {
        if (str == null) {
            return null;
        }
        tq4.m mVarB = kf.b(str);
        if (mVarB != null) {
            return mVarB;
        }
        gj4.c3 c3Var = gj4.c3.f247353b;
        jj4.a aVar = gj4.c3.f247354c.containsKey(str) ? (jj4.a) gj4.c3.f247354c.get(str) : null;
        return aVar != null ? new m3(aVar.c(), aVar.c(), aVar.b()) : mVarB;
    }
}
