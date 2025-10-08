package ia0;

import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import java.util.Collections;

/* loaded from: classes5.dex */
public enum c1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f268610d = null;

    c1() {
    }

    @Override // zq.q
    public Object get() {
        Object statusThirdShareFeatureService = this.f268610d;
        if (statusThirdShareFeatureService == null) {
            synchronized (this) {
                statusThirdShareFeatureService = this.f268610d;
                if (statusThirdShareFeatureService == null) {
                    statusThirdShareFeatureService = new StatusThirdShareFeatureService();
                    this.f268610d = statusThirdShareFeatureService;
                }
            }
        }
        return (StatusThirdShareFeatureService) statusThirdShareFeatureService;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return b1.f268607a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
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
        return "provider ".concat(StatusThirdShareFeatureService.class.getName());
    }
}
