package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.autogen.events.DoFavoriteEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum w implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f95828d = null;

    w() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f95828d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f95828d;
                if (vVar == null) {
                    vVar = new v();
                    this.f95828d = vVar;
                }
            }
        }
        return (v) vVar;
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
        return Objects.equals(obj, DoFavoriteEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v.class.getName());
    }
}
