package b4;

import android.net.ConnectivityManager;

/* loaded from: classes11.dex */
public abstract class a {
    public static boolean a(ConnectivityManager connectivityManager) {
        return connectivityManager.isActiveNetworkMetered();
    }
}
