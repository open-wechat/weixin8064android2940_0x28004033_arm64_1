package gu;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.database.SQLiteDiskIOException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class k {

    /* renamed from: a */
    public static final k f255954a = new k();

    /* renamed from: b */
    public static final oh5.g f255955b = oh5.h.a(i.f255941d);

    /* renamed from: c */
    public static boolean f255956c;

    static {
        bv4.n0.c(y20.i.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List a(gu.k r4, java.util.List r5) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r4.getClass()
            g.d r0 = g.d.C
            java.util.List r4 = r4.e(r0)     // Catch: com.tencent.wcdb.database.SQLiteDiskIOException -> La
            goto L21
        La:
            r4 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "collectAllBrandServiceCovHasNoParentRef, db access failed, "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r0 = 0
            java.lang.String r1 = "MicroMsg.BrandServiceEntryStrategy"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r4, r0)
            ph5.p0 r4 = ph5.p0.f327427d
        L21:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L2a:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L55
            java.lang.Object r1 = r5.next()
            r2 = r1
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = r4.contains(r2)
            if (r3 == 0) goto L4e
            java.lang.String r3 = "username"
            kotlin.jvm.internal.o.g(r2, r3)
            java.lang.String[] r3 = xu.a.f427629b
            boolean r2 = xn.a.b(r3, r2)
            r3 = 1
            r2 = r2 ^ r3
            if (r2 == 0) goto L4e
            goto L4f
        L4e:
            r3 = 0
        L4f:
            if (r3 == 0) goto L2a
            r0.add(r1)
            goto L2a
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gu.k.a(gu.k, java.util.List):java.util.List");
    }

    public final void b(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceEntryStrategy", "applyBrandServiceEntryEnable, enable: " + z16 + ", has checked: " + d().f("key_mmkv_had_enable_brand_service_entry_2") + ", current status: " + d().getBoolean("key_mmkv_had_enable_brand_service_entry_2", false), null);
        ((rd5.t0) rd5.t0.f344539d).p(new j(z16));
        if (d().f("key_mmkv_had_enable_brand_service_entry_2") && z16 == d().getBoolean("key_mmkv_had_enable_brand_service_entry_2", false)) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).p(new e(z16));
    }

    public final List c(di5.l lVar) {
        try {
            return f(lVar);
        } catch (SQLiteDiskIOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandServiceEntryStrategy", "collectBrandServiceUsernameList, db access failed, " + e16, null);
            return ph5.p0.f327427d;
        }
    }

    public final r4 d() {
        return (r4) ((oh5.n) f255955b).getValue();
    }

    public final List e(di5.l lVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        Cursor cursorS = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().s(1, null, null, -1);
        if (cursorS == null) {
            return arrayList;
        }
        try {
            if (cursorS.moveToFirst()) {
                do {
                    com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
                    p3Var.convertFrom(cursorS);
                    if (((Boolean) lVar.invoke(p3Var)).booleanValue()) {
                        arrayList.add(p3Var.l1());
                    }
                } while (cursorS.moveToNext());
            }
            ai5.b.a(cursorS, null);
            return arrayList;
        } finally {
        }
    }

    public final List f(di5.l lVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        Cursor cursorX = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().x("@biz.contact", null, null);
        if (cursorX == null) {
            return arrayList;
        }
        try {
            if (cursorX.moveToFirst()) {
                do {
                    com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
                    d3Var.convertFrom(cursorX);
                    if (d3Var.p2() && d3Var.u2() && ((Boolean) lVar.invoke(d3Var)).booleanValue()) {
                        arrayList.add(d3Var.h1());
                    }
                } while (cursorX.moveToNext());
            }
            ai5.b.a(cursorX, null);
            return arrayList;
        } finally {
        }
    }
}
