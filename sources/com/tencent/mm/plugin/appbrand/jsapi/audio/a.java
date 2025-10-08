package com.tencent.mm.plugin.appbrand.jsapi.audio;

/* loaded from: classes8.dex */
public abstract class a implements u, Runnable {
    public void b() {
        String name = getClass().getName();
        if (name.contains("$")) {
            name.substring(name.lastIndexOf("$") + 1);
            System.currentTimeMillis();
            System.currentTimeMillis();
        }
    }

    public void c() {
        System.currentTimeMillis();
        if (b.f74686a == null) {
            synchronized (b.f74688c) {
                if (b.f74686a == null) {
                    b.a();
                }
            }
        }
        b.f74686a.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        System.currentTimeMillis();
        a();
    }
}
