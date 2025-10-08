package py1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes11.dex */
public final class e implements ie0.d {
    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1401315045:
                    if (str2.equals("onDestroy")) {
                        o.f331843a.d(k.f331838e);
                        break;
                    }
                    break;
                case -1064374413:
                    if (str2.equals("onActivityPreCreated")) {
                        Object obj2 = objArr != null ? objArr[0] : null;
                        Activity activity = obj2 instanceof Activity ? (Activity) obj2 : null;
                        if (activity != null) {
                            try {
                                x3.h(new b(activity, System.nanoTime(), 7));
                                break;
                            } catch (Throwable th6) {
                                m2.n("ActivityStartReportHelper", th6, "handleActivityOnCreate err", new Object[0]);
                                return;
                            }
                        }
                    }
                    break;
                case 497594859:
                    if (str2.equals("onActivityPostDestroyed")) {
                        if (objArr != null) {
                            Object obj3 = objArr[0];
                        }
                        o.f331843a.d(k.f331838e);
                        break;
                    }
                    break;
                case 1046116283:
                    str2.equals("onCreate");
                    break;
            }
        }
    }
}
