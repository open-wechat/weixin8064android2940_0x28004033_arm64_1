package pw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import ph5.c0;
import ph5.n0;
import uw0.b1;
import uw0.c1;
import uw0.p1;
import uw0.q0;

/* loaded from: classes13.dex */
public final class o implements c1 {

    /* renamed from: a */
    public final /* synthetic */ r f331198a;

    /* renamed from: b */
    public final /* synthetic */ SubscribeMsgRequestResult f331199b;

    public o(r rVar, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        this.f331198a = rVar;
        this.f331199b = subscribeMsgRequestResult;
    }

    @Override // uw0.c1
    public void a(b1 b1Var, boolean z16, q0 item, boolean z17) {
        kotlin.jvm.internal.o.g(b1Var, "switch");
        kotlin.jvm.internal.o.g(item, "item");
    }

    @Override // uw0.c1
    public void b(int i16, List resultData) {
        kotlin.jvm.internal.o.g(resultData, "resultData");
        m2.j("MicroMsg.BrandSubscribeMsgRequestController", "showSubscribeRequestDialog onEvent: %s, result size: %s", Integer.valueOf(i16), Integer.valueOf(resultData.size()));
        int i17 = 3;
        if (i16 == 1 || i16 == 2 || i16 == 3) {
            SubscribeMsgRequestResult subscribeMsgRequestResult = this.f331199b;
            ArrayList arrayList = subscribeMsgRequestResult.f67665h;
            r rVar = this.f331198a;
            rVar.getClass();
            ArrayList arrayList2 = new ArrayList();
            int i18 = 0;
            for (Object obj : resultData) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    c0.p();
                    throw null;
                }
                SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) arrayList.get(i18);
                if (((q0) obj).f376372a) {
                    subscribeMsgTmpItem.f67685h = 1;
                } else {
                    subscribeMsgTmpItem.f67685h = 0;
                }
                arrayList2.add(subscribeMsgTmpItem);
                i18 = i19;
            }
            arrayList.clear();
            arrayList.addAll(arrayList2);
            rVar.f331210i = subscribeMsgRequestResult.f67665h;
            rVar.f331203b = s.b(rVar.f331203b);
            rVar.f331217p = subscribeMsgRequestResult.f67672r;
            com.tencent.mm.msgsubscription.a aVar = SubscribeMsgRequestDialogUiData.f67653g;
            List listT0 = n0.T0(resultData);
            p1 p1Var = rVar.f331213l;
            rVar.f331218q = aVar.a(i16, listT0, p1Var != null ? p1Var.A.isChecked() : false);
            s sVar = s.f331221a;
            rVar.c();
            boolean z16 = subscribeMsgRequestResult.f67666i;
            rw0.b bVar = rVar.f331220s;
            if (z16) {
                bVar.f350268f = 2;
            } else {
                p1 p1Var2 = rVar.f331213l;
                bVar.f350268f = (p1Var2 == null || !p1Var2.A.isChecked()) ? 0 : 1;
            }
            if (i16 == 1) {
                i17 = 2;
            } else if (i16 != 2) {
                i17 = i16 != 3 ? 0 : 4;
            }
            rw0.e.f350287a.c(i17, bVar);
        }
    }
}
