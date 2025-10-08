package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum va implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62684d = null;

    va() {
    }

    @Override // zq.q
    public Object get() {
        Object uaVar = this.f62684d;
        if (uaVar == null) {
            synchronized (this) {
                uaVar = this.f62684d;
                if (uaVar == null) {
                    uaVar = new ua();
                    this.f62684d = uaVar;
                }
            }
        }
        return (ua) uaVar;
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
        return "provider ".concat(ua.class.getName());
    }
}
