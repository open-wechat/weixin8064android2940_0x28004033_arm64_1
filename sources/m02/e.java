package m02;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.FavCacheStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import rg0.j1;

/* loaded from: classes9.dex */
public abstract class e {
    public static void a(long j16, long j17) {
        j1.u().d().x(y2.USERINFO_FAV_OFFLINE_ALL_SIZE_LONG_SYNC, Long.valueOf(f() + (j17 - j16)));
    }

    public static void b() {
        ArrayList arrayList = (ArrayList) ((j02.e) n0.c(j02.e.class)).da().x0();
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (((j02.e) n0.c(j02.e.class)).da().delete(((n02.a) it.next()).systemRowid)) {
                i16++;
            }
        }
        w6.f("wcf://favoffline");
        m2.j("MicroMsg.offline.FavOfflineHelp", "cleanAllCache maxSize:%s allSize:%s allNum:%s deleteResult:%s", Long.valueOf(d()), Long.valueOf(f()), Integer.valueOf(arrayList.size()), Integer.valueOf(i16));
        j1.u().d().x(y2.USERINFO_FAV_OFFLINE_ALL_SIZE_LONG_SYNC, 0L);
    }

    public static boolean c(String str, String str2, String str3) {
        boolean zG;
        int iDelete;
        long jE = e(str2);
        boolean zH = w6.h(str2);
        if (zH) {
            a(jE, 0L);
        }
        if (x8.K0(str3)) {
            zG = true;
        } else {
            long jE2 = e(str3);
            zG = w6.g(str3, true);
            if (zG) {
                a(jE2, 0L);
            }
        }
        if (!zH || !zG) {
            m2.j("MicroMsg.offline.FavOfflineHelp", "deleteFavOffline deleteHtml:%s deleteImg:%s", Boolean.valueOf(zH), Boolean.valueOf(zG));
            return false;
        }
        n02.b bVarDa = ((j02.e) n0.c(j02.e.class)).da();
        bVarDa.getClass();
        if (x8.K0(str)) {
            m2.j("MicroMsg.offline.FavOfflineStorage", "url is null!", null);
            return true;
        }
        try {
            iDelete = bVarDa.f307913d.delete("FavOffline", "url=?", new String[]{str});
        } catch (Exception e16) {
            m2.e("MicroMsg.offline.FavOfflineStorage", "deleteByUrl url:%s Exception:%s %s", str, e16.getClass().getSimpleName(), e16.getMessage());
            iDelete = 0;
        }
        return iDelete > 0;
    }

    public static long d() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_fav_web_cache_max_total_size, 1073741824);
    }

    public static long e(String str) {
        long j16 = 0;
        if (x8.K0(str)) {
            return 0L;
        }
        r6 r6Var = new r6(z7.a(str));
        if (r6Var.x()) {
            return r6Var.z();
        }
        Iterable<x1> iterableT = w6.t(str, true);
        if (iterableT == null) {
            return 0L;
        }
        for (x1 x1Var : iterableT) {
            if (x1Var != null) {
                j16 += x1Var.f199919c;
            }
        }
        return j16;
    }

    public static long f() {
        return j1.u().d().t(y2.USERINFO_FAV_OFFLINE_ALL_SIZE_LONG_SYNC, 0L);
    }

    public static boolean g(n02.a aVar, int i16, int i17) {
        x1 x1VarM;
        if (aVar == null) {
            m2.j("MicroMsg.offline.FavOfflineHelp", "report: favOffline is null!", null);
            return false;
        }
        if (aVar.field_isReport == 1) {
            return false;
        }
        FavCacheStruct favCacheStruct = new FavCacheStruct();
        favCacheStruct.f53450d = aVar.systemRowid;
        if (i16 == 0) {
            z7 z7VarA = z7.a(aVar.field_path);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            long jE = 0;
            if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                jE = x1VarM.f199919c;
            }
            if (!x8.K0(aVar.field_imgDirPath)) {
                jE += e(aVar.field_imgDirPath);
            }
            favCacheStruct.f53451e = jE;
        } else {
            favCacheStruct.f53451e = i16;
        }
        favCacheStruct.f53452f = ((ArrayList) ((j02.e) n0.c(j02.e.class)).da().x0()).size();
        favCacheStruct.f53453g = f();
        favCacheStruct.f53454h = i17;
        favCacheStruct.k();
        return true;
    }

    public static boolean h(String str, String str2, String str3, int i16) {
        long j16;
        long j17;
        x1 x1VarM;
        if (x8.K0(str)) {
            m2.j("MicroMsg.offline.FavOfflineHelp", "updateFavOffline: url is null!", null);
            return false;
        }
        n02.a aVarG0 = ((j02.e) n0.c(j02.e.class)).da().G0(str);
        if (aVarG0 == null) {
            m2.j("MicroMsg.offline.FavOfflineHelp", "updateFavOffline: favOffline(%s) is null!", str);
            return false;
        }
        z7 z7VarA = z7.a(str2);
        String str4 = z7VarA.f199965f;
        if (str4 != null) {
            String strK = e8.k(str4, false, false);
            if (!str4.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        long jE = (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L;
        if (!x8.K0(str3)) {
            jE += e(str3);
        }
        e0 e0Var = (e0) n0.c(e0.class);
        d0 d0Var = d0.clicfg_fav_web_cache_max_size;
        if (jE > ((oy1.e) e0Var).Ba(d0Var, 20971520L)) {
            m2.j("MicroMsg.offline.FavOfflineHelp", "url(%s) bytelength(%s) exceed %s", str, Long.valueOf(jE), Long.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Ba(d0Var, 20971520L)));
            if (i16 == 0) {
                g(aVarG0, (int) jE, 0);
            }
            return c(str, str2, str3);
        }
        int i17 = aVarG0.field_status;
        a(aVarG0.field_size, jE);
        aVarG0.field_path = str2;
        aVarG0.field_size = jE;
        aVarG0.field_updateTime = kc.a();
        if (!x8.K0(str3) && x8.K0(aVarG0.field_imgDirPath)) {
            aVarG0.field_imgDirPath = str3;
        }
        aVarG0.field_status = i16;
        boolean zR0 = ((j02.e) n0.c(j02.e.class)).da().R0(aVarG0);
        boolean z16 = true;
        if (i17 != 1 && i16 == 2 && g(aVarG0, 0, 1)) {
            aVarG0.field_isReport = 1;
            ((j02.e) n0.c(j02.e.class)).da().R0(aVarG0);
        }
        long jF = f();
        if (jF > d()) {
            List listX0 = ((j02.e) n0.c(j02.e.class)).da().x0();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) listX0;
            Iterator it = arrayList2.iterator();
            long j18 = 0;
            while (it.hasNext()) {
                n02.a aVar = (n02.a) it.next();
                if (j18 >= d() / 2) {
                    break;
                }
                j18 += aVar.field_size;
                arrayList.add(aVar);
            }
            Iterator it5 = arrayList.iterator();
            int i18 = 0;
            while (it5.hasNext()) {
                n02.a aVar2 = (n02.a) it5.next();
                boolean zH = w6.h(aVar2.field_path);
                long jE2 = e(aVar2.field_path);
                boolean zG = w6.g(aVar2.field_imgDirPath, z16);
                long j19 = jE;
                long jE3 = e(aVar2.field_imgDirPath);
                if (zH && zG) {
                    a(jE2 + jE3, 0L);
                    if (((j02.e) n0.c(j02.e.class)).da().delete(aVar2.systemRowid)) {
                        i18++;
                    }
                } else {
                    if (zH) {
                        j17 = 0;
                        a(jE2, 0L);
                    } else {
                        j17 = 0;
                    }
                    if (zG) {
                        a(jE3, j17);
                    }
                }
                jE = j19;
                z16 = true;
            }
            j16 = jE;
            m2.j("MicroMsg.offline.FavOfflineHelp", "cleanHalfCache maxSize:%s allSize:%s allNum:%s deleteSize:%s deleteNum:%s deleteResult:%s", Long.valueOf(d()), Long.valueOf(jF), Integer.valueOf(arrayList2.size()), Long.valueOf(j18), Integer.valueOf(arrayList.size()), Integer.valueOf(i18));
        } else {
            j16 = jE;
        }
        m2.j("MicroMsg.offline.FavOfflineHelp", "allFavOffline size:%s, url(%s) status(%s) size:%s", Long.valueOf(f()), str, Integer.valueOf(i16), Long.valueOf(j16));
        return zR0;
    }

    public static int i(String str) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.offline.FavOfflineHelp", "updateOfflineTaskFailNum: url is null!", null);
            return -1;
        }
        n02.a aVarG0 = ((j02.e) n0.c(j02.e.class)).da().G0(str);
        if (aVarG0 == null) {
            m2.j("MicroMsg.offline.FavOfflineHelp", "updateOfflineTaskFailNum: favOffline(%s) is null!", str);
            return -1;
        }
        aVarG0.field_failNum++;
        m2.j("MicroMsg.offline.FavOfflineHelp", "updateOfflineTaskFailNum result:%s", Boolean.valueOf(((j02.e) n0.c(j02.e.class)).da().R0(aVarG0)));
        if (aVarG0.field_failNum >= 5 && g(aVarG0, 0, 0)) {
            aVarG0.field_isReport = 1;
            ((j02.e) n0.c(j02.e.class)).da().R0(aVarG0);
        }
        return aVarG0.field_failNum;
    }
}
