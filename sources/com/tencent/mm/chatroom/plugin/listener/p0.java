package com.tencent.mm.chatroom.plugin.listener;

import com.tencent.mm.autogen.events.RevokeMsgEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum p0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f60748d = null;

    p0() {
    }

    @Override // zq.q
    public Object get() {
        Object n0Var = this.f60748d;
        if (n0Var == null) {
            synchronized (this) {
                n0Var = this.f60748d;
                if (n0Var == null) {
                    n0Var = new n0();
                    this.f60748d = n0Var;
                }
            }
        }
        return (n0) n0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return o0.f60743a;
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
        return Objects.equals(obj, RevokeMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n0.class.getName());
    }
}
