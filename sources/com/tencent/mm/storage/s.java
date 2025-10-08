package com.tencent.mm.storage;

import android.database.Cursor;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u f183766d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(u uVar) {
        super(0);
        this.f183766d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f183766d;
        uVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        xu4.a0 a0Var = uVar.f183806d;
        Cursor cursorA = a0Var.a("SELECT count(*) FROM BizAdInfo", null, 0);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        if (i16 > 100) {
            String str = String.format("DELETE FROM %s WHERE %s IN ( SELECT %s FROM %s ORDER BY %s LIMIT %d )", Arrays.copyOf(new Object[]{"BizAdInfo", "aId", "aId", "BizAdInfo", "exposeTime", 50}, 6));
            kotlin.jvm.internal.o.f(str, "format(...)");
            a0Var.i("BizAdInfo", str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAdInfoStorage", "deleteTooOldData delete cost: %d, count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(i16));
        }
        return oh5.f0.f319900a;
    }
}
