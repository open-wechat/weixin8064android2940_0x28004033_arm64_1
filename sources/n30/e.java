package n30;

import bv4.n0;
import c30.i;
import com.tencent.mm.autogen.events.SendImageMsgEvent;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.i8;
import d30.c0;
import d30.o0;
import h30.l;
import java.lang.reflect.InvocationTargetException;
import k30.g;
import kotlin.jvm.internal.o;
import nt0.w1;
import o30.r;
import qr.s0;
import qr.x0;
import rd5.t0;
import sn0.g0;

/* loaded from: classes7.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        final i8 i8Var = ((SendImageMsgEvent) iEvent).f52093g.f213541a;
        ((t0) t0.f344539d).h(new Runnable() { // from class: n30.e$$a
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                i8 i8Var2 = i8Var;
                i8 i8VarS1 = g0.S1(i8Var2.V0(), i8Var2.getMsgId());
                if (i8VarS1 == null || i8VarS1.P0() != 0) {
                    if (i8VarS1 != null) {
                        m2.j("MicroMsg.SendImageMsgListener", "sendImg already send msgId:%s msgSvrId:%s", Long.valueOf(i8VarS1.getMsgId()), Long.valueOf(i8VarS1.P0()));
                        return;
                    } else {
                        m2.j("MicroMsg.SendImageMsgListener", "sendImg msg not exist msgId:%s", Long.valueOf(i8VarS1.getMsgId()));
                        return;
                    }
                }
                i8VarS1.C1(1);
                int iS = g0.U0.s(i8VarS1.V0(), i8VarS1.getMsgId(), i8VarS1);
                ((i) ((c0) n0.c(c0.class))).getClass();
                e0 e0VarV2 = c2.ya().v2(i8VarS1);
                if (e0VarV2 == null) {
                    m2.j("MicroMsg.SendImageMsgListener", "sendImg imgInfo is null msgId:%s", Long.valueOf(i8VarS1.getMsgId()));
                    return;
                }
                String strV0 = i8VarS1.V0();
                if (strV0 == null) {
                    strV0 = "";
                }
                m2.j("MicroMsg.SendImageMsgListener", "sendImg updateRet:%s msgId:%s imgLocalId:%s", Integer.valueOf(iS), Long.valueOf(i8VarS1.getMsgId()), Long.valueOf(e0VarV2.f66876a));
                l lVar = new l(i8VarS1.getMsgId(), i8VarS1.getCreateTime(), e0VarV2.f66876a, strV0);
                if (!x8.K0(i8Var2.j())) {
                    wn4.b bVar = new wn4.b();
                    bVar.fromXml(i8Var2.j(), "msg");
                    if (bVar.k() != null) {
                        lVar.f258682s = bVar;
                    }
                }
                y30.n nVar = (y30.n) ((r) ((x0) n0.c(x0.class))).Na(strV0, i8VarS1.getMsgId());
                String str = (String) nVar.a(l30.c.f295459e).f319907d;
                o.g(str, "<set-?>");
                lVar.f258669f = str;
                String str2 = (String) nVar.a(l30.c.f295460f).f319907d;
                o.g(str2, "<set-?>");
                lVar.f258672i = str2;
                oh5.l lVarA = nVar.a(l30.c.f295461g);
                String str3 = (String) lVarA.f319907d;
                o.g(str3, "<set-?>");
                lVar.f258670g = str3;
                if (y1.g(str3)) {
                    lVar.f258673j = str3;
                } else {
                    String str4 = (String) lVarA.f319908e;
                    o.g(str4, "<set-?>");
                    lVar.f258673j = str4;
                }
                String str5 = (String) nVar.a(l30.c.f295462h).f319907d;
                o.g(str5, "<set-?>");
                lVar.f258671h = str5;
                on4.a aVarPa = ((t30.b) ((s0) n0.c(s0.class))).Pa(i8VarS1);
                lVar.f258675l = aVarPa.u();
                lVar.f258676m = aVarPa.r();
                lVar.f258677n = e0VarV2.f66894s;
                String str6 = e0VarV2.f66887l;
                if (str6 == null) {
                    str6 = "";
                }
                lVar.f258674k = str6;
                String str7 = i8VarS1.G;
                if (str7 == null) {
                    str7 = "";
                }
                lVar.f258678o = str7;
                String strX1 = i8VarS1.X1();
                if (strX1 == null) {
                    strX1 = "";
                }
                lVar.f258680q = strX1;
                on4.d dVar = new on4.d();
                String strX12 = i8VarS1.X1();
                if (strX12 == null) {
                    strX12 = "";
                }
                dVar.fromXml(strX12);
                lVar.f258683t = dVar.o().y();
                o0 o0Var = new o0();
                o0Var.f207679a = e0VarV2.f66895t;
                o0Var.f207692n = e0VarV2.f66884i;
                o0Var.f207684f = i8VarS1.G;
                o0Var.f207697s = lVar.f258682s;
                boolean zJ = e0VarV2.j();
                String str8 = x8.K0(lVar.f258671h) ? lVar.f258670g : lVar.f258671h;
                String strS = w1.s();
                g gVar = new g(str8, zJ ? 1 : 0, strS == null ? "" : strS, strV0, o0Var);
                gVar.f285961i = "send_image_event";
                lVar.f258679p = zJ ? 1 : 0;
                ((r) ((x0) n0.c(x0.class))).cb(gVar, lVar);
            }
        }, "Thread_SendImageMsgListener");
        return false;
    }
}
