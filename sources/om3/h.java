package om3;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import gl.d4;
import kotlin.Metadata;
import wk5.i0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lom3/h;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes10.dex */
public final class h implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        String strC;
        Bundle bundle = (Bundle) obj;
        String string = bundle != null ? bundle.getString(TPDownloadProxyEnum.USER_MAC) : null;
        String string2 = bundle != null ? bundle.getString("avatar") : null;
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "invoke mac:%s avatar:%s", string, string2);
        sm3.x xVarA = sm3.x.f357531k.a();
        g gVar = new g(rVar);
        xVarA.getClass();
        boolean z16 = false;
        if (!xVarA.f357536d) {
            m2.s("MicroMsg.Rtos.RtosWatchService", "handleScanResult but not init", null);
            gVar.a(0);
            return;
        }
        m2.j("MicroMsg.Rtos.RtosWatchService", "handleScanResult sha256=" + string, null);
        nm3.a aVar = xVarA.f357533a;
        if ((aVar == null || ((nm3.d) aVar).f312743b.isEnabled()) ? false : true) {
            gVar.a(13);
            return;
        }
        if (string == null || string.length() == 0) {
            gVar.a(0);
            return;
        }
        nm3.a aVar2 = xVarA.f357533a;
        String strC2 = aVar2 != null ? ((nm3.d) aVar2).c(string) : null;
        m2.j("MicroMsg.Rtos.RtosWatchService", "handleScanResult watch newmac=" + strC2 + ", avatar is " + string2, null);
        xVarA.f357541i = string2;
        xVarA.f357542j = false;
        Bundle bundle2 = (Bundle) d0.f(z9.f182649a, new IPCVoid(), s.class);
        nm3.a aVar3 = xVarA.f357533a;
        if (aVar3 != null) {
            strC = ((nm3.d) aVar3).c(bundle2 != null ? bundle2.getString(TPDownloadProxyEnum.USER_MAC, "") : null);
        } else {
            strC = null;
        }
        m2.j("MicroMsg.Rtos.RtosWatchService", "storeMac:" + strC + ", storeUsername:" + (bundle2 != null ? bundle2.getString(d4.COL_USERNAME, "") : null), null);
        if (strC == null || strC.length() == 0) {
            nm3.a aVar4 = xVarA.f357533a;
            if (aVar4 != null) {
                kotlin.jvm.internal.o.d(strC2);
                if (((nm3.d) aVar4).a(strC2)) {
                    z16 = true;
                }
            }
            if (!z16) {
                gVar.a(9);
                return;
            }
            nm3.a aVar5 = xVarA.f357533a;
            if (aVar5 != null) {
                kotlin.jvm.internal.o.d(strC2);
                ((nm3.d) aVar5).f(strC2);
            }
            gVar.a(12);
            return;
        }
        if (!(strC2 != null && i0.n(strC2, strC, true))) {
            gVar.a(11);
            return;
        }
        nm3.a aVar6 = xVarA.f357533a;
        if (aVar6 != null) {
            kotlin.jvm.internal.o.d(strC2);
            if (((nm3.d) aVar6).a(strC2)) {
                z16 = true;
            }
        }
        if (z16) {
            m2.j("MicroMsg.Rtos.RtosWatchService", "try establish channel", null);
            nm3.a aVar7 = xVarA.f357533a;
            if (aVar7 != null) {
                kotlin.jvm.internal.o.d(strC2);
                ((nm3.d) aVar7).f(strC2);
            }
            nm3.a aVar8 = xVarA.f357533a;
            if (aVar8 != null) {
                ((nm3.d) aVar8).d();
            }
        }
        gVar.a(10);
    }
}
