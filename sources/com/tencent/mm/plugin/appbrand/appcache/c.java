package com.tencent.mm.plugin.appbrand.appcache;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f71083a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public List f71084b;

    /* renamed from: c, reason: collision with root package name */
    public di5.l f71085c;

    public boolean a(String appId) {
        boolean zRemove;
        kotlin.jvm.internal.o.g(appId, "appId");
        synchronized (this.f71083a) {
            List list = this.f71084b;
            zRemove = list != null ? ((ArrayList) list).remove(appId) : false;
            di5.l lVar = this.f71085c;
            if (lVar != null) {
                lVar.invoke(appId);
            }
        }
        return zRemove;
    }

    public void b() {
        synchronized (this.f71083a) {
            List list = this.f71084b;
            if (list != null) {
                ((ArrayList) list).clear();
            }
            this.f71085c = null;
        }
    }
}
