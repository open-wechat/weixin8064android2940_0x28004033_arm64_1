package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum ra implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62613d = null;

    ra() {
    }

    @Override // zq.q
    public Object get() {
        Object qaVar = this.f62613d;
        if (qaVar == null) {
            synchronized (this) {
                qaVar = this.f62613d;
                if (qaVar == null) {
                    qaVar = new qa();
                    this.f62613d = qaVar;
                }
            }
        }
        return (qa) qaVar;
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
        return "provider ".concat(qa.class.getName());
    }
}
