package hv4;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum m implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f265366d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f265366d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f265366d;
                if (obj == null) {
                    obj = k.f265352d;
                    this.f265366d = obj;
                }
            }
        }
        return (k) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
        }
        return Collections.EMPTY_LIST;
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k.class.getName());
    }
}
