package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f93597d = null;

    z2() {
    }

    @Override // zq.q
    public Object get() {
        Object y2Var = this.f93597d;
        if (y2Var == null) {
            synchronized (this) {
                y2Var = this.f93597d;
                if (y2Var == null) {
                    y2Var = new y2();
                    this.f93597d = y2Var;
                }
            }
        }
        return (y2) y2Var;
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
        return Objects.equals(obj, GetA8KeyRedirectEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(y2.class.getName());
    }
}
