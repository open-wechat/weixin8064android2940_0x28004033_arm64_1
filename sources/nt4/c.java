package nt4;

import android.content.Context;
import android.net.NetworkInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes9.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f314657d;

    public c(Context context) {
        this.f314657d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            NetworkInfo networkInfoB = w4.b(this.f314657d);
            d.f314660c = networkInfoB;
            if (networkInfoB != null) {
                d.f314661d = w4.j(networkInfoB);
                d.f314662e = w4.e(d.f314660c);
            }
        } catch (Throwable th6) {
            m2.e("NetWorkCache", "UpdateNetWorkCache error : " + th6.getMessage(), null);
        }
        m2.j("NetWorkCache", "UpdateNetWorkCache updateCache, networkType = " + d.f314661d + ", iosNetworkType = " + d.f314662e, null);
    }
}
