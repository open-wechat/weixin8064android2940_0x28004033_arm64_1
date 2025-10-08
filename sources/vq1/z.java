package vq1;

import com.tencent.mm.autogen.events.JsSdkCgiReportEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f385500d = null;

    z() {
    }

    @Override // zq.q
    public Object get() {
        Object xVar = this.f385500d;
        if (xVar == null) {
            synchronized (this) {
                xVar = this.f385500d;
                if (xVar == null) {
                    xVar = new x();
                    this.f385500d = xVar;
                }
            }
        }
        return (x) xVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return y.f385497a;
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
        return Objects.equals(obj, JsSdkCgiReportEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(x.class.getName());
    }
}
