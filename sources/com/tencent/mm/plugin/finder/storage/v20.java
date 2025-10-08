package com.tencent.mm.plugin.finder.storage;

import android.database.Cursor;
import android.os.SystemClock;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class v20 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f120533e = {ht4.l0.getCreateSQLs(b32.s1.E2, "FinderContact")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f120534f;

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f120535d;

    static {
        String[] INDEX_CREATE = gl.u3.f252815t1;
        kotlin.jvm.internal.o.f(INDEX_CREATE, "INDEX_CREATE");
        ArrayList arrayList = (ArrayList) ph5.z.x0(INDEX_CREATE);
        arrayList.add(0, "DROP INDEX username_index");
        f120534f = (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(ht4.i0 storage) {
        super(storage, b32.s1.E2, "FinderContact", f120534f);
        kotlin.jvm.internal.o.g(storage, "storage");
        ht4.e0 e0Var = b32.s1.E2;
        this.f120535d = storage;
    }

    public b32.s1 x0(String username) {
        b32.s1 s1Var;
        kotlin.jvm.internal.o.g(username, "username");
        String sql = "SELECT *, rowid FROM FinderContact WHERE username = " + xu4.a0.q(username);
        long jUptimeMillis = SystemClock.uptimeMillis();
        Cursor cursorA = this.f120535d.a(sql, null, 2);
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        kotlin.jvm.internal.o.g(sql, "sql");
        new t32.r("FinderContactStorage.getContact", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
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
