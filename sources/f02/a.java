package f02;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.orm.Field;
import da5.m;
import ht4.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import ml4.n0;
import vz1.d2;
import vz1.g3;
import vz1.h3;
import vz1.h4;
import vz1.s1;
import zq.q;

/* loaded from: classes10.dex */
public class a extends q0 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final Database f224790d;

    /* renamed from: e, reason: collision with root package name */
    public final Table f224791e;

    /* renamed from: f, reason: collision with root package name */
    public final List f224792f = new CopyOnWriteArrayList();

    public a(Database database) {
        this.f224790d = database;
        this.f224791e = database.getTable("FavCdnInfo", da5.b.f209580b);
    }

    public static m e0(s1 s1Var) {
        if (s1Var == null) {
            return null;
        }
        m mVar = new m();
        mVar.f209676a = s1Var.field_dataId;
        mVar.f209677b = s1Var.field_favLocalId;
        mVar.f209678c = s1Var.field_type;
        mVar.f209679d = s1Var.field_cdnUrl;
        mVar.f209680e = s1Var.field_cdnKey;
        mVar.f209681f = s1Var.field_totalLen;
        mVar.f209682g = s1Var.field_offset;
        mVar.f209683h = s1Var.field_status;
        mVar.f209684i = s1Var.field_path;
        mVar.f209685j = s1Var.field_dataType;
        mVar.f209686k = s1Var.field_modifyTime;
        mVar.f209687l = s1Var.field_extFlag;
        mVar.f209688m = s1Var.field_attrFlag;
        mVar.f209689n = s1Var.field_retryTime;
        return mVar;
    }

    public static List q0(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(s0((m) it.next()));
        }
        return arrayList;
    }

    public static s1 s0(m mVar) {
        if (mVar == null) {
            return null;
        }
        s1 s1Var = new s1();
        s1Var.field_dataId = mVar.f209676a;
        s1Var.field_favLocalId = mVar.f209677b;
        s1Var.field_type = mVar.f209678c;
        s1Var.field_cdnUrl = mVar.f209679d;
        s1Var.field_cdnKey = mVar.f209680e;
        s1Var.field_totalLen = mVar.f209681f;
        s1Var.field_offset = mVar.f209682g;
        s1Var.field_status = mVar.f209683h;
        s1Var.field_path = mVar.f209684i;
        s1Var.field_dataType = mVar.f209685j;
        s1Var.field_modifyTime = mVar.f209686k;
        s1Var.field_extFlag = mVar.f209687l;
        s1Var.field_attrFlag = mVar.f209688m;
        s1Var.field_retryTime = mVar.f209689n;
        return s1Var;
    }

    @Override // vz1.h3
    public List A1(long j16) {
        try {
            return q0(this.f224791e.getAllObjects(da5.b.f209582d.eq(j16)));
        } catch (Exception e16) {
            m2.e("MicroMsg.FavCdnNewStorage", "Operation failed: " + e16.getMessage(), null);
            return Collections.emptyList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vz1.h3
    public s1 B8(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.FavCdnNewStorage", "md5 null", null);
            return null;
        }
        try {
            return s0((m) this.f224791e.getFirstObject(da5.b.f209581c.eq(str)));
        } catch (Exception e16) {
            m2.e("MicroMsg.FavCdnNewStorage", "Operation failed: " + e16.getMessage(), null);
            return null;
        }
    }

    @Override // vz1.h3
    public void C1(g3 g3Var) {
        if (g3Var != null) {
            List list = this.f224792f;
            if (((CopyOnWriteArrayList) list).contains(g3Var)) {
                return;
            }
            ((CopyOnWriteArrayList) list).add(g3Var);
        }
    }

    @Override // vz1.h3
    public boolean H8(long j16) {
        try {
            this.f224791e.deleteObjects(da5.b.f209582d.eq(j16));
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.FavCdnNewStorage", "Operation failed: " + e16.getMessage(), null);
            return false;
        }
    }

    @Override // vz1.h3
    /* renamed from: I0 */
    public boolean insert(s1 s1Var) {
        if (s1Var == null) {
            return false;
        }
        try {
            this.f224791e.insertObject(e0(s1Var));
            doNotify(s1Var.field_dataId, 2, s1Var);
            Iterator it = ((CopyOnWriteArrayList) this.f224792f).iterator();
            while (it.hasNext()) {
                g3 g3Var = (g3) it.next();
                if (g3Var != null) {
                    g3Var.r5(s1Var);
                }
            }
            Iterator it5 = ((zq.c) zq.g.f(h4.class)).all().iterator();
            while (it5.hasNext()) {
                ((n0) ((h4) ((q) it5.next()).get())).f(s1Var);
            }
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.FavCdnNewStorage", "Operation failed: " + e16.getMessage(), null);
            return false;
        }
    }

    @Override // vz1.h3
    public List P8(long j16) {
        try {
            return q0(this.f224791e.getAllObjects(da5.b.f209582d.eq(j16).and(da5.b.f209583e.eq(0)).and(da5.b.f209588j.eq(3))));
        } catch (Exception e16) {
            m2.e("MicroMsg.FavCdnNewStorage", "Operation failed: " + e16.getMessage(), null);
            return Collections.emptyList();
        }
    }

    @Override // vz1.h3
    /* renamed from: U1 */
    public boolean update(s1 s1Var, String... strArr) {
        try {
            ca5.a.g(e0(s1Var), this.f224791e, strArr);
            doNotify(s1Var.field_dataId, 3, s1Var);
            Iterator it = ((CopyOnWriteArrayList) this.f224792f).iterator();
            while (it.hasNext()) {
                g3 g3Var = (g3) it.next();
                if (g3Var != null) {
                    g3Var.r5(s1Var);
                }
            }
            Iterator it5 = ((zq.c) zq.g.f(h4.class)).all().iterator();
            while (it5.hasNext()) {
                ((n0) ((h4) ((q) it5.next()).get())).f(s1Var);
            }
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.FavCdnNewStorage", "Operation failed: " + e16.getMessage(), null);
            return false;
        }
    }

    @Override // vz1.h3
    public void U5(long j16) {
        try {
            this.f224791e.deleteObjects(da5.b.f209582d.eq(j16).and(da5.b.f209583e.eq(0)));
        } catch (Exception e16) {
            m2.e("MicroMsg.FavCdnNewStorage", "Operation failed: " + e16.getMessage(), null);
        }
    }

    @Override // vz1.h3
    public int h7(long j16, int i16) {
        try {
            List<Integer> oneColumnInt = this.f224791e.getOneColumnInt(da5.b.f209588j, da5.b.f209582d.eq(j16).and(da5.b.f209583e.eq(i16)));
            if (oneColumnInt.isEmpty()) {
                return 3;
            }
            Iterator<Integer> it = oneColumnInt.iterator();
            boolean z16 = true;
            boolean z17 = true;
            boolean z18 = true;
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (iIntValue == 1) {
                    return 1;
                }
                if (iIntValue != 4) {
                    z17 = false;
                }
                if (iIntValue != 2) {
                    z16 = false;
                }
                if (iIntValue != 3) {
                    z18 = false;
                }
            }
            if (z16) {
                return 2;
            }
            if (z17) {
                return 4;
            }
            return z18 ? 3 : 0;
        } catch (Exception e16) {
            m2.e("MicroMsg.FavCdnNewStorage", "Operation failed: " + e16.getMessage(), null);
            return 3;
        }
    }

    @Override // vz1.h3
    /* renamed from: q2 */
    public boolean delete(s1 s1Var, String... strArr) {
        try {
            ca5.a.b(e0(s1Var), this.f224791e, strArr);
            doNotify(s1Var.field_dataId, 5, s1Var);
            Iterator it = ((CopyOnWriteArrayList) this.f224792f).iterator();
            while (it.hasNext()) {
                g3 g3Var = (g3) it.next();
                if (g3Var != null) {
                    g3Var.r5(s1Var);
                }
            }
            Iterator it5 = ((zq.c) zq.g.f(h4.class)).all().iterator();
            while (it5.hasNext()) {
                ((n0) ((h4) ((q) it5.next()).get())).f(s1Var);
            }
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.FavCdnNewStorage", "Operation failed: " + e16.getMessage(), null);
            return false;
        }
    }

    @Override // vz1.h3
    public void y0(g3 g3Var) {
        if (g3Var != null) {
            ((CopyOnWriteArrayList) this.f224792f).remove(g3Var);
        }
    }

    @Override // vz1.h3
    public void y8(d2 d2Var) {
        m mVar = new m();
        mVar.f209683h = 1;
        boolean z16 = x8.f182599a;
        mVar.f209686k = System.currentTimeMillis();
        try {
            Table table = this.f224791e;
            Field field = da5.b.f209588j;
            table.updateObject((Table) mVar, (Field<Table>[]) new Field[]{field, da5.b.f209591m}, da5.b.f209582d.eq(d2Var.field_localId).and(da5.b.f209583e.eq(0)).and(field.notEq(3)));
        } catch (Exception e16) {
            m2.e("MicroMsg.FavCdnNewStorage", "Operation failed: " + e16.getMessage(), null);
        }
    }
}
