package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.autogen.events.CancelRecogImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum w0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f149742d = null;

    w0() {
    }

    @Override // zq.q
    public Object get() {
        Object v0Var = this.f149742d;
        if (v0Var == null) {
            synchronized (this) {
                v0Var = this.f149742d;
                if (v0Var == null) {
                    v0Var = new v0();
                    this.f149742d = v0Var;
                }
            }
        }
        return (v0) v0Var;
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
        return Objects.equals(obj, RecogQBarOfImageFileEvent.class) || Objects.equals(obj, CancelRecogImageFileEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v0.class.getName());
    }
}
