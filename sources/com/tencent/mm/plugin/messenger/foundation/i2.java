package com.tencent.mm.plugin.messenger.foundation;

import android.database.Cursor;
import com.tencent.mm.storage.b7;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import r53.e4;
import r53.i4;
import vj.l6;
import vj.z7;

/* loaded from: classes15.dex */
public final class i2 extends ma5.c implements i4 {
    public i2(g2 g2Var) {
    }

    public void A(final Object obj) {
        y(new j2(this, obj));
        zq.g.b(e4.class, new zq.o() { // from class: com.tencent.mm.plugin.messenger.foundation.i2$$a
            @Override // zq.o
            public final boolean a(zq.n nVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                ((v10.l) ((e4) nVar)).getClass();
                ((yi.p) ((z7) bv4.n0.c(z7.class))).getClass();
                rq.a aVar = rq.a.f347725a;
                rq.a.f347726b = true;
                if (rq.a.f347727c) {
                    com.tencent.mm.sdk.platformtools.m2.j("FunctionMsg.FunctionMsgEngine", "[checkFromDb] begin!", null);
                    b7.f183256d.getClass();
                    Cursor cursorK = b7.f183258f.k("FunctionMsgItem", b7.f183257e, "status<=? and opCode!= -1", new String[]{"2"}, null, null, null, 2);
                    try {
                        ArrayList arrayList = new ArrayList();
                        cursorK.moveToFirst();
                        while (!cursorK.isAfterLast()) {
                            l6 l6Var = new l6();
                            l6Var.convertFrom(cursorK);
                            arrayList.add(l6Var);
                            cursorK.moveToNext();
                        }
                        ai5.b.a(cursorK, null);
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            l6 l6Var2 = (l6) it.next();
                            com.tencent.mm.sdk.platformtools.m2.j("FunctionMsg.FunctionMsgEngine", "[checkFromDb] item:%s", l6Var2);
                            int i16 = l6Var2.field_opCode;
                            if (i16 != -1) {
                                uq.a cVar = i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 101 ? null : new uq.c() : new uq.g() : new uq.f() : new uq.d() : new uq.i();
                                if (cVar != null) {
                                    rq.a.f347729e.a(i16, l6Var2, cVar);
                                }
                            }
                        }
                        b7.f183256d.getClass();
                        xu4.a0 a0Var = b7.f183258f;
                        com.tencent.mm.sdk.platformtools.m2.j("FunctionMsg.FunctionMsgStorage", "[deleteAllHandleFunctionMsg] ret1:" + a0Var.delete("FunctionMsgItem", "status=?", new String[]{"100"}) + " ret2:" + a0Var.delete("FunctionMsgItem", "status=?", new String[]{"3"}), null);
                        rq.a.f347727c = false;
                    } finally {
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("FunctionMsg.FunctionMsgEngine", "[beforeSyncDoCmd] isInit:" + rq.a.f347727c, null);
                return false;
            }
        });
    }

    public void B(final Object obj) {
        y(new l2(this, obj));
        zq.g.b(e4.class, new zq.o() { // from class: com.tencent.mm.plugin.messenger.foundation.i2$$c
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                ((v10.l) ((e4) nVar)).getClass();
                ((yi.p) ((z7) bv4.n0.c(z7.class))).getClass();
                rq.a aVar = rq.a.f347725a;
                rq.a.f347726b = false;
                aVar.a();
                com.tencent.mm.sdk.platformtools.m2.j("FunctionMsg.FunctionMsgEngine", "[finishSyncDoCmd] check time:%s", Long.valueOf(System.currentTimeMillis()));
                return false;
            }
        });
    }

    public void z(final Object obj) {
        y(new k2(this, obj));
        zq.g.b(e4.class, new zq.o() { // from class: com.tencent.mm.plugin.messenger.foundation.i2$$b
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                ((v10.l) ((e4) nVar)).getClass();
                ((yi.p) ((z7) bv4.n0.c(z7.class))).getClass();
                rq.a aVar = rq.a.f347725a;
                com.tencent.mm.sdk.platformtools.m2.j("FunctionMsg.FunctionMsgEngine", "[afterSyncDoCmd] check time:%s", Long.valueOf(System.currentTimeMillis()));
                return false;
            }
        });
    }
}
