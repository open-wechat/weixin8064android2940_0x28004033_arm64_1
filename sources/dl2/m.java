package dl2;

import android.content.ContentValues;
import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.d30;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.finder.storage.yc0;
import com.tencent.mm.plugin.finder.storage.zc0;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import gl.y3;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class m extends l0 {

    /* renamed from: n, reason: collision with root package name */
    public static final String[] f214848n = {l0.getCreateSQLs(e30.P, "FinderDraftItem")};

    /* renamed from: o, reason: collision with root package name */
    public static final int f214849o = 1;

    /* renamed from: d, reason: collision with root package name */
    public final String f214850d;

    /* renamed from: e, reason: collision with root package name */
    public final String f214851e;

    /* renamed from: f, reason: collision with root package name */
    public final String f214852f;

    /* renamed from: g, reason: collision with root package name */
    public final String f214853g;

    /* renamed from: h, reason: collision with root package name */
    public final String f214854h;

    /* renamed from: i, reason: collision with root package name */
    public final i0 f214855i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f214856m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(i0 _db) {
        super(_db, e30.P, "FinderDraftItem", y3.f253741u);
        kotlin.jvm.internal.o.g(_db, "_db");
        d30 d30Var = e30.N;
        this.f214850d = "FinderDraftItem";
        this.f214855i = _db;
        yc0 yc0Var = zc0.f120756a;
        ArrayList arrayListB = yc0Var.b(ph5.c0.i(1, 2, 4));
        this.f214856m = arrayListB;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if ((num.intValue() & 1) != 0 && (num.intValue() & 2) == 0 && (num.intValue() & 4) == 0) {
                arrayList.add(num);
            }
        }
        this.f214852f = yc0Var.a(arrayList, "localFlag");
        arrayList.clear();
        Iterator it5 = this.f214856m.iterator();
        while (it5.hasNext()) {
            Integer num2 = (Integer) it5.next();
            if ((num2.intValue() & 1) != 0 || (num2.intValue() & 2) != 0) {
                arrayList.add(num2);
            }
        }
        this.f214853g = yc0Var.a(arrayList, "localFlag");
        this.f214851e = "(markDeleted=0)";
        this.f214854h = "dbversion=" + f214849o;
        m2.j("Finder.FinderDraftStorage", "CONDITION_POST " + this.f214852f + "\uff1b NOT_DELETED (markDeleted=0)", null);
    }

    public static boolean x0(m mVar, long j16, boolean z16, int i16, Object obj) {
        mVar.getClass();
        m2.j("Finder.FinderDraftStorage", "deleteByLocalId " + j16, null);
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(j16);
        return mVar.f214855i.delete("FinderDraftItem", "localId=?", new String[]{sb6.toString()}) > 0;
    }

    public final boolean G0(long j16) {
        if (j16 == 0) {
            return true;
        }
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(j16);
        return this.f214855i.delete("FinderDraftItem", "objectId=?", new String[]{sb6.toString()}) > 0;
    }

    public final e30 O0(long j16) {
        Cursor cursorA = this.f214855i.a("SELECT * FROM FinderDraftItem  WHERE " + this.f214851e + " AND " + this.f214850d + ".localId=" + j16, null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return null;
        }
        e30 e30Var = new e30();
        e30Var.convertFrom(cursorA);
        cursorA.close();
        return e30Var;
    }

    public final e30 R0(long j16) {
        if (j16 == 0) {
            return null;
        }
        Cursor cursorA = this.f214855i.a("SELECT * FROM FinderDraftItem  WHERE " + this.f214850d + ".objectId=" + j16, null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return null;
        }
        e30 e30Var = new e30();
        e30Var.convertFrom(cursorA);
        cursorA.close();
        return e30Var;
    }

    public final long S0(e30 draftItem) {
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        draftItem.F0();
        if (draftItem.field_finderItem == null) {
            m2.e("Finder.FinderDraftStorage", "insertNewDraft but field_finderItem is null", null);
            return -1L;
        }
        long jFa = ((rj2.p) ((w00.e) n0.c(w00.e.class))).Fa();
        draftItem.field_localId = jFa;
        m2.j("Finder.FinderDraftStorage", "new draft rowId " + this.f214855i.c(this.f214850d, d4.COL_LOCALID, draftItem.convertTo()) + ' ' + ah0.b0.g(draftItem) + " localID: " + jFa, null);
        return jFa;
    }

    public final void d1(long j16) {
        e30 e30VarO0 = O0(j16);
        if (e30VarO0 != null) {
            m2.j("Finder.FinderDraftStorage", "markDeleted, " + e30VarO0.E0(), null);
            e30VarO0.field_markDeleted = 1;
            e1(j16, e30VarO0);
        }
    }

    public final boolean e1(long j16, e30 draftItem) {
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        draftItem.F0();
        ContentValues contentValuesConvertTo = draftItem.convertTo();
        contentValuesConvertTo.remove("rowid");
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(j16);
        return this.f214855i.e("FinderDraftItem", contentValuesConvertTo, "localId=?", new String[]{sb6.toString()}) > 0;
    }
}
