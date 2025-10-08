package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.autogen.events.FinderIpcResultEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum e3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f96644d = null;

    e3() {
    }

    @Override // zq.q
    public Object get() {
        Object d3Var = this.f96644d;
        if (d3Var == null) {
            synchronized (this) {
                d3Var = this.f96644d;
                if (d3Var == null) {
                    d3Var = new d3();
                    this.f96644d = d3Var;
                }
            }
        }
        return (d3) d3Var;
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
        return Objects.equals(obj, FinderIpcResultEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d3.class.getName());
    }
}
