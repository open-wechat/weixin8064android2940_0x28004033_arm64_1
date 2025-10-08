package nt0;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum f9 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f314224d = null;

    f9() {
    }

    @Override // zq.q
    public Object get() {
        Object e9Var = this.f314224d;
        if (e9Var == null) {
            synchronized (this) {
                e9Var = this.f314224d;
                if (e9Var == null) {
                    e9Var = new e9();
                    this.f314224d = e9Var;
                }
            }
        }
        return (e9) e9Var;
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
        return Objects.equals(obj, 55) || Objects.equals(obj, 57) || Objects.equals(obj, 21) || Objects.equals(obj, 35) || Objects.equals(obj, 10000) || Objects.equals(obj, 1);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e9.class.getName());
    }
}
