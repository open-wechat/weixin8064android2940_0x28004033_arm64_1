package we3;

import android.content.Context;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.wcdb.database.SQLiteDatabase;
import d30.c0;
import ht4.x0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import r53.i3;
import rg0.j1;
import s53.d0;

@cv4.b
/* loaded from: classes7.dex */
public class n extends ug0.o implements xe3.e {
    public jf3.b A;
    public gf3.j B;
    public final s53.z C = new j(this);
    public final x0 D = new k(this);
    public final x0 E = new l(this);

    /* renamed from: m */
    public long f391476m;

    /* renamed from: n */
    public bf3.h f391477n;

    /* renamed from: o */
    public com.tencent.mm.plugin.priority.model.c2c.img.e f391478o;

    /* renamed from: p */
    public ef3.f f391479p;

    /* renamed from: q */
    public com.tencent.mm.plugin.priority.model.c2c.img.f f391480q;

    /* renamed from: r */
    public ef3.g f391481r;

    /* renamed from: s */
    public df3.d f391482s;

    /* renamed from: t */
    public df3.c f391483t;

    /* renamed from: u */
    public bf3.l f391484u;

    /* renamed from: v */
    public com.tencent.mm.plugin.priority.model.c2c.img.d f391485v;

    /* renamed from: w */
    public ef3.e f391486w;

    /* renamed from: x */
    public df3.b f391487x;

    /* renamed from: y */
    public com.tencent.mm.plugin.priority.model.c2c.img.c f391488y;

    /* renamed from: z */
    public ef3.d f391489z;

    public static void Ca(n nVar, d0 d0Var) {
        nVar.getClass();
        boolean zEquals = d0Var.f351945b.equals("insert");
        ArrayList arrayList = d0Var.f351946c;
        int i16 = 0;
        if (!zEquals) {
            String str = d0Var.f351945b;
            if (!str.equals("update")) {
                if (str.equals("delete")) {
                    while (i16 < arrayList.size()) {
                        i8 i8Var = (i8) arrayList.get(i16);
                        if (i8Var.J0() == 0) {
                            nVar.Fa().K3(i8Var);
                        }
                        i16++;
                    }
                    return;
                }
                return;
            }
            while (i16 < arrayList.size()) {
                i8 i8Var2 = (i8) arrayList.get(i16);
                if (i8Var2.J0() == 0) {
                    if (i8Var2.n2()) {
                        nVar.Fa().J3(i8Var2);
                    }
                    if (i8Var2.getType() == 268445456) {
                        nVar.Fa().K3(i8Var2);
                    }
                }
                i16++;
            }
            return;
        }
        while (i16 < arrayList.size()) {
            i8 i8Var3 = (i8) arrayList.get(i16);
            if (i8Var3.J0() == 0) {
                nVar.Fa().J3(i8Var3);
            }
            int iJ0 = i8Var3.J0();
            ff3.i iVar = ff3.k.f228714a;
            if (iJ0 == 0 && i8Var3.L2()) {
                if (iVar.c(1, i8Var3.V0()) == 0) {
                    ((x) ((jp1.t) n0.c(jp1.t.class))).getClass();
                    if (j1.a()) {
                        n nVar2 = (n) n0.c(n.class);
                        nVar2.requireAccountInitialized();
                        if (nVar2.f391484u != null) {
                            n nVar3 = (n) n0.c(n.class);
                            nVar3.requireAccountInitialized();
                            nVar3.f391484u.a(new kf3.b(i8Var3));
                        }
                    }
                }
            } else if (i8Var3.J0() == 0 && i8Var3.n2() && iVar.c(4, i8Var3.V0()) == 0) {
                x xVar = (x) ((jp1.t) n0.c(jp1.t.class));
                xVar.getClass();
                if (j1.a()) {
                    n nVar4 = (n) n0.c(n.class);
                    nVar4.requireAccountInitialized();
                    if (nVar4.f391484u != null) {
                        n nVar5 = (n) n0.c(n.class);
                        nVar5.requireAccountInitialized();
                        nVar5.f391484u.a(new s(xVar, i8Var3));
                    }
                }
            }
            nVar.requireAccountInitialized();
            if (nVar.f391487x != null) {
                if (i8Var3.J0() == 1) {
                    nVar.requireAccountInitialized();
                    df3.b bVar = nVar.f391487x;
                    String strV0 = i8Var3.V0();
                    bVar.getClass();
                    n nVar6 = (n) n0.c(n.class);
                    nVar6.requireAccountInitialized();
                    nVar6.f391484u.a(new df3.a(bVar, strV0, 1));
                } else {
                    nVar.requireAccountInitialized();
                    df3.b bVar2 = nVar.f391487x;
                    String strV02 = i8Var3.V0();
                    bVar2.getClass();
                    n nVar7 = (n) n0.c(n.class);
                    nVar7.requireAccountInitialized();
                    nVar7.f391484u.a(new df3.a(bVar2, strV02, 3));
                }
            }
            i16++;
        }
    }

