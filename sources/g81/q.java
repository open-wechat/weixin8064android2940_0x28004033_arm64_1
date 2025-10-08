package g81;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.c0;

/* loaded from: classes10.dex */
public final class q implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f236738a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f236739b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f236740c;

    public q(int i16, c0 c0Var, di5.a aVar, g gVar) {
        this.f236738a = c0Var;
        this.f236739b = aVar;
        this.f236740c = gVar;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        Integer next;
        if (4660 != i16) {
            return false;
        }
        this.f236738a.f292771d = true;
        ArrayList<Integer> integerArrayListExtra = intent != null ? intent.getIntegerArrayListExtra("android.provider.extra.WIFI_NETWORK_RESULT_LIST") : null;
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "tryKeepConnectedWifi, onActivityResult, resultCode: " + i17 + ", addWifiNetworkResultList: " + integerArrayListExtra, null);
        di5.a aVar = this.f236739b;
        g gVar = this.f236740c;
        if (i17 != -1 || x8.L0(integerArrayListExtra)) {
            aVar.invoke();
            gVar.b("user denied");
        } else {
            kotlin.jvm.internal.o.d(integerArrayListExtra);
            Iterator<Integer> it = integerArrayListExtra.iterator();
            while (it.hasNext() && ((next = it.next()) == null || next.intValue() != 0)) {
                aVar.invoke();
                if (next != null && next.intValue() == 2) {
                    gVar.b("wifi config already exists");
                } else {
                    g.c(gVar, null, 1, null);
                }
            }
        }
        return true;
    }
}
