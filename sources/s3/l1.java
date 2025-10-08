package s3;

import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public final class l1 {

    /* renamed from: d */
    public static String f351628d;

    /* renamed from: g */
    public static j1 f351631g;

    /* renamed from: a */
    public final Context f351632a;

    /* renamed from: b */
    public final NotificationManager f351633b;

    /* renamed from: c */
    public static final Object f351627c = new Object();

    /* renamed from: e */
    public static Set f351629e = new HashSet();

    /* renamed from: f */
    public static final Object f351630f = new Object();

    public l1(Context context) {
        this.f351632a = context;
        this.f351633b = (NotificationManager) context.getSystemService("notification");
    }

    public static Set b(Context context) {
        Set set;
        ContentResolver contentResolver = context.getContentResolver();
        ArrayList arrayList = new ArrayList();
        arrayList.add("enabled_notification_listeners");
        arrayList.add(contentResolver);
        Object obj = new Object();
        Collections.reverse(arrayList);
        String str = (String) ie0.a.k(obj, arrayList.toArray(), "androidx/core/app/NotificationManagerCompat", "getEnabledListenerPackages", "(Landroid/content/Context;)Ljava/util/Set;", "android/provider/Settings$Secure", "getString", "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        synchronized (f351627c) {
            if (str != null) {
                if (!str.equals(f351628d)) {
                    String[] strArrSplit = str.split(":", -1);
                    HashSet hashSet = new HashSet(strArrSplit.length);
                    for (String str2 : strArrSplit) {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str2);
                        if (componentNameUnflattenFromString != null) {
                            hashSet.add(componentNameUnflattenFromString.getPackageName());
                        }
                    }
                    f351629e = hashSet;
                    f351628d = str;
                }
                set = f351629e;
            } else {
                set = f351629e;
            }
        }
        return set;
    }

    public boolean a() {
        return f1.a(this.f351633b);
    }
}
