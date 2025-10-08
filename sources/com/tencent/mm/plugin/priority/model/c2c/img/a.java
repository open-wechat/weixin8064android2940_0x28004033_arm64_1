package com.tencent.mm.plugin.priority.model.c2c.img;

import android.content.IntentFilter;
import android.database.Cursor;
import bv4.n0;
import c30.i;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.wcdb.database.SQLiteStatement;
import d30.c0;
import hu0.c3;
import iw1.d0;
import iw1.e0;
import p53.k1;
import sn0.g0;
import we3.n;
import wq4.ub;
import wv.l;
import xv.z;

/* loaded from: classes7.dex */
public class a extends kf3.a {

    /* renamed from: d */
    public final /* synthetic */ c f144368d;

    public a(c cVar, C2CImgAutoDownloader$1 c2CImgAutoDownloader$1) {
        this.f144368d = cVar;
    }

    @Override // kf3.a
    public String a() {
        return "Priority.C2CImgAutoDownloaderTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        ub ubVarB;
        ub ubVarD;
        ub ubVarB2;
        int i17;
        Cursor cursorH;
        i8 i8VarCh;
        i8 i8Var;
        int i18;
        int iB;
        ub ubVarD2;
        int i19;
        ub ubVarA;
        if (!ze3.a.a()) {
            m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "not auto download condition", null);
            return;
        }
        c cVar = this.f144368d;
        long j16 = cVar.f144370d;
        if (j16 != 0 || cVar.f144374h) {
            m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "Downloading %d pauseOnMonitor %b", Long.valueOf(j16), Boolean.valueOf(cVar.f144374h));
            return;
        }
        ((n) n0.c(n.class)).getClass();
        ((n) n0.c(n.class)).getClass();
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_mmc2c_chat_img_auto_download_flag, false)) {
            int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_mmc2c_chat_img_auto_download_rank, 10);
            float fMa = ((oy1.e) ((e0) n0.c(e0.class))).ma(d0.clicfg_mmc2c_chat_img_auto_download_score, 10.0f);
            if (x8.K0(cVar.f144373g)) {
                i16 = 0;
                ubVarB = null;
            } else {
                n nVar = (n) n0.c(n.class);
                nVar.requireAccountInitialized();
                e eVar = nVar.f391478o;
                String str = cVar.f144373g;
                eVar.getClass();
                cursorH = eVar.f144379a.h(String.format("SELECT * FROM %s Img, %s Chat WHERE Chat.rank <= ? AND Chat.totallsp > ? AND Chat.chat = ? AND Img.fromuser = ? AND Img.createtime > ? AND Img.status = ? ORDER BY Img.createtime DESC LIMIT 1;", "C2CMsgAutoDownloadRes", "C2CChatUsageResult"), new String[]{String.valueOf(iSa), String.valueOf(fMa), str, str, String.valueOf(System.currentTimeMillis() - 432000000), String.valueOf(1)});
                try {
                    if (cursorH.moveToNext()) {
                        ubVarB = eVar.a(cursorH);
                    } else {
                        cursorH.close();
                        ubVarB = null;
                    }
                    i16 = 5;
                } finally {
                }
            }
            if (ubVarB == null) {
                n nVar2 = (n) n0.c(n.class);
                nVar2.requireAccountInitialized();
                ubVarB = nVar2.f391478o.b(iSa, fMa);
                i16 = 6;
            }
            if (ubVarB == null) {
                n nVar3 = (n) n0.c(n.class);
                nVar3.requireAccountInitialized();
                ubVarD = nVar3.f391478o.d(128);
                i16 = 4;
            } else {
                ubVarD = ubVarB;
            }
            if (ubVarD == null && cVar.b()) {
                int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_mmc2c_chat_img_auto_download_bg_rank, 20);
                float fMa2 = ((oy1.e) ((e0) n0.c(e0.class))).ma(d0.clicfg_mmc2c_chat_img_auto_download_bg_score, 10.0f);
                n nVar4 = (n) n0.c(n.class);
                nVar4.requireAccountInitialized();
                ubVarB2 = nVar4.f391478o.b(iSa2, fMa2);
                i17 = 7;
            } else {
                ubVarB2 = ubVarD;
                i17 = i16;
            }
        } else {
            if (x8.K0(cVar.f144373g)) {
                ubVarD2 = null;
                i19 = 0;
            } else {
                n nVar5 = (n) n0.c(n.class);
                nVar5.requireAccountInitialized();
                e eVar2 = nVar5.f391478o;
                String str2 = cVar.f144373g;
                eVar2.getClass();
                cursorH = eVar2.f144379a.h(String.format("SELECT * FROM %s WHERE status = ? AND fromuser = ? AND priority >= ? AND createtime > ? ORDER BY createtime DESC LIMIT 1;", "C2CMsgAutoDownloadRes"), new String[]{String.valueOf(1), String.valueOf(str2), String.valueOf(0.3f), String.valueOf(System.currentTimeMillis() - 432000000)});
                try {
                    if (cursorH.moveToNext()) {
                        ubVarD2 = eVar2.a(cursorH);
                    } else {
                        cursorH.close();
                        ubVarD2 = null;
                    }
                    i19 = 1;
                } finally {
                }
            }
            if (ubVarD2 == null) {
                n nVar6 = (n) n0.c(n.class);
                nVar6.requireAccountInitialized();
                e eVar3 = nVar6.f391478o;
                eVar3.getClass();
                cursorH = eVar3.f144379a.h(String.format("SELECT * FROM %s WHERE status = ? AND priority >= ? AND createtime > ? ORDER BY createtime DESC LIMIT 1;", "C2CMsgAutoDownloadRes"), new String[]{String.valueOf(1), String.valueOf(0.3f), String.valueOf(System.currentTimeMillis() - 432000000)});
                try {
                    if (cursorH.moveToNext()) {
                        ubVarD2 = eVar3.a(cursorH);
                    } else {
                        cursorH.close();
                        ubVarD2 = null;
                    }
                    i19 = 2;
                } finally {
                }
            }
            if (ubVarD2 == null) {
                n nVar7 = (n) n0.c(n.class);
                nVar7.requireAccountInitialized();
                ubVarD2 = nVar7.f391478o.d(128);
                i19 = 4;
            }
            if (ubVarD2 == null && cVar.b()) {
                n nVar8 = (n) n0.c(n.class);
                nVar8.requireAccountInitialized();
                e eVar4 = nVar8.f391478o;
                eVar4.getClass();
                cursorH = eVar4.f144379a.h(String.format("SELECT * FROM %s WHERE status = ? AND priority >= ? AND createtime > ? ORDER BY priority DESC, createtime DESC LIMIT 1;", "C2CMsgAutoDownloadRes"), new String[]{String.valueOf(1), String.valueOf(0.1f), String.valueOf(System.currentTimeMillis() - 432000000)});
                try {
                    if (cursorH.moveToNext()) {
                        ubVarA = eVar4.a(cursorH);
                    } else {
                        cursorH.close();
                        ubVarA = null;
                    }
                    Object[] objArr = new Object[1];
                    objArr[0] = Boolean.valueOf(a3.f181960a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("plugged", -1) != 0);
                    m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "bg normal download %b", objArr);
                    ubVarB2 = ubVarA;
                    i17 = 3;
                } finally {
                }
            } else {
                ubVarB2 = ubVarD2;
                i17 = i19;
            }
        }
        if (ubVarB2 == null) {
            cVar.f144370d = 0L;
            m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "autoDownloadRes is null", null);
            return;
        }
        long j17 = ubVarB2.f411451d;
        cVar.f144370d = j17;
        m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "curMsgId %d priority %.2f prioritytype %d way %d borderPriority %.2f bgBorderPriority %.2f", Long.valueOf(j17), Double.valueOf(ubVarB2.f411462r), Integer.valueOf(ubVarB2.f411463s), Integer.valueOf(i17), Float.valueOf(0.3f), Float.valueOf(0.1f));
        try {
            i8VarCh = g0.ch(ubVarB2.f411452e, cVar.f144370d);
        } catch (Error unused) {
            m2.s("MicroMsg.Priority.C2CImgAutoDownloader", "assert while get msg by msgId", null);
            i8VarCh = null;
        }
        if (i8VarCh == null) {
            m2.e("MicroMsg.Priority.C2CImgAutoDownloader", "can't get msgInfo of " + cVar.f144370d, null);
            n nVar9 = (n) n0.c(n.class);
            nVar9.requireAccountInitialized();
            e eVar5 = nVar9.f391478o;
            long j18 = cVar.f144370d;
            SQLiteStatement sQLiteStatement = eVar5.f144381c;
            sQLiteStatement.bindLong(1, j18);
            m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgStorage", "delete %d img %d", Integer.valueOf(sQLiteStatement.executeUpdateDelete()), Long.valueOf(j18));
            cVar.f144370d = 0L;
            cVar.d();
            return;
        }
        ((i) ((c0) n0.c(c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarN2 = c2.ya().N2(i8VarCh.V0(), i8VarCh.P0());
        if (e0VarN2.f66896u == 1) {
            m2.j("MicroMsg.Priority.C2CImgAutoDownloader", cVar.f144370d + " already has hd thumb", null);
            n nVar10 = (n) n0.c(n.class);
            nVar10.requireAccountInitialized();
            nVar10.f391478o.f(cVar.f144370d, 5);
            cVar.f144370d = 0L;
            cVar.d();
            return;
        }
        ((l) ((z) n0.c(z.class))).getClass();
        c3.Ma().f265160u.add("image_" + i8VarCh.getMsgId());
        if (x8.K0(cVar.f144373g) || !cVar.f144373g.equals(i8VarCh.V0())) {
            i8Var = i8VarCh;
            i18 = -1;
            ((i) ((c0) n0.c(c0.class))).getClass();
            iB = c2.ga().b(e0VarN2.f66876a, k1.a(i8Var), 0, Long.valueOf(cVar.f144370d), cVar.f144371e, cVar, CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL, false);
            m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "start download cdnautostart %d %s result=%d", Long.valueOf(cVar.f144370d), "image_" + i8Var.getMsgId(), Integer.valueOf(iB));
        } else {
            ((i) ((c0) n0.c(c0.class))).getClass();
            i8Var = i8VarCh;
            i18 = -1;
            iB = c2.ga().b(e0VarN2.f66876a, k1.a(i8VarCh), 0, Long.valueOf(cVar.f144370d), cVar.f144371e, cVar, CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL, true);
            m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "start download cdnautostart %d %s %s result=%d", Long.valueOf(cVar.f144370d), "image_" + i8Var.getMsgId(), cVar.f144373g, Integer.valueOf(iB));
        }
        if (iB != -4 && iB != -3) {
            if (iB == -2) {
                n nVar11 = (n) n0.c(n.class);
                nVar11.requireAccountInitialized();
                nVar11.f391478o.f(cVar.f144370d, 3);
                if (i17 == 3) {
                    ql3.f.INSTANCE.idkeyStat(957L, 55L, 1L, false);
                } else if (i17 == 7) {
                    ql3.f.INSTANCE.idkeyStat(957L, 61L, 1L, false);
                }
                cVar.f144370d = 0L;
                cVar.d();
                return;
            }
            if (iB == i18) {
                n nVar12 = (n) n0.c(n.class);
                nVar12.requireAccountInitialized();
                nVar12.f391478o.f(cVar.f144370d, 4);
                if (i17 == 3) {
                    ql3.f.INSTANCE.idkeyStat(957L, 56L, 1L, false);
                } else if (i17 == 7) {
                    ql3.f.INSTANCE.idkeyStat(957L, 62L, 1L, false);
                }
                cVar.f144370d = 0L;
                cVar.d();
                return;
            }
            if (iB != 0) {
                return;
            } else {
                bf3.i.h(ubVarB2, i8Var);
            }
        }
        n nVar13 = (n) n0.c(n.class);
        nVar13.requireAccountInitialized();
        nVar13.f391478o.f(cVar.f144370d, 2);
        if (i17 == 3) {
            ql3.f.INSTANCE.idkeyStat(957L, 52L, 1L, false);
            return;
        }
        if (i17 == 1) {
            ql3.f.INSTANCE.idkeyStat(957L, 50L, 1L, false);
            return;
        }
        if (i17 == 4) {
            ql3.f.INSTANCE.idkeyStat(957L, 57L, 1L, false);
            return;
        }
        if (i17 == 5) {
            ql3.f.INSTANCE.idkeyStat(957L, 58L, 1L, false);
            return;
        }
        if (i17 == 6) {
            ql3.f.INSTANCE.idkeyStat(957L, 59L, 1L, false);
        } else if (i17 == 7) {
            ql3.f.INSTANCE.idkeyStat(957L, 60L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(957L, 51L, 1L, false);
        }
    }
}
