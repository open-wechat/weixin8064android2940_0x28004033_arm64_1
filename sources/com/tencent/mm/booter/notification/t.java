package com.tencent.mm.booter.notification;

import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f60605d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object rVar = this.f60605d;
        if (rVar == null) {
            synchronized (this) {
                rVar = this.f60605d;
                if (rVar == null) {
                    rVar = new r();
                    this.f60605d = rVar;
                }
            }
        }
        return (r) rVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return s.f60602a;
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
        return Objects.equals(obj, DynamicConfigUpdatedEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(r.class.getName());
    }
}
