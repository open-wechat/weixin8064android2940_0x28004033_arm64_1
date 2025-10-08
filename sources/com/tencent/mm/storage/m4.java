package com.tencent.mm.storage;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum m4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f183622d = null;

    m4() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f183622d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f183622d;
                if (obj == null) {
                    obj = l4.f183600d;
                    this.f183622d = obj;
                }
            }
        }
        return (l4) obj;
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
        return "provider ".concat(l4.class.getName());
    }
}
