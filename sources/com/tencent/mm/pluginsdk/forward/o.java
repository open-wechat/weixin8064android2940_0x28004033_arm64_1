package com.tencent.mm.pluginsdk.forward;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum o implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f178519d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f178519d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f178519d;
                if (mVar == null) {
                    mVar = new m();
                    this.f178519d = mVar;
                }
            }
        }
        return (m) mVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return n.f178516a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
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
