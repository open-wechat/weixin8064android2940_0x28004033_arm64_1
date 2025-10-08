package ow0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class i implements mw0.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f322728a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f322729b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f322730c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f322731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mw0.g f322732e;

    public i(k kVar, h0 h0Var, String str, int i16, mw0.g gVar) {
        this.f322728a = kVar;
        this.f322729b = h0Var;
        this.f322730c = str;
        this.f322731d = i16;
        this.f322732e = gVar;
    }

    @Override // mw0.j
    public void a(String bizUsername, SubscribeMsgRequestResult result) {
        o.g(bizUsername, "bizUsername");
        o.g(result, "result");
        ArrayList<SubscribeMsgTmpItem> arrayList = result.f67665h;
        boolean z16 = !arrayList.isEmpty();
        mw0.g gVar = this.f322732e;
        String str = this.f322730c;
        h0 h0Var = this.f322729b;
        if (z16) {
            for (SubscribeMsgTmpItem subscribeMsgTmpItem : arrayList) {
                if (str.equals(subscribeMsgTmpItem.f67683f)) {
                    mw0.h hVar = new mw0.h(subscribeMsgTmpItem.f67687m == 1, subscribeMsgTmpItem.f67688n);
                    hVar.f307369c = subscribeMsgTmpItem.f67694t;
                    hVar.f307370d = subscribeMsgTmpItem.f67695u;
                    hVar.f307371e = subscribeMsgTmpItem.f67697w;
                    hVar.f307372f = subscribeMsgTmpItem.f67698x;
                    if (gVar != null) {
                        gVar.b(str, hVar);
                    }
                    h0Var.f292782d = subscribeMsgTmpItem;
                }
            }
        }
        Object obj = h0Var.f292782d;
        SubscribeMsgTmpItem subscribeMsgTmpItem2 = (SubscribeMsgTmpItem) obj;
        SubscribeMsgTmpItem subscribeMsgTmpItem3 = (SubscribeMsgTmpItem) obj;
        b bVar = new b(bizUsername, str, subscribeMsgTmpItem3 != null ? subscribeMsgTmpItem3.f67687m : -1, this.f322731d);
        bVar.f322712e = gVar;
        this.f322728a.a(subscribeMsgTmpItem2, bVar);
    }

    @Override // mw0.j
    public void j(int i16, int i17, String errMsg) {
        o.g(errMsg, "errMsg");
        m2.e("MicroMsg.SubscribeStatusUpdateManager", "loadSubscribeMsgList onError templateId: " + this.f322730c + ", errType: " + i16 + ", errCode: " + i17 + ", errMsg: " + errMsg, null);
        mw0.g gVar = this.f322732e;
        if (gVar != null) {
            gVar.a();
        }
    }
}
