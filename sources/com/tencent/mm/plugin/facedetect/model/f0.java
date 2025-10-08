package com.tencent.mm.plugin.facedetect.model;

import com.tencent.mm.autogen.events.RequestStartFaceDetectEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum f0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f94466d = null;

    f0() {
    }

    @Override // zq.q
    public Object get() {
        Object e0Var = this.f94466d;
        if (e0Var == null) {
            synchronized (this) {
                e0Var = this.f94466d;
                if (e0Var == null) {
                    e0Var = new e0();
                    this.f94466d = e0Var;
                }
            }
        }
        return (e0) e0Var;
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
        return Objects.equals(obj, RequestStartFaceDetectEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e0.class.getName());
    }
}
