package com.tencent.mm.storage;

import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum u9 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f183825d = null;

    u9() {
    }

    @Override // zq.q
    public Object get() {
        Object t9Var = this.f183825d;
        if (t9Var == null) {
            synchronized (this) {
                t9Var = this.f183825d;
                if (t9Var == null) {
                    t9Var = new t9();
                    this.f183825d = t9Var;
                }
            }
        }
        return (t9) t9Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, AggressiveCleanCacheEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t9.class.getName());
    }
}
