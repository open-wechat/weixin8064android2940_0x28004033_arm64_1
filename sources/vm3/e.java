package vm3;

import com.tencent.mm.plugin.sandbox.SubCoreSandBox;
import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum e implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f384674d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object subCoreSandBox = this.f384674d;
        if (subCoreSandBox == null) {
            synchronized (this) {
                subCoreSandBox = this.f384674d;
                if (subCoreSandBox == null) {
                    subCoreSandBox = new SubCoreSandBox();
                    this.f384674d = subCoreSandBox;
                }
            }
        }
        return (SubCoreSandBox) subCoreSandBox;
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
        return "provider ".concat(SubCoreSandBox.class.getName());
    }
}
