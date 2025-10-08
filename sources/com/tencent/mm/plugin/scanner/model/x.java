package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.autogen.events.CancelDealQBarStrEvent;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.ReleaseDealQBarStrEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes6.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f149756d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f149756d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f149756d;
                if (wVar == null) {
                    wVar = new w();
                    this.f149756d = wVar;
                }
            }
        }
        return (w) wVar;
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
        return Objects.equals(obj, DealQBarStrEvent.class) || Objects.equals(obj, CancelDealQBarStrEvent.class) || Objects.equals(obj, ReleaseDealQBarStrEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w.class.getName());
    }
}
