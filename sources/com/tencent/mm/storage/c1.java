package com.tencent.mm.storage;

import android.database.Cursor;

/* loaded from: classes7.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f183292d;

    public c1(h1 h1Var) {
        this.f183292d = h1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h1 h1Var = this.f183292d;
        Cursor cursorA = h1Var.f183422d.a("SELECT count(*) FROM BizTimeLineInfo", null, 0);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        if (i16 > 0) {
            int i17 = h1Var.f183424f;
            h1Var.f183424f = i17 - 1;
            if (i17 > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorage", "deleteTable start", null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorage", "deleteTable end ret=%b", Boolean.valueOf(h1Var.f183422d.i("BizTimeLineInfo", String.format("DELETE FROM %s WHERE %s IN ( SELECT %s FROM %s ORDER BY %s LIMIT %d )", "BizTimeLineInfo", "orderFlag", "orderFlag", "BizTimeLineInfo", "orderFlag", 100))));
                ((rd5.t0) rd5.t0.f344539d).k(new c1(h1Var), 10L, "BizTimeLineInfoStorageDeleteThread");
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorage", "deleteTable count: %d", Integer.valueOf(i16));
    }
}
