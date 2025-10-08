package f81;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class a extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ b f227181a;

    public a(b bVar) {
        this.f227181a = bVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        super.onAvailable(network);
        m2.j("MicroMsg.AppBrand.ConnectWifiEvents", "onAvailable, network: " + network, null);
        ConnectivityManager connectivityManager = (ConnectivityManager) a3.f181960a.getSystemService("connectivity");
        if (connectivityManager == null) {
            m2.s("MicroMsg.AppBrand.ConnectWifiEvents", "onAvailable, connectivityManager is null", null);
            return;
        }
        int i16 = Build.VERSION.SDK_INT;
        b bVar = this.f227181a;
        if (i16 >= 29) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities == null) {
                m2.s("MicroMsg.AppBrand.ConnectWifiEvents", "onAvailable, networkCapabilities is null", null);
                return;
            } else {
                bVar.a(true, networkCapabilities.hasTransport(1));
                return;
            }
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            m2.s("MicroMsg.AppBrand.ConnectWifiEvents", "onAvailable, networkInfo is null", null);
        } else {
            bVar.a(true, activeNetworkInfo.getType() == 1);
        }
    }
}
