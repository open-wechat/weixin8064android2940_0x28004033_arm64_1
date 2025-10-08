package nt0;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum u implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f314481d = null;

    u() {
    }

    @Override // zq.q
    public Object get() {
        Object sVar = this.f314481d;
        if (sVar == null) {
            synchronized (this) {
                sVar = this.f314481d;
                if (sVar == null) {
                    sVar = new s();
                    this.f314481d = sVar;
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
                return t.f314464a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "addcontact") || Objects.equals(obj, "dynacfg") || Objects.equals(obj, "dynacfg_split") || Objects.equals(obj, "banner") || Objects.equals(obj, "midinfo") || Objects.equals(obj, "revokemsg") || Objects.equals(obj, "clouddelmsg") || Objects.equals(obj, "updatepackage") || Objects.equals(obj, "deletepackage") || Objects.equals(obj, "delchatroommember") || Objects.equals(obj, "WakenPush") || Objects.equals(obj, "DisasterNotice") || Objects.equals(obj, "EmotionKv") || Objects.equals(obj, "globalalert") || Objects.equals(obj, "yybsigcheck") || Objects.equals(obj, "qy_status_notify") || Objects.equals(obj, "qy_chat_update") || Objects.equals(obj, "qy_revoke_msg") || Objects.equals(obj, "bindmobiletip") || Objects.equals(obj, "BindPhoneGuidance") || Objects.equals(obj, "ClientCheckConsistency") || Objects.equals(obj, "ClientCheckHook") || Objects.equals(obj, "ClientCheckGetAppList") || Objects.equals(obj, "ClientCheckGetExtInfo") || Objects.equals(obj, "ClientCheckSensorCollect") || Objects.equals(obj, "functionmsg") || Objects.equals(obj, "paymsg");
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
