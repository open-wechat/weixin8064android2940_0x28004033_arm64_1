package m02;

import com.tencent.mm.network.r0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.concurrent.Future;

/* loaded from: classes9.dex */
public class f extends r0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f301641d;

    public f(i iVar) {
        this.f301641d = iVar;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        Future future;
        i iVar = this.f301641d;
        try {
            if (i16 == 0 || i16 == 3 || i16 == 2 || i16 == 5) {
                iVar.f301653d = false;
            } else {
                iVar.f301653d = true;
            }
            boolean zY = w4.y(a3.f181960a);
            m2.j("MicroMsg.offline.FavOfflineService", "onNetworkChange st:%d hasNet:%s isWifi:%B, lastIsWifi:%B", Integer.valueOf(i16), Boolean.valueOf(iVar.f301653d), Boolean.valueOf(zY), Boolean.valueOf(iVar.f301652c));
            if (!iVar.f301652c) {
                iVar.f301652c = zY;
                if (zY) {
                    iVar.e();
                    return;
                }
                return;
            }
            iVar.f301652c = zY;
            if (zY || (future = iVar.f301655f) == null) {
                return;
            }
            future.cancel(false);
        } catch (Exception e16) {
            m2.n("MicroMsg.offline.FavOfflineService", e16, "", new Object[0]);
        }
    }
}
