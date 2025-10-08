package com.tencent.mm.plugin.fav;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum j implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f94702d = null;

    j() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f94702d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f94702d;
                if (iVar == null) {
                    iVar = new i();
                    this.f94702d = iVar;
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
        return Objects.equals(obj, "uploadfavitem") || Objects.equals(obj, "resendfavitem");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i.class.getName());
    }
}
