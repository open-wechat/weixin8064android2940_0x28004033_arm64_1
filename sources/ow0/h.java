package ow0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class h implements mw0.j {

    /* renamed from: a */
    public final /* synthetic */ k f322726a;

    /* renamed from: b */
    public final /* synthetic */ b f322727b;

    public h(k kVar, b bVar) {
        this.f322726a = kVar;
        this.f322727b = bVar;
    }

    @Override // mw0.j
    public void a(String bizUsername, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        String str;
        int i16;
        String str2;
        SubscribeMsgRequestResult result = subscribeMsgRequestResult;
        o.g(bizUsername, "bizUsername");
        o.g(result, "result");
        k kVar = this.f322726a;
        HashSet hashSet = kVar.f322737a;
        b bVar = this.f322727b;
        hashSet.remove(bVar.f322709b);
        kVar.getClass();
        ArrayList arrayList = result.f67665h;
        String str3 = "MicroMsg.SubscribeStatusUpdateManager";
        m2.j("MicroMsg.SubscribeStatusUpdateManager", "onUpdateSubscribeUIStatusSuccess onSuccess %d, templateId: %s", Integer.valueOf(arrayList.size()), bVar.f322709b);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        int i17 = -1;
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        boolean z26 = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            str = bVar.f322709b;
            if (!zHasNext) {
                break;
            }
            SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) it.next();
            if (subscribeMsgTmpItem.f67683f.equals(str)) {
                Integer numValueOf = Integer.valueOf(subscribeMsgTmpItem.f67687m);
                int i18 = result.f67664g;
                m2.j(str3, "onUpdateSubscribeUIStatusSuccess templateId: %s, %d, cacheMax: %d, switchOpen: %b isForceNotifyTemplate: %b", subscribeMsgTmpItem.f67683f, numValueOf, Integer.valueOf(i18), Boolean.valueOf(subscribeMsgTmpItem.f67688n), Boolean.valueOf(subscribeMsgTmpItem.f67697w));
                int i19 = subscribeMsgTmpItem.f67687m;
                z18 = subscribeMsgTmpItem.f67688n;
                z16 = subscribeMsgTmpItem.f67694t;
                z17 = subscribeMsgTmpItem.f67695u;
                z19 = subscribeMsgTmpItem.f67697w;
                z26 = subscribeMsgTmpItem.f67698x;
                subscribeMsgTmpItem.f67688n = result.f67669o;
                if (i18 <= 0) {
                    subscribeMsgTmpItem.f67689o = System.currentTimeMillis() + 30000;
                    i16 = i19;
                    str2 = str3;
                } else {
                    i16 = i19;
                    str2 = str3;
                    subscribeMsgTmpItem.f67689o = System.currentTimeMillis() + (i18 * 1000);
                }
                arrayList2.add(subscribeMsgTmpItem);
                result = subscribeMsgRequestResult;
                i17 = i16;
                str3 = str2;
            } else {
                result = subscribeMsgRequestResult;
            }
        }
        mw0.h hVar = new mw0.h(i17 == 1, z18);
        hVar.f307369c = z16;
        hVar.f307370d = z17;
        hVar.f307371e = z19;
        hVar.f307372f = z26;
        mw0.g gVar = bVar.f322712e;
        if (gVar != null) {
            gVar.b(str, hVar);
        }
        mw0.i iVar = kVar.f322738b;
        if (iVar != null) {
            iVar.b(bVar.f322708a, arrayList2, z18, true, true);
        }
    }

    @Override // mw0.j
    public void j(int i16, int i17, String errMsg) {
        o.g(errMsg, "errMsg");
        StringBuilder sb6 = new StringBuilder("getSubscribeStatus onError templateId: ");
        b bVar = this.f322727b;
        sb6.append(bVar.f322709b);
        sb6.append(", errType: ");
        sb6.append(i16);
        sb6.append(", errCode: ");
        sb6.append(i17);
        sb6.append(", errMsg: ");
        sb6.append(errMsg);
        m2.e("MicroMsg.SubscribeStatusUpdateManager", sb6.toString(), null);
        this.f322726a.f322737a.remove(bVar.f322709b);
        mw0.g gVar = bVar.f322712e;
        if (gVar != null) {
            gVar.a();
        }
    }
}
