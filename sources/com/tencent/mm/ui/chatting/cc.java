package com.tencent.mm.ui.chatting;

import java.util.Collections;

/* loaded from: classes.dex */
public enum cc implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f186911d = null;

    cc() {
    }

    @Override // zq.q
    public Object get() {
        Object bcVar = this.f186911d;
        if (bcVar == null) {
            synchronized (this) {
                bcVar = this.f186911d;
                if (bcVar == null) {
                    bcVar = new bc();
                    this.f186911d = bcVar;
                }
            }
        }
        return (bc) bcVar;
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
        return "provider ".concat(bc.class.getName());
    }
}
