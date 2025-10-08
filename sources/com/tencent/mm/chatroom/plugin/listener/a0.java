package com.tencent.mm.chatroom.plugin.listener;

import com.tencent.mm.autogen.events.GetChatRoomInfoDetailEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum a0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f60711d = null;

    a0() {
    }

    @Override // zq.q
    public Object get() {
        Object yVar = this.f60711d;
        if (yVar == null) {
            synchronized (this) {
                yVar = this.f60711d;
                if (yVar == null) {
                    yVar = new y();
                    this.f60711d = yVar;
                }
            }
        }
        return (y) yVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return z.f60755a;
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
        return Objects.equals(obj, GetChatRoomInfoDetailEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(y.class.getName());
    }
}
