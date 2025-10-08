package pa;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class b implements a {

    /* renamed from: b, reason: collision with root package name */
    public static volatile a f325906b;

    /* renamed from: a, reason: collision with root package name */
    public final AppMeasurement f325907a;

    public b(AppMeasurement appMeasurement) {
        Preconditions.checkNotNull(appMeasurement);
        this.f325907a = appMeasurement;
        new ConcurrentHashMap();
    }

    public static a getInstance(Context context) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (f325906b == null) {
            synchronized (a.class) {
                if (f325906b == null) {
                    f325906b = new b(AppMeasurement.getInstance(context));
                }
            }
        }
        return f325906b;
    }

    public void logEvent(String str, String str2, Bundle bundle) {
        boolean z16;
        String str3;
        if (bundle == null) {
            bundle = new Bundle();
        }
        boolean z17 = true;
        if (!(!qa.b.f334026b.contains(str))) {
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                "Origin not allowed : ".concat(strValueOf);
                return;
            }
            return;
        }
        if (qa.b.f334025a.contains(str2)) {
            z16 = false;
            break;
        }
        Iterator it = qa.b.f334027c.iterator();
        while (it.hasNext()) {
            if (bundle.containsKey((String) it.next())) {
                z16 = false;
                break;
            }
        }
        z16 = true;
        if (z16) {
            if ("_cmp".equals(str2)) {
                if (!qa.b.f334026b.contains(str)) {
                    Iterator it5 = qa.b.f334027c.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            str.getClass();
                            if (str.equals(AppMeasurement.FCM_ORIGIN)) {
                                str3 = "fcm_integration";
                            } else if (str.equals("fdl")) {
                                str3 = "fdl_integration";
                            }
                            bundle.putString("_cis", str3);
                        } else if (bundle.containsKey((String) it5.next())) {
                            break;
                        }
                    }
                } else {
                    z17 = false;
                }
            }
            if (z17) {
                this.f325907a.logEventInternal(str, str2, bundle);
            }
        }
    }

    public void setUserProperty(String str, String str2, Object obj) {
        boolean z16 = true;
        if (!(!qa.b.f334026b.contains(str))) {
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                "Origin not allowed : ".concat(strValueOf);
                return;
            }
            return;
        }
        if (qa.b.f334028d.contains(str2)) {
            z16 = false;
            break;
        }
        Iterator it = qa.b.f334029e.iterator();
        while (it.hasNext()) {
            if (str2.matches((String) it.next())) {
                z16 = false;
                break;
            }
        }
        if (!z16) {
            String strValueOf2 = String.valueOf(str2);
            if (strValueOf2.length() != 0) {
                "User Property not allowed : ".concat(strValueOf2);
                return;
            }
            return;
        }
        if ((!str2.equals("_ce1") && !str2.equals("_ce2")) || str.equals(AppMeasurement.FCM_ORIGIN) || str.equals("frc")) {
            this.f325907a.setUserPropertyInternal(str, str2, obj);
        } else if (str2.length() != 0) {
            "User Property not allowed for this origin: ".concat(str2);
        }
    }
}
