package com.tencent.mm.plugin.appbrand.jsapi.share;

/* loaded from: classes7.dex */
public abstract class n2 {

    /* renamed from: a */
    public static final rj.j f78304a = new mn0.i(100);

    public static final m2 a(String str) {
        m2 m2Var;
        if (str == null || str.length() == 0) {
            return null;
        }
        rj.j jVar = f78304a;
        synchronized (jVar) {
            m2Var = (m2) ((on0.f) jVar).get(str);
        }
        return m2Var;
    }

    public static final void b(String shareActionId, m2 details) {
        kotlin.jvm.internal.o.g(shareActionId, "shareActionId");
        kotlin.jvm.internal.o.g(details, "details");
        rj.j jVar = f78304a;
        synchronized (jVar) {
        }
    }
}
