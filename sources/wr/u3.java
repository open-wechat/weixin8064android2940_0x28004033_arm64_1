package wr;

import com.tencent.mm.autogen.events.GetDisasterInfoEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum u3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416676d = null;

    u3() {
    }

    @Override // zq.q
    public Object get() {
        Object s3Var = this.f416676d;
        if (s3Var == null) {
            synchronized (this) {
                s3Var = this.f416676d;
                if (s3Var == null) {
                    s3Var = new s3();
                    this.f416676d = s3Var;
                }
            }
        }
        return (s3) s3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return t3.f416669a;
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
        return Objects.equals(obj, GetDisasterInfoEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(s3.class.getName());
    }
}
