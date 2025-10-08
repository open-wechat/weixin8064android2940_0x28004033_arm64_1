package sa;

import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.zzi;

/* loaded from: classes11.dex */
public final class z extends ClassLoader {
    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z16) {
        if (!"com.google.android.gms.iid.MessengerCompat".equals(str)) {
            return super.loadClass(str, z16);
        }
        FirebaseInstanceId.m();
        return zzi.class;
    }
}
