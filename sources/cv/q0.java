package cv;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.Iterator;
import java.util.LinkedList;
import r53.i3;
import wq4.k50;
import wq4.tg3;

/* loaded from: classes4.dex */
public final class q0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final q0 f206306a = new q0();

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetUserContactListResp");
            LinkedList contact_list = ((tg3) fVar2).f410740d;
            kotlin.jvm.internal.o.f(contact_list, "contact_list");
            Iterator it = contact_list.iterator();
            while (it.hasNext()) {
                d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(((k50) it.next()).f402896d, true);
                if (d3VarN != null) {
                    d3VarN.J1(r0.f402897e);
                }
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().o0(d3VarN.h1(), d3VarN);
            }
            w0.f206343a.i().y("key_biz_fetch_contact_create_time_fetch_last_time", x8.i1());
        } else {
            w0 w0Var = w0.f206343a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizFlutterHelper", "fetchContactCreateTimeIfNeed error:" + fVar.f66520a + ' ' + fVar.f66521b, null);
        }
        return oh5.f0.f319900a;
    }
}
