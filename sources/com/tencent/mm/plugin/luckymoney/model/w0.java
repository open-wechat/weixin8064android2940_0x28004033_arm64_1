package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.autogen.events.C2CNYPredownloadVoiceEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum w0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f136946d = null;

    w0() {
    }

    @Override // zq.q
    public Object get() {
        Object u0Var = this.f136946d;
        if (u0Var == null) {
            synchronized (this) {
                u0Var = this.f136946d;
                if (u0Var == null) {
                    u0Var = new u0();
                    this.f136946d = u0Var;
                }
            }
        }
        return (u0) u0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return v0.f136941a;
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
        return Objects.equals(obj, C2CNYPredownloadVoiceEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u0.class.getName());
    }
}
