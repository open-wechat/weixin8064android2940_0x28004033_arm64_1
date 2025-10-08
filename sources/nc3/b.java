package nc3;

import android.database.Cursor;
import com.tencent.mm.plugin.newtips.model.k;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import tq4.lf;
import xu4.a0;

/* loaded from: classes9.dex */
public class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final Long f309907e = 1209600L;

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f309908f = {l0.getCreateSQLs(k.f143545y0, "NewTipsInfo2")};

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f309909g = {"CREATE INDEX IF NOT EXISTS uniqueIdIndex ON NewTipsInfo2 ( uniqueId )", "CREATE INDEX IF NOT EXISTS pathQueryIndex ON NewTipsInfo2 ( path,state,beginShowTime,disappearTime )"};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f309910d;

    public b(i0 i0Var) {
        super(i0Var, k.f143545y0, "NewTipsInfo2", f309909g);
        this.f309910d = i0Var;
    }

    public boolean G0() {
        int iDelete;
        try {
            iDelete = this.f309910d.delete("NewTipsInfo2", null, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.NewTips.NewTipsInfoStorage", "deleteAllData exception:%s", e16.toString());
            iDelete = 0;
        }
        return iDelete > 0;
    }

    public List O0(String str) {
        ArrayList arrayList = new ArrayList();
        if (x8.K0(str)) {
            return arrayList;
        }
        Cursor cursorL = this.f309910d.l("NewTipsInfo2", k.f143545y0.f264827c, "uniqueId=?", new String[]{str + ""}, null, null, null);
        if (cursorL == null) {
            return arrayList;
        }
        while (cursorL.moveToNext()) {
            k kVar = new k();
            kVar.convertFrom(cursorL);
            arrayList.add(kVar);
        }
        return arrayList;
    }

    public List R0(c cVar) {
        if (cVar == null) {
            return new ArrayList();
        }
        if (cVar.f309913c) {
            ArrayList arrayList = new ArrayList();
            String str = cVar.f309911a;
            if (!x8.K0(str)) {
                long jA = kc.a() / 1000;
                Cursor cursorL = this.f309910d.l("NewTipsInfo2", k.f143545y0.f264827c, "dynamicPath=? and state=? and beginShowTime<=? and maxClientVersion>=? and minClientVersion<=?", new String[]{str, "0", jA + "", lf.f366626g + "", lf.f366626g + ""}, null, null, null);
                if (cursorL != null) {
                    while (cursorL.moveToNext()) {
                        k kVar = new k();
                        kVar.convertFrom(cursorL);
                        if (x0(jA, kVar)) {
                            arrayList.add(kVar);
                        }
                    }
                }
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i16 = cVar.f309912b;
        if (i16 != 0) {
            long jA2 = kc.a() / 1000;
            Cursor cursorL2 = this.f309910d.l("NewTipsInfo2", k.f143545y0.f264827c, "path=? and state=? and beginShowTime<=? and maxClientVersion>=? and minClientVersion<=?", new String[]{i16 + "", "0", jA2 + "", lf.f366626g + "", lf.f366626g + ""}, null, null, null);
            if (cursorL2 != null) {
                while (cursorL2.moveToNext()) {
                    k kVar2 = new k();
                    kVar2.convertFrom(cursorL2);
                    if (x0(jA2, kVar2)) {
                        arrayList2.add(kVar2);
                    }
                }
                cursorL2.close();
            }
        }
        return arrayList2;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: S0, reason: merged with bridge method [inline-methods] */
    public boolean insert(k kVar) {
        if (kVar == null) {
            return false;
        }
        return super.insert(kVar);
    }

    public int d1(List list) {
        long jN;
        a0 a0Var;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        i0 i0Var = this.f309910d;
        if (i0Var instanceof a0) {
            a0Var = (a0) i0Var;
            jN = a0Var.n();
        } else {
            jN = -1;
            a0Var = null;
        }
        try {
            Iterator it = list.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                k kVar = (k) it.next();
                if (kVar == null ? false : update(kVar.systemRowid, kVar)) {
                    i16++;
                }
            }
            return i16;
        } finally {
            if (a0Var != null) {
                a0Var.h(jN);
            }
        }
    }

    public final boolean x0(long j16, k kVar) {
        long j17 = kVar.field_exposureTime;
        if (j17 != 0 && j16 - j17 > f309907e.longValue()) {
            return false;
        }
        long j18 = kVar.field_overdueTime;
        if (j18 == 0) {
            return j16 < kVar.field_disappearTime;
        }
        long jMin = kVar.field_exposureTime == 0 ? j18 + j16 : kVar.field_exposureDisappearTime;
        long j19 = kVar.field_disappearTime;
        if (j19 != 0) {
            jMin = Math.min(jMin, j19);
        }
        return j16 < jMin;
    }
}
