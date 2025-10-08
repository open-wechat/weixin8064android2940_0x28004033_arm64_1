package cz;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.core.Database;
import java.util.List;
import rg0.j1;

/* loaded from: classes8.dex */
public final class e {

    /* renamed from: a */
    public final Database f206922a = new Database(j1.u().h() + "EcsWeShop.db");

    /* renamed from: b */
    public f f206923b;

    /* renamed from: c */
    public t f206924c;

    public final boolean a(List list, di5.p pVar) {
        int size = list.size();
        if (size == 0) {
            return true;
        }
        int i16 = 0;
        while (i16 < size) {
            int iMin = Math.min(100, size - i16) + i16;
            if (iMin > size) {
                return false;
            }
            if (!((Boolean) pVar.invoke(list.subList(i16, iMin), Long.valueOf(c() + 1))).booleanValue()) {
                return false;
            }
            i16 = iMin;
        }
        return true;
    }

    public final boolean b(di5.l transactionHandle) {
        kotlin.jvm.internal.o.g(transactionHandle, "transactionHandle");
        try {
            this.f206922a.runTransaction(new a(transactionHandle, this));
            return true;
        } catch (Exception e16) {
            m2.n("EcsWeShopDB", e16, "runTransaction error: " + e16.getMessage(), new Object[0]);
            return false;
        }
    }

    public final long c() {
        t tVar = this.f206924c;
        if (tVar == null) {
            return 0L;
        }
        try {
            Value value = tVar.f206977a.getValue(op.b.f321253m.max());
            if (value != null) {
                return value.getLong();
            }
            return 0L;
        } catch (Exception e16) {
            m2.n("EcsWeShopItemStorage", e16, "getMaxUpdateSeq error: " + e16.getMessage(), new Object[0]);
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(op.d r9, gf5.s6 r10, long r11) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cz.e.d(op.d, gf5.s6, long):void");
    }
}
