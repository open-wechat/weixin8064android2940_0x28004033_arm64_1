package gu4;

import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n f256205d = new n();

    public n() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Pair it = (Pair) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.s("MicoMsg.proc.ServiceConnection", "detach service: " + ((String) it.first) + '@' + ((WeakReference) it.second).get(), null);
        try {
            ServiceConnection serviceConnection = (ServiceConnection) ((WeakReference) it.second).get();
            if (serviceConnection != null) {
                a3.f181960a.unbindService(serviceConnection);
            }
        } catch (Exception e16) {
            m2.s("MicoMsg.proc.ServiceConnection", "unbindService fail: " + e16.getMessage(), null);
        }
        try {
            a3.f181960a.stopService(new Intent(a3.f181960a, Class.forName((String) it.first)));
        } catch (Exception e17) {
            m2.s("MicoMsg.proc.ServiceConnection", "stopService fail: " + e17.getMessage(), null);
        }
        return Boolean.TRUE;
    }
}
