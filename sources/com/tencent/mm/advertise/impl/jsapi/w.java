package com.tencent.mm.advertise.impl.jsapi;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum w implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f50534d = null;

    w() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f50534d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f50534d;
                if (vVar == null) {
                    vVar = new v();
                    this.f50534d = vVar;
                }
            }
        }
        return (v) vVar;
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
        return "provider ".concat(v.class.getName());
    }
}
