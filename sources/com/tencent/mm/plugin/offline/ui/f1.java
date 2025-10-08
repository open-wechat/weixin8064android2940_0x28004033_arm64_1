package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.autogen.events.SyncOfflineTokenEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum f1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f143814d = null;

    f1() {
    }

    @Override // zq.q
    public Object get() {
        Object e1Var = this.f143814d;
        if (e1Var == null) {
            synchronized (this) {
                e1Var = this.f143814d;
                if (e1Var == null) {
                    e1Var = new e1();
                    this.f143814d = e1Var;
                }
            }
        }
        return (e1) e1Var;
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
        return Objects.equals(obj, SyncOfflineTokenEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e1.class.getName());
    }
}
