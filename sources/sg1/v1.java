package sg1;

import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.h70;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class v1 {
    public static final String a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) a3.f181960a.getSystemService(ConnectivityManager.class);
        connectivityManager.getAllNetworks();
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            m2.s("MM.Mig.MigrationTaskUtils", "Result of active network is null", null);
            return null;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            m2.s("MM.Mig.MigrationTaskUtils", "Result of network capability is null", null);
            return null;
        }
        if (networkCapabilities.hasTransport(0)) {
            m2.s("MM.Mig.MigrationTaskUtils", "Current active network is cellular", null);
            return null;
        }
        LinkProperties linkProperties = connectivityManager.getLinkProperties(activeNetwork);
        if (linkProperties == null) {
            m2.s("MM.Mig.MigrationTaskUtils", "Result of link properties is null", null);
            return null;
        }
        Iterator<LinkAddress> it = linkProperties.getLinkAddresses().iterator();
        while (it.hasNext()) {
            InetAddress address = it.next().getAddress();
            if (address instanceof Inet4Address) {
                StringBuilder sb6 = new StringBuilder("Return current address=");
                Inet4Address inet4Address = (Inet4Address) address;
                sb6.append(inet4Address.getHostAddress());
                m2.j("MM.Mig.MigrationTaskUtils", sb6.toString(), null);
                return inet4Address.getHostAddress();
            }
        }
        m2.s("MM.Mig.MigrationTaskUtils", "Fail to get wifi ip address", null);
        return null;
    }

    public static final boolean b(h70 h70Var) {
        kotlin.jvm.internal.o.g(h70Var, "<this>");
        switch (h70Var) {
            case NOTIFY_CODE_NONE:
            case NOTIFY_CODE_PAUSE:
            case NOTIFY_CODE_FINISH:
            case NOTIFY_CODE_CANCEL:
            case NOTIFY_CODE_ERROR:
            case NOTIFY_CODE_UI_SHOW_QRCODE:
            case NOTIFY_CODE_UI_IMMIGRATION_GUIDE:
            case NOTIFY_CODE_UI_READY:
                return false;
            case NOTIFY_CODE_PREPARE_DONE:
            case NOTIFY_CODE_START:
            case NOTIFY_CODE_UI_PREPARING:
            case NOTIFY_CODE_CONV_DONE:
            case NOTIFY_CODE_IMPORTING:
            case NOTIFY_CODE_CHOOSE_IS_QUICK:
            case NOTIFY_CODE_WAIT_CHOOSE_SESSION:
            case NOTIFY_CODE_CHOOSE_SESSION:
            case NOTIFY_CODE_UI_WAIT_PC_RESP:
                return true;
            default:
                throw new oh5.j();
        }
    }
}