    @Override // ug0.o
    public void Ba() {
        ((u1) ((i3) j1.s(i3.class))).ga().e(this.D);
        ((u1) ((i3) j1.s(i3.class))).fa().e(this.E);
        ((u1) ((i3) j1.s(i3.class))).Ka().cb(this.C);
        gf3.j jVar = this.B;
        if (jVar != null) {
            jVar.f238021i.dead();
        }
        com.tencent.mm.plugin.priority.model.c2c.img.c cVar = this.f391488y;
        if (cVar != null) {
            cVar.f144370d = 0L;
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            c2.ga().d(cVar);
            cVar.f144378o.dead();
            this.f391488y = null;
        }
        com.tencent.mm.plugin.priority.model.c2c.img.d dVar = this.f391485v;
        if (dVar != null) {
            dVar.getClass();
            this.f391485v = null;
        }
        bf3.l lVar = this.f391484u;
        if (lVar != null) {
            ((LinkedList) lVar.f15069a).clear();
            lVar.f15070b.removeCallbacksAndMessages(null);
            lVar.f15070b.quit();
            lVar.f15070b = null;
            this.f391484u = null;
        }
        com.tencent.mm.plugin.priority.model.c2c.img.e eVar = this.f391478o;
        if (eVar != null) {
            eVar.f144380b.close();
            eVar.f144381c.close();
            eVar.f144383e.close();
            eVar.f144384f.close();
            eVar.f144385g.close();
            eVar.f144386h.close();
            eVar.f144382d.close();
            this.f391478o = null;
        }
        com.tencent.mm.plugin.priority.model.c2c.img.f fVar = this.f391480q;
        if (fVar != null) {
            fVar.f23403b.close();
            fVar.f23404c.close();
            fVar.f23405d.close();
        }
        bf3.h hVar = this.f391477n;
        if (hVar != null) {
            Object[] objArr = new Object[2];
            SQLiteDatabase sQLiteDatabase = hVar.f15064a;
            objArr[0] = sQLiteDatabase;
            objArr[1] = Boolean.valueOf(sQLiteDatabase != null ? sQLiteDatabase.isOpen() : false);
            m2.s("MicroMsg.Priority.PriorityDB", "close db:%s isOpen:%b ", objArr);
            SQLiteDatabase sQLiteDatabase2 = hVar.f15064a;
            if (sQLiteDatabase2 != null && sQLiteDatabase2.isOpen()) {
                m2.s("MicroMsg.Priority.PriorityDB", "close in trans :%b ", Boolean.valueOf(hVar.f15064a.inTransaction()));
                while (hVar.f15064a.inTransaction()) {
                    hVar.f15064a.endTransaction();
                }
                hVar.f15065b.close();
                hVar.f15066c.close();
                hVar.f15067d.close();
                hVar.f15064a.close();
                hVar.f15064a = null;
            }
            this.f391477n = null;
        }
    }

    public ff3.c Fa() {
        if (!ug0.g.class.isAssignableFrom(ff3.c.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new androidx.lifecycle.j1(getViewModel(), new ug0.e(this)).a(ff3.c.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (ff3.c) ((ug0.g) c1VarA);
    }

    public ff3.g Ia() {
        if (!ug0.g.class.isAssignableFrom(ff3.g.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new androidx.lifecycle.j1(getViewModel(), new ug0.e(this)).a(ff3.g.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (ff3.g) ((ug0.g) c1VarA);
    }

    public jf3.f Ka() {
        if (!ug0.g.class.isAssignableFrom(jf3.f.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new androidx.lifecycle.j1(getViewModel(), new ug0.e(this)).a(jf3.f.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (jf3.f) ((ug0.g) c1VarA);
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(ff3.g.class);
        set.add(jf3.f.class);
        set.add(ff3.c.class);
    }

    @Override // ug0.o
    public void sa(Context context) {
        new m(this, null).run();
        so4.b.b(new bf3.g(), "//priority");
        ((u1) ((i3) j1.s(i3.class))).ga().a(this.D);
        ((u1) ((i3) j1.s(i3.class))).fa().a(this.E);
    }
}
