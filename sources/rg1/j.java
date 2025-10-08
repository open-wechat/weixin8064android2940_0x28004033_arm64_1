package rg1;

import ag1.n;
import android.content.SharedPreferences;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.k8;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import s53.e0;
import wk5.n0;

/* loaded from: classes14.dex */
public final class j extends e implements ag1.m {

    /* renamed from: i */
    public e4 f345622i;

    /* renamed from: n */
    public boolean f345624n;

    /* renamed from: o */
    public LinkedList f345625o;

    /* renamed from: q */
    public long f345627q;

    /* renamed from: s */
    public int f345629s;

    /* renamed from: u */
    public LinkedList f345631u;

    /* renamed from: h */
    public ag1.h f345621h = new ag1.h();

    /* renamed from: m */
    public a f345623m = a.f345609d;

    /* renamed from: p */
    public final Object f345626p = new Object();

    /* renamed from: r */
    public long f345628r = Database.DictDefaultMatchValue;

    /* renamed from: t */
    public LinkedList f345630t = new LinkedList();

    @Override // rg1.e
    public void a(int i16, int i17, long j16, long j17) {
        long j18;
        long j19;
        LinkedList allConvName = this.f345630t;
        o.g(allConvName, "allConvName");
        if (i17 == 0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : allConvName) {
                if (i((zf1.i) obj)) {
                    arrayList.add(obj);
                }
            }
            this.f345625o = new LinkedList(arrayList);
            n nVar = this.f345614e;
            if (nVar != null) {
                cg1.m mVar = (cg1.m) nVar;
                mVar.f23617a.runOnUiThread(new cg1.l(mVar));
                return;
            }
            return;
        }
        this.f345627q = j16;
        this.f345628r = j17;
        this.f345629s = i16;
        this.f345625o = new LinkedList();
        Iterator it = allConvName.iterator();
        while (it.hasNext()) {
            zf1.i iVar = (zf1.i) it.next();
            e0 e0VarG = ig1.f.f().e().g();
            String str = iVar.f444555d;
            k8 k8Var = (k8) e0VarG;
            k8Var.getClass();
            if (j17 < j16) {
                j19 = j16;
                j18 = j17;
            } else {
                j18 = j16;
                j19 = j17;
            }
            Cursor cursorA = k8Var.f183579r.a("SELECT COUNT(*) FROM " + k8Var.ya(str) + " WHERE" + k8Var.Ba(str) + "AND createTime > " + j18 + " AND createTime < " + j19, null, 2);
            int i18 = 0;
            try {
                try {
                    if (cursorA.moveToFirst()) {
                        i18 = cursorA.getInt(0);
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.MsgInfoStorage", e16, "", new Object[0]);
                }
                if (i18 > 0) {
                    iVar.f444559h = i18;
                    if (i(iVar)) {
                        LinkedList linkedList = this.f345625o;
                        o.d(linkedList);
                        linkedList.add(iVar);
                    }
                }
            } finally {
                cursorA.close();
            }
        }
        n nVar2 = this.f345614e;
        if (nVar2 != null) {
            cg1.m mVar2 = (cg1.m) nVar2;
            mVar2.f23617a.runOnUiThread(new cg1.l(mVar2));
        }
    }

    @Override // rg1.e
    public LinkedList b() {
        LinkedList linkedList = this.f345625o;
        return linkedList == null ? new LinkedList() : linkedList;
    }

    @Override // rg1.e
    public void c(LinkedList linkedList) {
        if (linkedList == null || linkedList.size() == 0) {
            this.f345631u = new LinkedList();
            return;
        }
        LinkedList linkedList2 = new LinkedList(linkedList.subList((linkedList.size() * 3) / 4, linkedList.size()));
        this.f345631u = linkedList2;
        linkedList2.addAll(linkedList.subList(0, (linkedList.size() * 3) / 4));
    }

    public void d(boolean z16) {
        this.f345624n = z16;
        ig1.f.f().c();
        ot4.d.b(new g(this), "BakMoveChooseServer.calculateToChoose");
    }

