package ef3;

import android.database.Cursor;
import bf3.i;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.database.SQLiteStatement;
import cs.q0;
import ff3.h;
import ff3.k;
import iw1.d0;
import iw1.e0;
import java.util.Iterator;
import jp1.s;
import nt0.g9;
import nt0.kc;
import oh3.g2;
import oh3.t1;
import r53.i3;
import rd5.t0;
import rg0.j1;
import rn0.q;
import vr.x1;
import we3.n;
import wq4.tb;
import wq4.zk0;

/* loaded from: classes7.dex */
public class c extends kf3.a {

    /* renamed from: d */
    public final /* synthetic */ d f220875d;

    public c(d dVar, a aVar) {
        this.f220875d = dVar;
    }

    @Override // kf3.a
    public String a() {
        return "Priority.C2CFileAutoDownloadTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        long jSa;
        float fSa;
        tb tbVarA;
        int i16;
        int i17;
        Class cls;
        String str;
        int i18;
        tb tbVarA2;
        tb tbVarA3;
        c cVar = this;
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_mmc2c_file_auto_download_flag, 0) == 0) {
            m2.j("MicroMsg.Priority.C2CFileAutoDownloader", "not auto download expt flag", null);
            return;
        }
        if (!cVar.f220875d.a()) {
            m2.j("MicroMsg.Priority.C2CFileAutoDownloader", "not auto download condition", null);
            return;
        }
        if (!x8.K0(cVar.f220875d.f220876d)) {
            m2.j("MicroMsg.Priority.C2CFileAutoDownloader", "Downloading %s", cVar.f220875d.f220876d);
            return;
        }
        ((n) n0.c(n.class)).getClass();
        try {
            jSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_mmc2c_file_auto_download_bg_border_size, 10) * 1024 * 1024;
        } catch (Exception unused) {
            jSa = 10485760;
        }
        ((n) n0.c(n.class)).getClass();
        try {
            fSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_mmc2c_file_auto_download_bg_border_priority, 5) / 100.0f;
        } catch (Exception unused2) {
            fSa = 0.05f;
        }
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_mmc2c_chat_file_auto_download_flag, false);
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        f fVar = nVar.f391479p;
        fVar.getClass();
        Cursor cursorH = fVar.f220878a.h(String.format("SELECT * FROM %s WHERE status = %s AND (reason & %s) > 0 AND createtime > ? ORDER BY createtime DESC LIMIT 1;", "C2CMsgAutoDownloadFile", 1, 1), new String[]{String.valueOf(System.currentTimeMillis() - 432000000)});
        try {
            if (cursorH.moveToNext()) {
                tbVarA = fVar.a(cursorH);
            } else {
                cursorH.close();
                tbVarA = null;
            }
            if (tbVarA != null) {
                i16 = 1;
            } else if (zNa) {
                int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_mmc2c_chat_file_auto_download_bg_rank, 20);
                float fMa = ((oy1.e) ((e0) n0.c(e0.class))).ma(d0.clicfg_mmc2c_chat_file_auto_download_bg_score, 10.0f);
                n nVar2 = (n) n0.c(n.class);
                nVar2.requireAccountInitialized();
                f fVar2 = nVar2.f391479p;
                fVar2.getClass();
                cursorH = fVar2.f220878a.h(String.format("SELECT * FROM %s File, %s Chat WHERE Chat.rank <= ? AND Chat.totallsp > ? AND Chat.chat = File.fromuser AND createtime > ? AND File.status = ? ORDER BY File.createtime DESC LIMIT 1;", "C2CMsgAutoDownloadFile", "C2CChatUsageResult"), new String[]{String.valueOf(iSa), String.valueOf(fMa), String.valueOf(System.currentTimeMillis() - 432000000), String.valueOf(1)});
                try {
                    if (cursorH.moveToNext()) {
                        tbVarA2 = fVar2.a(cursorH);
                    } else {
                        cursorH.close();
                        tbVarA2 = null;
                    }
                    tbVarA = tbVarA2;
                    i16 = 3;
                } finally {
                }
            } else {
                n nVar3 = (n) n0.c(n.class);
                nVar3.requireAccountInitialized();
                f fVar3 = nVar3.f391479p;
                fVar3.getClass();
                cursorH = fVar3.f220878a.h(String.format("SELECT * FROM %s WHERE status = %s AND priority >= ? AND createtime > ? AND filesize <= ? ORDER BY priority DESC, createtime DESC LIMIT 1;", "C2CMsgAutoDownloadFile", 1), new String[]{String.valueOf(fSa), String.valueOf(System.currentTimeMillis() - 432000000), String.valueOf(jSa)});
                try {
                    if (cursorH.moveToNext()) {
                        tbVarA3 = fVar3.a(cursorH);
                    } else {
                        cursorH.close();
                        tbVarA3 = null;
                    }
                    tbVarA = tbVarA3;
                    i16 = 2;
                } finally {
                }
            }
            if (tbVarA == null) {
                m2.j("MicroMsg.Priority.C2CFileAutoDownloader", "autodownloadfile is null %d %.2f", Long.valueOf(jSa), Float.valueOf(fSa));
                return;
            }
            i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(tbVarA.f410630e, tbVarA.f410637o);
            q qVarU = q.u((d3.E4(i8VarH2.V0()) && i8VarH2.J0() == 0) ? g9.u(i8VarH2.j()) : i8VarH2.j());
            if (qVarU == null) {
                m2.j("MicroMsg.Priority.C2CFileAutoDownloader", "appMsgContent is null", null);
                n nVar4 = (n) n0.c(n.class);
                nVar4.requireAccountInitialized();
                f fVar4 = nVar4.f391479p;
                String str2 = tbVarA.f410629d;
                long j16 = tbVarA.f410637o;
                SQLiteStatement sQLiteStatement = fVar4.f220880c;
                sQLiteStatement.bindString(1, str2);
                sQLiteStatement.bindLong(2, j16);
                m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileStorage", "delete %s img %s %s", Integer.valueOf(sQLiteStatement.executeUpdateDelete()), str2, Long.valueOf(j16));
                return;
            }
            if (tbVarA.f410632g == 2) {
                com.tencent.mm.pluginsdk.model.app.d dVarR0 = ((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).R0(Long.valueOf(tbVarA.f410629d).longValue(), i8VarH2.V0());
                if (dVarR0 == null) {
                    com.tencent.mm.pluginsdk.model.app.d dVar = new com.tencent.mm.pluginsdk.model.app.d();
                    String strT = vj0.b.t();
                    String str3 = qVarU.f347423f;
                    String str4 = qVarU.f347455n;
                    z7 z7VarA = z7.a(strT);
                    String str5 = z7VarA.f199965f;
                    if (str5 != null) {
                        i17 = i16;
                        String strK = e8.k(str5, false, false);
                        if (str5.equals(strK)) {
                            cls = n.class;
                        } else {
                            cls = n.class;
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    } else {
                        cls = n.class;
                        i17 = i16;
                    }
                    b3 b3Var = a3.f199467a;
                    z2 z2VarO = b3Var.o(z7VarA, null);
                    if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                        z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                        if (z2VarO2.a()) {
                            z2VarO2.f199952a.t(z2VarO2.f199953b);
                        }
                    }
                    if (x8.K0(str3)) {
                        str = strT + "da_" + System.currentTimeMillis();
                        if (!x8.K0(str4)) {
                            str = str + "." + str4;
                        }
                    } else {
                        if (!x8.K0(str4) && !str3.endsWith(str4)) {
                            str3 = str3 + "." + str4;
                        }
                        String str6 = strT + str3;
                        if (w6.k(str6)) {
                            int i19 = 1;
                            while (true) {
                                if (i19 >= 20) {
                                    str = str6;
                                    i18 = 20;
                                    break;
                                }
                                if (!w6.k(strT + i19 + "_" + str3)) {
                                    str = strT + i19 + "_" + str3;
                                    i18 = 20;
                                    break;
                                }
                                i19++;
                            }
                            if (i19 == i18) {
                                str = strT + "da_" + System.currentTimeMillis();
                                if (!x8.K0(str4)) {
                                    str = str + "." + str4;
                                }
                            }
                        } else {
                            str = str6;
                        }
                    }
                    try {
                        if (!new r6(str).r().o().equalsIgnoreCase(new r6(z7.a(strT)).o())) {
                            str = strT + "da_" + System.currentTimeMillis();
                            m2.s("MicroMsg.Priority.PriorityUtil", "maybe DirTraversal attach. %s", str);
                        }
                    } catch (Exception e16) {
                        m2.n("MicroMsg.Priority.PriorityUtil", e16, "", new Object[0]);
                        str = strT + "da_" + System.currentTimeMillis();
                        if (!x8.K0(str4)) {
                            str = str + "." + str4;
                        }
                    }
                    dVar.field_fileFullPath = str;
                    dVar.field_appId = qVarU.f347415d;
                    dVar.field_sdkVer = qVarU.f347419e;
                    dVar.field_mediaSvrId = qVarU.f347459o;
                    dVar.field_totalLen = qVarU.f347447l;
                    ((com.tencent.mm.pluginsdk.model.app.a3) ((x1) n0.c(x1.class))).aa(false);
                    dVar.field_status = 101;
                    dVar.field_isUpload = false;
                    dVar.field_createTime = kc.a();
                    dVar.field_lastModifyTime = kc.e();
                    dVar.field_msgInfoId = Long.valueOf(tbVarA.f410629d).longValue();
                    dVar.field_msgInfoTalker = i8VarH2.V0();
                    dVar.field_netTimes = 0L;
                    dVar.field_type = qVarU.f347479t;
                    ((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).insert(dVar);
                    dVarR0 = dVar;
                } else {
                    cls = n.class;
                    i17 = i16;
                }
                r6 r6Var = new r6(dVarR0.field_fileFullPath);
                if (r6Var.m() && r6Var.z() == dVarR0.field_totalLen) {
                    m2.j("MicroMsg.Priority.C2CFileAutoDownloader", "file already exist", null);
                    n nVar5 = (n) n0.c(cls);
                    nVar5.requireAccountInitialized();
                    nVar5.f391479p.e(tbVarA.f410629d, tbVarA.f410637o, 5);
                    ql3.f.INSTANCE.idkeyStat(1241L, 8L, 1L, false);
                    return;
                }
                n nVar6 = (n) n0.c(cls);
                nVar6.requireAccountInitialized();
                nVar6.f391479p.e(tbVarA.f410629d, tbVarA.f410637o, 2);
                cVar = this;
                cVar.f220875d.f220876d = tbVarA.f410629d;
                ((t0) t0.f344539d).B(new b(cVar, i8VarH2, qVarU));
                ql3.f.INSTANCE.idkeyStat(1241L, 0L, 1L, false);
                h hVarE = k.f228714a.e(i8VarH2.G);
                ((bf3.e) ((s) n0.c(s.class))).ma(4L, tbVarA.f410637o, tbVarA.f410630e, i.b(tbVarA.f410641s), hVarE.f228706b, hVarE.f228707c, tbVarA.f410633h);
            } else {
                i17 = i16;
                Iterator it = g2.A(qVarU.f347428g0).f409735f.iterator();
                while (it.hasNext()) {
                    zk0 zk0Var = (zk0) it.next();
                    if (zk0Var.T.equals(tbVarA.f410629d)) {
                        ((t1) ((lh3.i) ((mh3.q) n0.c(mh3.q.class))).Ia()).x0(cVar.f220875d);
                        if (g2.O(zk0Var, i8VarH2.V0(), i8VarH2.getMsgId(), true)) {
                            cVar.f220875d.f220876d = tbVarA.f410629d;
                            ql3.f.INSTANCE.idkeyStat(1241L, 1L, 1L, false);
                        } else {
                            ((t1) ((lh3.i) ((mh3.q) n0.c(mh3.q.class))).Ia()).d1(cVar.f220875d);
                        }
                    }
                }
            }
            if (x8.K0(cVar.f220875d.f220876d)) {
                return;
            }
            int i26 = i17;
            if (i26 == 1) {
                ql3.f.INSTANCE.idkeyStat(1241L, 6L, 1L, false);
            } else if (i26 == 2) {
                ql3.f.INSTANCE.idkeyStat(1241L, 7L, 1L, false);
            } else if (i26 == 3) {
                ql3.f.INSTANCE.idkeyStat(1241L, 9L, 1L, false);
            }
            m2.j("MicroMsg.Priority.C2CFileAutoDownloader", "downloading file way:%d currentId %s", Integer.valueOf(i26), cVar.f220875d.f220876d);
        } finally {
        }
    }
}
