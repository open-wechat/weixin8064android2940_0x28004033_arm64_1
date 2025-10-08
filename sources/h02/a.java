package h02;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import ml4.n0;
import vz1.d2;
import vz1.g3;
import vz1.h3;
import vz1.h4;
import vz1.s1;
import zq.g;
import zq.q;

/* loaded from: classes10.dex */
public class a extends l0 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final i0 f257219d;

    /* renamed from: e, reason: collision with root package name */
    public final List f257220e;

    public a(i0 i0Var) {
        super(i0Var, s1.U, "FavCdnInfo", null);
        this.f257220e = new CopyOnWriteArrayList();
        this.f257219d = i0Var;
    }

    @Override // vz1.h3
    public List A1(long j16) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f257219d.a("select * from FavCdnInfo where favLocalId = " + j16, null, 2);
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                s1 s1Var = new s1();
                s1Var.convertFrom(cursorA);
                arrayList.add(s1Var);
            }
            cursorA.close();
        }
        arrayList.size();
        return arrayList;
    }

    @Override // vz1.h3
    public s1 B8(String str) {
        s1 s1Var = null;
        if (x8.K0(str)) {
            m2.e("MicroMsg.FavCdnStorage", "md5 null", null);
            return null;
        }
        Cursor cursorA = this.f257219d.a("select * from FavCdnInfo where dataId = '" + str + "'", null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            s1Var = new s1();
            s1Var.convertFrom(cursorA);
        }
        cursorA.close();
        return s1Var;
    }

    @Override // vz1.h3
    public void C1(g3 g3Var) {
        if (g3Var != null) {
            List list = this.f257220e;
            if (((CopyOnWriteArrayList) list).contains(g3Var)) {
                return;
            }
            ((CopyOnWriteArrayList) list).add(g3Var);
        }
    }

    @Override // vz1.h3
    public boolean H8(long j16) {
        s1 s1Var = new s1();
        s1Var.field_favLocalId = j16;
        return delete(s1Var, "favLocalId");
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public boolean insert(s1 s1Var) {
        if (s1Var == null || !super.insert(s1Var)) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f257220e).iterator();
        while (it.hasNext()) {
            g3 g3Var = (g3) it.next();
            if (g3Var != null) {
                g3Var.r5(s1Var);
            }
        }
        Iterator it5 = ((zq.c) g.f(h4.class)).all().iterator();
        while (it5.hasNext()) {
            ((n0) ((h4) ((q) it5.next()).get())).f(s1Var);
        }
        return true;
    }

    @Override // vz1.h3
    public List P8(long j16) {
        LinkedList linkedList = new LinkedList();
        Cursor cursorA = this.f257219d.a("select * from FavCdnInfo where favLocalId = " + j16 + " and type = 0 and status = 3", null, 2);
        if (cursorA != null && cursorA.moveToFirst()) {
            do {
                s1 s1Var = new s1();
                s1Var.convertFrom(cursorA);
                linkedList.add(s1Var);
            } while (cursorA.moveToNext());
        }
        if (cursorA != null) {
            cursorA.close();
        }
        linkedList.size();
        return linkedList;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: U1, reason: merged with bridge method [inline-methods] */
    public boolean update(s1 s1Var, String... strArr) {
        if (!super.update(s1Var, strArr)) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f257220e).iterator();
        while (it.hasNext()) {
            g3 g3Var = (g3) it.next();
            if (g3Var != null) {
                g3Var.r5(s1Var);
            }
        }
        Iterator it5 = ((zq.c) g.f(h4.class)).all().iterator();
        while (it5.hasNext()) {
            ((n0) ((h4) ((q) it5.next()).get())).f(s1Var);
        }
        return true;
    }

    @Override // vz1.h3
    public void U5(long j16) {
        this.f257219d.i("FavCdnInfo", String.format("delete from %s where %s = %d and %s = %d", "FavCdnInfo", "favLocalId", Long.valueOf(j16), "type", 0));
    }

    @Override // vz1.h3
    public int h7(long j16, int i16) {
        Cursor cursorA = this.f257219d.a("select status from FavCdnInfo where favLocalId = " + j16 + " and type = " + i16, null, 2);
        if (cursorA == null) {
            return 3;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return 3;
        }
        boolean z16 = true;
        boolean z17 = true;
        boolean z18 = true;
        do {
            int i17 = cursorA.getInt(0);
            if (i17 == 1) {
                cursorA.close();
                return 1;
            }
            if (i17 != 4) {
                z17 = false;
            }
            if (i17 != 2) {
                z16 = false;
            }
            if (i17 != 3) {
                z18 = false;
            }
        } while (cursorA.moveToNext());
        cursorA.close();
        if (z16) {
            return 2;
        }
        if (z17) {
            return 4;
        }
        return z18 ? 3 : 0;
    }

    @Override // ht4.l0
    /* renamed from: q2, reason: merged with bridge method [inline-methods] */
    public boolean delete(s1 s1Var, String... strArr) {
        if (!super.delete(s1Var, strArr)) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f257220e).iterator();
        while (it.hasNext()) {
            g3 g3Var = (g3) it.next();
            if (g3Var != null) {
                g3Var.r5(s1Var);
            }
        }
        Iterator it5 = ((zq.c) g.f(h4.class)).all().iterator();
        while (it5.hasNext()) {
            ((n0) ((h4) ((q) it5.next()).get())).f(s1Var);
        }
        return true;
    }

    @Override // vz1.h3
    public void y0(g3 g3Var) {
        if (g3Var != null) {
            ((CopyOnWriteArrayList) this.f257220e).remove(g3Var);
        }
    }

    @Override // vz1.h3
    public void y8(d2 d2Var) {
        boolean z16 = x8.f182599a;
        this.f257219d.i("FavCdnInfo", "update FavCdnInfo set status = 1,modifyTime = " + System.currentTimeMillis() + " where favLocalId = " + d2Var.field_localId + " and type = 0 and status <> 3");
    }
}
