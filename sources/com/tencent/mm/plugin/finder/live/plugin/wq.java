package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.autogen.events.FinderLiveShopMsgEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.LinkedList;
import wq4.cu2;
import wq4.rh2;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class wq extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ nr f108915d;

    /* renamed from: e */
    public final /* synthetic */ String f108916e;

    /* renamed from: f */
    public final /* synthetic */ xa1 f108917f;

    /* renamed from: g */
    public final /* synthetic */ cu2 f108918g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq(nr nrVar, String str, xa1 xa1Var, cu2 cu2Var) {
        super(4);
        this.f108915d = nrVar;
        this.f108916e = str;
        this.f108917f = xa1Var;
        this.f108918g = cu2Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        y62.ju juVar;
        String string;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        rh2 resp = (rh2) obj4;
        kotlin.jvm.internal.o.g(resp, "resp");
        nr nrVar = this.f108915d;
        String str = this.f108916e;
        nr.G1(nrVar, iIntValue, iIntValue2, str.toString(), resp.getString(1), null, 16, null);
        xa1 msg = this.f108917f;
        if (iIntValue == 0 && iIntValue2 == 0) {
            y62.zt ztVar = y62.ju.f431037w;
            oh5.l[] lVarArr = new oh5.l[5];
            lVarArr[0] = new oh5.l("msg_id", String.valueOf(msg.getString(2)));
            lVarArr[1] = new oh5.l("msg_text", str);
            cu2 cu2Var = this.f108918g;
            if (cu2Var == null || (string = Long.valueOf(cu2Var.getLong(0)).toString()) == null) {
                string = "";
            }
            lVarArr[2] = new oh5.l("product_id", string);
            lVarArr[3] = new oh5.l("has_emoji", md2.k4.f304092a.t1(str) ? "1" : "0");
            lVarArr[4] = new oh5.l("has_at", (wk5.n0.A(str, "\u2005", false, 2, null) && wk5.n0.z(str, '@', false, 2, null)) ? "1" : "0");
            ztVar.a(2, ph5.c1.j(lVarArr));
        }
        if (((Boolean) x52.nl.P5.p()).booleanValue() && (juVar = (y62.ju) this.f108915d.T0(y62.ju.class)) != null) {
            kotlin.jvm.internal.o.g(msg, "msg");
            FinderLiveShopMsgEvent finderLiveShopMsgEvent = new FinderLiveShopMsgEvent();
            dl.vb vbVar = new dl.vb();
            LinkedList linkedList = new LinkedList();
            cj0.c cVar = new cj0.c();
            cVar.f23972e = Long.valueOf(juVar.Q3());
            cVar.f23973f = msg.toByteArray();
            linkedList.add(cVar);
            vbVar.f214347a = linkedList;
            vbVar.f214348b = false;
            finderLiveShopMsgEvent.f51637g = vbVar;
            IListener iListener = juVar.f431046u;
            if (iListener != null) {
                iListener.callback(finderLiveShopMsgEvent);
            }
        }
        return oh5.f0.f319900a;
    }
}
