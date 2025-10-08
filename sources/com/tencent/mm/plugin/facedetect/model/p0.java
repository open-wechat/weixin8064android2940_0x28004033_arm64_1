package com.tencent.mm.plugin.facedetect.model;

import com.tencent.mm.autogen.events.RequestStartFaceManageEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum p0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f94493d = null;

    p0() {
    }

    @Override // zq.q
    public Object get() {
        Object o0Var = this.f94493d;
        if (o0Var == null) {
            synchronized (this) {
                o0Var = this.f94493d;
                if (o0Var == null) {
                    o0Var = new o0();
                    this.f94493d = o0Var;
                }
            }
        }
        return (o0) o0Var;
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
        return Objects.equals(obj, RequestStartFaceManageEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o0.class.getName());
    }
}
