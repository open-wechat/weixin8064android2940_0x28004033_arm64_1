package ub3;

import com.tencent.mm.autogen.events.LbsVerifyMessageCreateFromVoiceEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f371862d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f371862d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f371862d;
                if (mVar == null) {
                    mVar = new m();
                    this.f371862d = mVar;
                }
            }
        }
        return (m) mVar;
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
        return Objects.equals(obj, LbsVerifyMessageCreateFromVoiceEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m.class.getName());
    }
}
