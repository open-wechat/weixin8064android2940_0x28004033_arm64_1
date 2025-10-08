package ux;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.storage.i8;
import gf5.x40;
import gf5.y40;
import java.util.List;

/* loaded from: classes7.dex */
public final class n0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o0 f376621d;

    /* renamed from: e */
    public final /* synthetic */ i8 f376622e;

    public n0(o0 o0Var, i8 i8Var) {
        this.f376621d = o0Var;
        this.f376622e = i8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        o0 o0Var = this.f376621d;
        o0Var.getClass();
        qn4.c cVar = new qn4.c();
        i8 i8Var = this.f376622e;
        String strJ = i8Var.j();
        if (strJ == null) {
            strJ = "";
        }
        cVar.fromXml(strJ);
        bn4.b bVarM = cVar.m();
        cn4.a aVar = bVarM != null ? (cn4.a) bVarM.getCustom(bVarM.f17155e + 64) : null;
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "handleGiftMsgStatus, ecsGiftAppMsgInfo is null", null);
            return;
        }
        String strW = aVar.w();
        String strK = aVar.k();
        wx.d dVar = wx.d.f417803a;
        if (dVar.a().O0(strW)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, giftmsgid:" + strW + " has been in gift", null);
            if (aVar.u().size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, gift msg list is empty", null);
                return;
            }
            Object obj = aVar.u().get(0);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            cn4.b bVar = (cn4.b) obj;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, gift msg status:" + bVar.m() + ", status version:" + bVar.w(), null);
            str = "get(...)";
            str2 = "updateGiftMsgByCgi, gift msg list is empty";
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, giftmsgid:" + strW + " insert to db, msg locad Id:" + i8Var.getMsgId(), null);
            wx.f fVarA = dVar.a();
            long msgId = i8Var.getMsgId();
            String strV0 = i8Var.V0();
            str = "get(...)";
            str2 = "updateGiftMsgByCgi, gift msg list is empty";
            fVarA.G0(strW, msgId, strV0 != null ? strV0 : "", false, strK);
        }
        List list = o0Var.f376627e;
        if (list.contains(strW)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, giftMsgId: " + strW + " has in limit list", null);
            return;
        }
        list.add(strW);
        if (aVar.u().size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", str2, null);
            return;
        }
        Object obj2 = aVar.u().get(0);
        kotlin.jvm.internal.o.f(obj2, str);
        String strO = ((cn4.b) obj2).o();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, giftMsgId: " + strW + ", orderId: " + strO + ", start request cgi", null);
        x40 x40Var = new x40();
        x40Var.f246002d = Long.parseLong(strO);
        boolean[] zArr = x40Var.f246007i;
        zArr[2] = true;
        x40Var.f246003e = 1;
        zArr[3] = true;
        x40Var.f246005g = 1;
        zArr[5] = true;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = x40Var;
        lVar.f66575b = new y40();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmec_getpresentorder";
        lVar.f66577d = 9823;
        c3.d(lVar.a(), new y(strW, o0Var, i8Var), false);
    }
}
