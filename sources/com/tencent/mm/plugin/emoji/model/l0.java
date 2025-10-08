package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.autogen.events.FTSEmojiDownloadedEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum l0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f92183d = null;

    l0() {
    }

    @Override // zq.q
    public Object get() {
        Object j0Var = this.f92183d;
        if (j0Var == null) {
            synchronized (this) {
                j0Var = this.f92183d;
                if (j0Var == null) {
                    j0Var = new j0();
                    this.f92183d = j0Var;
                }
            }
        }
        return (j0) j0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return k0.f92175a;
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
        return Objects.equals(obj, FTSEmojiDownloadedEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j0.class.getName());
    }
}
