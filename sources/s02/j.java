package s02;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum j implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f351334d = null;

    j() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f351334d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f351334d;
                if (iVar == null) {
                    iVar = new i();
                    this.f351334d = iVar;
                }
            }
        }
        return (i) iVar;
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
        return "provider ".concat(i.class.getName());
    }
}
