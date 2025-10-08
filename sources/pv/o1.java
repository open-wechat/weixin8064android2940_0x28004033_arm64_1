package pv;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final o1 f330951d = new o1();

    public o1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        cv.w0 w0Var = cv.w0.f206343a;
        if (w0Var.a()) {
            if (((long) (w0Var.i().n("key_biz_fetch_contact_create_time_fetch_last_time", 0) + w0Var.i().n("key_biz_fetch_contact_create_time_interval_in_second", 86400))) < x8.i1()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterHelper", "fetchContactCreateTimeIfNeed time not reach", null);
            } else {
                LinkedList linkedList = new LinkedList();
                Cursor cursorX = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().x("@biz.contact", null, ph5.n0.Q0(nt0.b2.g()));
                if (cursorX != null) {
                    while (cursorX.moveToNext()) {
                        try {
                            com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
                            d3Var.convertFrom(cursorX);
                            if (d3Var.q2()) {
                                zu4.d dVar = zu4.e.f447591a;
                                String strH1 = d3Var.h1();
                                kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                                if (dVar.c(strH1) <= 0) {
                                    linkedList.add(d3Var.h1());
                                }
                            }
                        } finally {
                        }
                    }
                    ai5.b.a(cursorX, null);
                    if (linkedList.isEmpty()) {
                        w0Var.i().y("key_biz_fetch_contact_create_time_fetch_last_time", x8.i1());
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterHelper", "fetchContactCreateTimeIfNeed usernameList is empty", null);
                    } else {
                        w0Var.c(linkedList);
                    }
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterHelper", "fetchContactCreateTimeIfNeed expt is off", null);
        }
        if (gk1.n.f247871a.c().f397395n == 1) {
            cv.w0.f206343a.b();
        }
        return oh5.f0.f319900a;
    }
}
