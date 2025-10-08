package com.tencent.mm.storage;

import android.database.Cursor;

/* loaded from: classes4.dex */
public final class h4 {

    /* renamed from: a */
    public static final h4 f183430a = new h4();

    /* renamed from: b */
    public static final mn0.i f183431b = new mn0.i(500);

    public final i4 a(int i16) {
        uu4.b bVar;
        Integer numValueOf = Integer.valueOf(i16);
        mn0.i iVar = f183431b;
        i4 i4Var = (i4) iVar.get(numValueOf);
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            i4 i4Var2 = new i4();
            i4Var2.f183481a = i16;
            return i4Var2;
        }
        if (i4Var != null) {
            return i4Var;
        }
        r4 r4VarF = r4.f();
        synchronized (r4VarF.f183736a) {
            bVar = r4VarF.f183750o;
        }
        bVar.getClass();
        i4 i4Var3 = new i4();
        i4Var3.f183481a = i16;
        try {
            Cursor cursorL = bVar.f376112d.l("EmojiDesignerProduct", uu4.a.f376110r.f264827c, "designerUin=? ", new String[]{i16 + ""}, null, null, null);
            if (cursorL != null) {
                while (cursorL.moveToNext()) {
                    try {
                        uu4.a aVar = new uu4.a();
                        aVar.convertFrom(cursorL);
                        i4Var3.f183482b.add(aVar);
                    } finally {
                    }
                }
            }
            if (cursorL != null) {
                cursorL.close();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.EmojiDesignerProductStorage", e16, "", new Object[0]);
        }
        iVar.put(Integer.valueOf(i16), i4Var3);
        return i4Var3;
    }
}
