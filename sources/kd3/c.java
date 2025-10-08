package kd3;

import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Map;
import nt0.f8;
import nt0.w7;
import nt0.x1;
import p53.u0;
import r53.k4;
import rd5.t0;

/* loaded from: classes3.dex */
public final class c implements k4 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f288510d = new ArrayList();

    @Override // r53.a
    public void b(p0 addMsgInfo, i8 i8Var, Map map) {
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        if (map == null) {
            m2.j("MicroMsg.CoverSubscribeNotifyMsgInterceptor", "afterMsgInsert, contentValues is null", null);
            return;
        }
        String str = (String) map.get(".msg.appmsg.extinfo.subscribe_cover_notify.subscribe_cover_msg_type");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        int iD1 = x8.D1(str, 0);
        m2.j("MicroMsg.CoverSubscribeNotifyMsgInterceptor", "subscribe cover msgType: " + iD1, null);
        String str2 = (String) map.get(".msg.fromusername");
        if (str2 == null) {
            str2 = "";
        }
        if (!(str2.length() == 0)) {
            synchronized ("MicroMsg.CoverSubscribeNotifyMsgInterceptor") {
                if (this.f288510d.contains(str2)) {
                    m2.j("MicroMsg.CoverSubscribeNotifyMsgInterceptor", "request exists, username: ".concat(str2), null);
                } else if (((u0) n0.c(u0.class)) == null) {
                    m2.j("MicroMsg.CoverSubscribeNotifyMsgInterceptor", "contactCommDisplayService is null", null);
                } else {
                    String strC = x1.c(str2);
                    if (!x8.K0(str2)) {
                        kotlin.jvm.internal.o.d(strC);
                        if (str2.contentEquals(strC)) {
                            synchronized ("MicroMsg.CoverSubscribeNotifyMsgInterceptor") {
                                m2.j("MicroMsg.CoverSubscribeNotifyMsgInterceptor", "prepare sync contact, username: ".concat(str2), null);
                                this.f288510d.add(str2);
                            }
                            ((t0) t0.f344539d).p(new b(this, str2));
                        }
                    }
                }
            }
        }
        if (iD1 != 0) {
            String str3 = (String) map.get(".msg.appmsg.extinfo.subscribe_cover_notify.need_notify");
            if (str3 == null) {
                str3 = "";
            }
            boolean z17 = x8.D1(str3, 0) == 1;
            m2.j("MicroMsg.CoverSubscribeNotifyMsgInterceptor", "need notify: " + z17, null);
            if (z17) {
                gd3.j jVar = (gd3.j) n0.c(gd3.j.class);
                w7 w7Var = jVar != null ? ((ed3.h) jVar).f220517d : null;
                if (w7Var instanceof f8) {
                    ((f8) w7Var).a(i8Var);
                }
            }
        }
    }

    @Override // r53.a
    public boolean f(p0 addMsgInfo, i8 i8Var, Map map) {
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        return true;
    }
}
