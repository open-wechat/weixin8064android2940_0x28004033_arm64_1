package com.tencent.mm.chatroom.plugin.listener;

import com.tencent.mm.autogen.events.NotifyGroupToolsResetEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum g0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f60723d = null;

    g0() {
    }

    @Override // zq.q
    public Object get() {
        Object e0Var = this.f60723d;
        if (e0Var == null) {
            synchronized (this) {
                e0Var = this.f60723d;
                if (e0Var == null) {
                    e0Var = new e0();
                    this.f60723d = e0Var;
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
                return f0.f60720a;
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
        return Objects.equals(obj, NotifyGroupToolsResetEvent.class);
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
