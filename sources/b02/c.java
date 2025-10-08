package b02;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class c extends fs2.c {

    /* renamed from: n */
    public HashSet f10538n = null;

    /* renamed from: o */
    public int f10539o = 0;

    /* renamed from: p */
    public int f10540p = 0;

    /* renamed from: q */
    public int f10541q = 0;

    /* renamed from: r */
    public int f10542r = 0;

    /* renamed from: s */
    public final /* synthetic */ i f10543s;

    public c(i iVar, b bVar) {
        this.f10543s = iVar;
    }

    @Override // fs2.c
    public String getName() {
        return "BuildFavoriteIndexTask";
    }

    @Override // fs2.c
    public boolean i() throws Exception {
        i iVar = this.f10543s;
        Cursor cursor = null;
        if (iVar.f10561i == null) {
            m2.s("MicroMsg.FTS.FTS5SearchFavoriteLogic", "favorite db is null, you need to wait the favorite db event!", null);
            return true;
        }
        m2.j("MicroMsg.FTS.FTS5SearchFavoriteLogic", "start to build favorite index!", null);
        if (this.f10538n == null) {
            this.f10538n = new HashSet();
            try {
                try {
                    Cursor cursorF = iVar.f10560h.F(es2.d.f223655b, false, true, false, false, false);
                    while (cursorF.moveToNext()) {
                        try {
                            this.f10538n.add(Long.valueOf(cursorF.getLong(0)));
                        } catch (Exception e16) {
                            cursor = cursorF;
                            throw e16;
                        } catch (Throwable th6) {
                            th = th6;
                            cursor = cursorF;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    cursorF.close();
                    this.f10539o = this.f10538n.size();
                } catch (Exception e17) {
                    throw e17;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }
        if (Thread.interrupted() || this.f233039f) {
            throw new InterruptedException();
        }
        Cursor cursorC = xu4.b.c(iVar.f10561i, "SELECT localId, type, updateTime, fromUser, favProto, tagProto FROM FavItemInfo WHERE flag <> -1;", null);
        int iK = 50;
        while (cursorC.moveToNext()) {
            try {
                if (Thread.interrupted() || this.f233039f) {
                    iVar.f10560h.j();
                    throw new InterruptedException();
                }
                e eVar = new e(iVar, null);
                eVar.a(cursorC);
                if (!i.j(eVar) && !this.f10538n.remove(Long.valueOf(eVar.f10546a))) {
                    if (iK >= 50) {
                        iVar.f10560h.j();
                        iVar.f10560h.h();
                        iK = 0;
                    }
                    try {
                        iK += i.k(iVar, eVar);
                        this.f10540p++;
                    } catch (Exception e18) {
                        m2.n("MicroMsg.FTS.FTS5SearchFavoriteLogic", e18, "Build favorite index failed with exception.\n", new Object[0]);
                        this.f10542r++;
                    }
                }
            } catch (Throwable th8) {
                if (cursorC != null) {
                    cursorC.close();
                }
                throw th8;
            }
        }
        cursorC.close();
        iVar.f10560h.j();
        Iterator it = this.f10538n.iterator();
        while (it.hasNext()) {
            if (Thread.interrupted() || this.f233039f) {
                iVar.f10560h.j();
                throw new InterruptedException();
            }
            if (iK >= 50) {
                iVar.f10560h.j();
                iVar.f10560h.h();
                iK = 0;
            }
            iVar.f10560h.A(es2.d.f223655b, ((Long) it.next()).longValue());
            iK++;
            this.f10541q++;
            it.remove();
        }
        iVar.f10560h.j();
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{new: %d exist: %d removed: %d failed: %d}", Integer.valueOf(this.f10540p), Integer.valueOf(this.f10539o), Integer.valueOf(this.f10541q), Integer.valueOf(this.f10542r));
    }

    @Override // fs2.c
    public int k() {
        return 6;
    }
}
