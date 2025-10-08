package com.tencent.mm.plugin.appbrand.jsapi.audio;

import java.util.Collections;

/* loaded from: classes.dex */
public enum h implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f74735d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f74735d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f74735d;
                if (gVar == null) {
                    gVar = new g();
                    this.f74735d = gVar;
                }
            }
        }
        return (g) gVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
        }
        return Collections.EMPTY_LIST;
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g.class.getName());
    }
}
