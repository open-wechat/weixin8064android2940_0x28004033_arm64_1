package com.tencent.mm.plugin.finder.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.SystemClock;

/* loaded from: classes9.dex */
public final class u40 extends ht4.l0 implements pp2.a8 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f120485e = {"CREATE INDEX IF NOT EXISTS FinderMsgContactStorage_username_index ON FinderMsgContactStorage(username)"};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f120486f = {ht4.l0.getCreateSQLs(b32.s1.E2, "FinderMsgContactStorage")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f120487d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u40(ht4.i0 storage) {
        super(storage, b32.s1.E2, "FinderMsgContactStorage", f120485e);
        kotlin.jvm.internal.o.g(storage, "storage");
        ht4.e0 e0Var = b32.s1.E2;
        this.f120487d = storage;
    }

    public long G0(b32.s1 contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
        ContentValues contentValuesConvertTo = contact.convertTo();
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jC = this.f120487d.c("FinderMsgContactStorage", "", contentValuesConvertTo);
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        new t32.r("FinderMsgStrangerContactStorage.insertContact", wk5.i0.s("insertContact", ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MsgContactStorage", "insert contact " + contact + ' ' + jC, null);
        return jC;
    }

    public final void O0(b32.s1 s1Var) {
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        String strG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).pe().G0(s1Var.O0(), 3);
        o3VarFa.k0(s1Var.O0());
        o3VarFa.k0(strG0);
    }

    public boolean R0(b32.s1 ct5, boolean z16) {
        boolean zS0;
        kotlin.jvm.internal.o.g(ct5, "ct");
        if (z16) {
            ct5.field_updateTime = nt0.kc.c();
        }
        if (x0(ct5.O0()) == null) {
            long jG0 = G0(ct5);
            ct5.systemRowid = jG0;
            zS0 = jG0 > 0;
        } else {
            zS0 = S0(ct5);
        }
        if (zS0) {
            O0(ct5);
            doNotify("FinderMsgContactStorage", 4, ct5.O0());
        }
        return zS0;
    }

    public boolean S0(b32.s1 contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
        ContentValues contentValuesConvertTo = contact.convertTo();
        contentValuesConvertTo.remove("rowid");
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iE = this.f120487d.e("FinderMsgContactStorage", contentValuesConvertTo, "username=?", new String[]{"" + contact.field_username});
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        new t32.r("FinderMsgStrangerContactStorage.updateContact", wk5.i0.s("updateContact", ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MsgContactStorage", "updateContact " + contact.S0() + ' ' + iE, null);
        if (iE > 0) {
            O0(contact);
        }
        return iE > 0;
    }

    public b32.s1 x0(String username) {
        b32.s1 s1Var;
        kotlin.jvm.internal.o.g(username, "username");
        String sql = "SELECT *, rowid FROM FinderMsgContactStorage WHERE username = " + xu4.a0.q(username);
        long jUptimeMillis = SystemClock.uptimeMillis();
        Cursor cursorA = this.f120487d.a(sql, null, 2);
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        kotlin.jvm.internal.o.g(sql, "sql");
        new t32.r("FinderMsgStrangerContactStorage.getContact", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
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
