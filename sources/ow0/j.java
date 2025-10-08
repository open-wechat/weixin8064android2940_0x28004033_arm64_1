package ow0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes13.dex */
public final class j implements mw0.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgTmpItem f322733a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mw0.g f322734b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f322735c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f322736d;

    public j(SubscribeMsgTmpItem subscribeMsgTmpItem, mw0.g gVar, k kVar, String str) {
        this.f322733a = subscribeMsgTmpItem;
        this.f322734b = gVar;
        this.f322735c = kVar;
        this.f322736d = str;
    }

    @Override // mw0.j
    public void a(String bizUsername, SubscribeMsgRequestResult result) {
        o.g(bizUsername, "bizUsername");
        o.g(result, "result");
        SubscribeMsgTmpItem subscribeMsgTmpItem = this.f322733a;
        String str = subscribeMsgTmpItem.f67683f;
        int i16 = subscribeMsgTmpItem.f67687m;
        boolean z16 = false;
        boolean z17 = false;
        for (SubscribeMsgTmpItem subscribeMsgTmpItem2 : result.f67665h) {
            if (subscribeMsgTmpItem.f67683f.equals(subscribeMsgTmpItem2.f67683f)) {
                z17 = subscribeMsgTmpItem2.f67688n;
                z16 = true;
            }
        }
        mw0.h hVar = z16 ? new mw0.h(subscribeMsgTmpItem.f67687m == 1, z17) : new mw0.h(false, subscribeMsgTmpItem.f67688n);
        hVar.f307369c = subscribeMsgTmpItem.f67694t;
        hVar.f307370d = subscribeMsgTmpItem.f67695u;
        hVar.f307371e = subscribeMsgTmpItem.f67697w;
        hVar.f307372f = subscribeMsgTmpItem.f67698x;
        m2.j("MicroMsg.SubscribeStatusUpdateManager", "switchSubscribeStatus onSuccess hasResult: %b, isSubscribed: %b, switchOpen: %b", Boolean.valueOf(z16), Boolean.valueOf(hVar.f307367a), Boolean.valueOf(hVar.f307368b));
        this.f322734b.b(subscribeMsgTmpItem.f67683f, hVar);
        mw0.i iVar = this.f322735c.f322738b;
        if (iVar != null) {
            mw0.i.h(iVar, bizUsername, result.f67665h, false, false, false, 4, null);
        }
    }

    @Override // mw0.j
    public void j(int i16, int i17, String errMsg) {
        o.g(errMsg, "errMsg");
        StringBuilder sb6 = new StringBuilder("switchSubscribeStatus onError templateId: ");
        SubscribeMsgTmpItem subscribeMsgTmpItem = this.f322733a;
        sb6.append(subscribeMsgTmpItem.f67683f);
        sb6.append(", errType: ");
        sb6.append(i16);
        sb6.append(", errCode: ");
        sb6.append(i17);
        sb6.append(", errMsg: ");
        sb6.append(errMsg);
        m2.e("MicroMsg.SubscribeStatusUpdateManager", sb6.toString(), null);
        if (subscribeMsgTmpItem.f67687m == 1) {
            subscribeMsgTmpItem.f67687m = 0;
        } else {
            subscribeMsgTmpItem.f67687m = 1;
        }
        this.f322734b.a();
        mw0.i iVar = this.f322735c.f322738b;
        if (iVar != null) {
            mw0.i.h(iVar, this.f322736d, c0.k(subscribeMsgTmpItem), false, false, false, 4, null);
        }
    }
}
