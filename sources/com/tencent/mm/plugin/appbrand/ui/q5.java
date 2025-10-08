package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public class q5 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public Object initialValue() {
        return Boolean.valueOf((js4.e.c() ^ true) && !js4.e.h());
    }
}
