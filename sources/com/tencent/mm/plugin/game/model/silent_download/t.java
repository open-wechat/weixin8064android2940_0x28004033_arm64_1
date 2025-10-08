package com.tencent.mm.plugin.game.model.silent_download;

import com.tencent.mm.autogen.events.GameSilentDownloadEvent;
import com.tencent.mm.autogen.events.GameSilentDownloadNotifyEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f132030d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object sVar = this.f132030d;
        if (sVar == null) {
            synchronized (this) {
                sVar = this.f132030d;
                if (sVar == null) {
                    sVar = new s();
                    this.f132030d = sVar;
                }
            }
        }
        return (s) sVar;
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
        return Objects.equals(obj, GameSilentDownloadNotifyEvent.class) || Objects.equals(obj, GameSilentDownloadEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(s.class.getName());
    }
}
