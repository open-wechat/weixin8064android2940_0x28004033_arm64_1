package com.tencent.mm.plugin.game.luggage.jsevent;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum j implements q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f131379d = null;

    j() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f131379d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f131379d;
                if (iVar == null) {
                    iVar = new i();
                    this.f131379d = iVar;
                }
            }
        }
        return (i) iVar;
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
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i.class.getName());
    }
}