    @Override // ag1.m
    public void d6(LinkedList convInfo, zf1.i updateInfo, int i16) {
        o.g(convInfo, "convInfo");
        o.g(updateInfo, "updateInfo");
        m2.j("MicroMsg.ConvChooseHelper", "onCalcuSizeProgress.", null);
        j(convInfo);
        LinkedList linkedList = this.f345625o;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                zf1.i iVar = (zf1.i) it.next();
                if (o.b(iVar.f444555d, updateInfo.f444555d)) {
                    iVar.f444558g = updateInfo.f444558g;
                    iVar.f444559h = updateInfo.f444559h;
                    break;
                }
            }
        }
        if (bg1.d.i().k().f15403e) {
            m2.j("MicroMsg.ConvChooseHelper", "onCalcuChooseSizeFinish startRequestNotify", null);
            bg1.d.i().e().b(13, i16, convInfo.size());
            bg1.d.i().k().h(13);
        }
        ag1.m mVar = this.f345613d;
        if (mVar != null) {
            o.d(mVar);
            mVar.d6(b(), updateInfo, i16);
        }
    }

    public final void e() {
        synchronized (this.f345626p) {
            this.f345621h.b();
            this.f345621h = new ag1.h();
        }
    }

    public final void f() {
        if (this.f345622i == null) {
            this.f345622i = new e4(new h(this), false);
        }
        e4 e4Var = this.f345622i;
        o.d(e4Var);
        long j16 = 300000;
        e4Var.c(j16, j16);
    }

    public final long g() {
        long j16 = 0;
        if (h() == null) {
            m2.s("MicroMsg.ConvChooseHelper", "getChooseSize conv 0", null);
            return 0L;
        }
        LinkedList linkedListH = h();
        o.d(linkedListH);
        Iterator it = linkedListH.iterator();
        while (it.hasNext()) {
            j16 += ((zf1.i) it.next()).f444558g;
        }
        return j16;
    }

    public final LinkedList h() {
        if (this.f345631u == null) {
            this.f345631u = new LinkedList();
        }
        return this.f345631u;
    }

    public final boolean i(zf1.i conv) {
        o.g(conv, "conv");
        String str = conv.f444555d;
        if (!(str == null || n0.K(str))) {
            String convName = conv.f444555d;
            o.f(convName, "convName");
            if (!n0.y(convName, ",", false)) {
                return true;
            }
        }
        return false;
    }

    public final void j(LinkedList value) {
        o.g(value, "value");
        LinkedList linkedList = new LinkedList(value);
        this.f345630t = linkedList;
        if (linkedList.size() > 0) {
            long j16 = ((zf1.i) linkedList.get(0)).f444556e;
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                long j17 = ((zf1.i) it.next()).f444556e;
                if (j16 > j17) {
                    j16 = j17;
                }
            }
        }
    }

    public final void k() {
        SharedPreferences sharedPreferencesD = zf1.f.d();
        if (this.f345623m == a.f345609d) {
            a(this.f345629s, sharedPreferencesD.getInt("BACKUP_MOVE_CHOOSE_SELECT_TIME_MODE", 0), sharedPreferencesD.getLong("BACKUP_MOVE_CHOOSE_SELECT_START_TIME", 0L), sharedPreferencesD.getLong("BACKUP_MOVE_CHOOSE_SELECT_END_TIME", 0L));
            return;
        }
        a(this.f345629s, sharedPreferencesD.getInt("BACKUP_PC_CHOOSE_SELECT_TIME_MODE", 0), sharedPreferencesD.getLong("BACKUP_PC_CHOOSE_SELECT_START_TIME", 0L), sharedPreferencesD.getLong("BACKUP_PC_CHOOSE_SELECT_END_TIME", 0L));
    }

    @Override // ag1.m
    public void k1(LinkedList backupSessionInfo) {
        o.g(backupSessionInfo, "backupSessionInfo");
        m2.j("MicroMsg.ConvChooseHelper", "onCalcuSizeFinish size:%d", Integer.valueOf(backupSessionInfo.size()));
        e4 e4Var = this.f345622i;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f345616g = true;
        k();
        if (this.f345624n) {
            LinkedList linkedListH = h();
            o.d(linkedListH);
            linkedListH.clear();
            LinkedList linkedList = this.f345625o;
            o.d(linkedList);
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                zf1.i iVar = (zf1.i) it.next();
                LinkedList linkedListH2 = h();
                o.d(linkedListH2);
                linkedListH2.add(iVar);
            }
        }
        if (bg1.d.i().k().f15403e) {
            bg1.d.i().k().g();
            return;
        }
        ag1.m mVar = this.f345613d;
        if (mVar != null) {
            o.d(mVar);
            mVar.k1(backupSessionInfo);
        }
    }

    @Override // ag1.l
    public void l2(LinkedList calAllConvNames) {
        o.g(calAllConvNames, "calAllConvNames");
        this.f345615f = true;
        j(calAllConvNames);
        k();
        m2.j("MicroMsg.ConvChooseHelper", "onCalcuConvFinish, calAllConvNames size[%d], showConvNames size[%d]", Integer.valueOf(this.f345630t.size()), Integer.valueOf(b().size()));
        ag1.m mVar = this.f345613d;
        if (mVar != null) {
            o.d(mVar);
            mVar.l2(b());
        }
        ot4.d.b(new i(this), "BackupMoveChooseServer.calculate");
    }
}
