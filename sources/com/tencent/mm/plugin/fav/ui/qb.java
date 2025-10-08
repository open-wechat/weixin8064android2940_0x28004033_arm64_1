package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum qb implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f95700d = null;

    qb() {
    }

    @Override // zq.q
    public Object get() {
        Object pbVar = this.f95700d;
        if (pbVar == null) {
            synchronized (this) {
                pbVar = this.f95700d;
                if (pbVar == null) {
                    pbVar = new pb();
                    this.f95700d = pbVar;
                }
            }
        }
        return (pb) pbVar;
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
        return Objects.equals(obj, FavoriteOperationEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(pb.class.getName());
    }
}
