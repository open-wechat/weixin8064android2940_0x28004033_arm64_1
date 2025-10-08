package com.tencent.mm.plugin.finder.storage;

import android.database.Cursor;
import android.os.SystemClock;

/* loaded from: classes9.dex */
public final class t40 extends ht4.l0 implements pp2.x7 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f120433e = {"CREATE INDEX IF NOT EXISTS FinderMsgAliasContactStorage_username_index ON FinderMsgAliasContactStorage(username)"};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f120434f = {ht4.l0.getCreateSQLs(b32.s1.E2, "FinderMsgAliasContactStorage")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f120435d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t40(ht4.i0 storage) {
        super(storage, b32.s1.E2, "FinderMsgAliasContactStorage", f120433e);
        kotlin.jvm.internal.o.g(storage, "storage");
        ht4.e0 e0Var = b32.s1.E2;
        this.f120435d = storage;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean G0(b32.s1 r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.storage.t40.G0(b32.s1, boolean):boolean");
    }

    public b32.s1 x0(String username) {
        b32.s1 s1Var;
        kotlin.jvm.internal.o.g(username, "username");
        String sql = "SELECT *, rowid FROM FinderMsgAliasContactStorage WHERE username = " + xu4.a0.q(username);
        long jUptimeMillis = SystemClock.uptimeMillis();
        Cursor cursorA = this.f120435d.a(sql, null, 2);
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        kotlin.jvm.internal.o.g(sql, "sql");
        new t32.r("FinderMsgAliasContactStorage.getContact", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        boolean z16 = false;
        if (cursorA != null) {
            try {
                if (cursorA.moveToFirst()) {
                    z16 = true;
                }
            } finally {
            }
        }
        if (z16) {
            s1Var = new b32.s1();
            s1Var.convertFrom(cursorA);
        } else {
            s1Var = null;
        }
        ai5.b.a(cursorA, null);
        return s1Var;
    }
}
