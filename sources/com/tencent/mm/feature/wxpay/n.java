package com.tencent.mm.feature.wxpay;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum n implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63891d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f63891d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f63891d;
                if (mVar == null) {
                    mVar = new m();
                    this.f63891d = mVar;
                }
            }
        }
        return (m) mVar;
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
        return "provider ".concat(m.class.getName());
    }
}
