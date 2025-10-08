package com.tencent.mm.plugin.finder.storage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ly0;

/* loaded from: classes2.dex */
public final class m30 extends ht4.l0 {

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f120015h;

    /* renamed from: i, reason: collision with root package name */
    public static final Object f120016i;

    /* renamed from: d, reason: collision with root package name */
    public final String f120017d;

    /* renamed from: e, reason: collision with root package name */
    public final String f120018e;

    /* renamed from: f, reason: collision with root package name */
    public final ht4.i0 f120019f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f120020g;

    static {
        FinderItem.Companion.getClass();
        f120015h = new String[]{ht4.l0.getCreateSQLs(FinderItem.info, gl.d4.TABLE_NAME)};
        f120016i = new Object();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m30(ht4.i0 _db) {
        super(_db, FinderItem.info, gl.d4.TABLE_NAME, gl.d4.INDEX_CREATE);
        kotlin.jvm.internal.o.g(_db, "_db");
        FinderItem.Companion.getClass();
        this.f120017d = gl.d4.TABLE_NAME;
        this.f120019f = _db;
        yc0 yc0Var = zc0.f120756a;
        ArrayList arrayListB = yc0Var.b(ph5.c0.i(1, 2));
        this.f120020g = arrayListB;
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if ((num.intValue() & 1) != 0 && (num.intValue() & 2) == 0) {
                arrayList.add(num);
            }
        }
        String strA = yc0Var.a(arrayList, "localFlag");
        this.f120018e = strA;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedStorage", "CONDITION_POST ".concat(strA), null);
        arrayList.clear();
        Iterator it5 = this.f120020g.iterator();
        while (it5.hasNext()) {
            Integer num2 = (Integer) it5.next();
            if ((num2.intValue() & 1) != 0 || (num2.intValue() & 2) != 0) {
                arrayList.add(num2);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedStorage", "FAIL_OR_WAITING ".concat(yc0Var.a(arrayList, "localFlag")), null);
    }

    public final FinderItem G0(long j16) {
        Cursor cursorA = this.f120019f.a("SELECT * FROM FinderFeedItem  WHERE FinderFeedItem.localId=" + j16, null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return null;
        }
        FinderItem finderItem = new FinderItem();
        finderItem.convertFrom(cursorA);
        cursorA.close();
        return finderItem;
    }

    public final List O0() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f120019f.a("SELECT * FROM FinderFeedItem  WHERE localFlag IN (1, 2);", null, 2);
        while (cursorA.moveToNext()) {
            FinderItem finderItem = new FinderItem();
            finderItem.convertFrom(cursorA);
            arrayList.add(finderItem);
        }
        cursorA.close();
        return arrayList;
    }

    public final FinderItem R0(String str) {
        FinderItem finderItem = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        Cursor cursorA = this.f120019f.a("SELECT * FROM FinderFeedItem  WHERE localFlag IN (64);", null, 2);
        while (true) {
            if (!cursorA.moveToNext()) {
                break;
            }
            FinderItem finderItem2 = new FinderItem();
            finderItem2.convertFrom(cursorA);
            if (kotlin.jvm.internal.o.b(finderItem2.getClientId(), str)) {
                finderItem = finderItem2;
                break;
            }
        }
        cursorA.close();
        return finderItem;
    }

    public final FinderItem S0() {
        FinderItem finderItem = new FinderItem();
        Cursor cursorA = this.f120019f.a("SELECT * FROM FinderFeedItem  WHERE " + this.f120018e + " ORDER BY " + this.f120017d + ".localId ASC LIMIT 1", null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return null;
        }
        finderItem.convertFrom(cursorA);
        cursorA.close();
        return finderItem;
    }

    public final long d1(FinderItem finderObj) {
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        long jFa = ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Fa();
        finderObj.setLocalId(jFa);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedStorage", "new feed rowId " + this.f120019f.c(gl.d4.TABLE_NAME, gl.d4.COL_LOCALID, finderObj.convertTo()) + ' ' + ah0.b0.g(finderObj.getFeedObject()) + " localID: " + jFa, null);
        return jFa;
    }

    public final boolean x0(long j16, boolean z16) {
        ly0 ly0Var;
        LinkedList list;
        if (z16) {
            cl2.d0 d0Var = cl2.e0.f24667a;
            for (Integer num : cl2.e0.f24669c) {
                int iIntValue = num.intValue();
                cl2.d0 d0Var2 = cl2.e0.f24667a;
                d0Var2.l(iIntValue);
                LinkedList list2 = cl2.e0.f24671e.a(iIntValue).f24663c.getList(0);
                if (list2 != null && (ly0Var = (ly0) ph5.n0.Y(list2, 0)) != null && (list = ly0Var.getList(0)) != null) {
                    kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                    ah0.v.c0(list, new cl2.w(j16, c0Var));
                    if (c0Var.f292771d) {
                        d0Var2.b(cl2.e0.f24671e.a(iIntValue));
                    }
                }
            }
        }
        int iDelete = this.f120019f.delete(gl.d4.TABLE_NAME, "localId=?", new String[]{"" + j16});
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedStorage", "[deleteByLocalId] ret:" + iDelete, null);
        return iDelete > 0;
    }
}
