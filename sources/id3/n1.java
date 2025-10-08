package id3;

import com.tencent.mm.autogen.events.SnsPostFailEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f269393d = null;

    n1() {
    }

    @Override // zq.q
    public Object get() {
        Object l1Var = this.f269393d;
        if (l1Var == null) {
            synchronized (this) {
                l1Var = this.f269393d;
                if (l1Var == null) {
                    l1Var = new l1();
                    this.f269393d = l1Var;
                }
            }
        }
        return (l1) l1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return m1.f269387a;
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
        return Objects.equals(obj, SnsPostFailEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l1.class.getName());
    }
}
