package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import com.tencent.mm.repairer.config.msgrefactor.RepairerConfigCalcC2CMediaInfo;
import com.tencent.mm.repairer.config.msgrefactor.RepairerConfigCalcTypeMsgsStorage;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDatabase;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public class t0 implements x2 {
    @Override // com.tencent.mm.vfs.x2
    public void a(CancellationSignal cancellationSignal) {
        synchronized (c1.f199534g) {
            c1.f199536i = new HashMap();
        }
        com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "Begin statistics maintenance", null);
    }

    @Override // com.tencent.mm.vfs.x2
    public boolean b(String str, q2 q2Var, CancellationSignal cancellationSignal) {
        return true;
    }

    @Override // com.tencent.mm.vfs.x2
    public void c(boolean z16, boolean z17, CancellationSignal cancellationSignal) {
        int i16;
        boolean z18;
        long jMax;
        if (z16 || z17) {
            synchronized (c1.f199534g) {
                com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "Interrupted statistics maintenance, statistics count: " + c1.f199536i.size(), null);
                c1.f199535h.putAll(c1.f199536i);
                c1.f199536i = null;
            }
            return;
        }
        try {
            Iterable iterableO = e8.o(new NativeFileSystem("${extData}/MicroMsg/${accountSalt}/record").b(a3.f199467a.c()), "", false, null);
            if (iterableO != null) {
                Iterator it = ((j65.b) iterableO).iterator();
                jMax = 0;
                while (true) {
                    j65.c cVar = (j65.c) it;
                    if (!cVar.hasNext()) {
                        break;
                    }
                    x1 x1Var = (x1) cVar.next();
                    if (x1Var.f199922f) {
                        long j16 = x1Var.f199921e;
                        if (j16 > 1650902400000L) {
                            jMax = Math.max(jMax, j16);
                        }
                    }
                }
            } else {
                jMax = 0;
            }
            if (jMax > 0) {
                ql3.f fVar = ql3.f.INSTANCE;
                fVar.c(21388, "@WrongMigration-record", 0, 0, "", 0, 0, 0, 0, 0, Long.valueOf(jMax), 0, 0, com.tencent.mm.sdk.platformtools.z.f182620e);
                fVar.s(1912, 2);
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_C2C_OTHER_ACCOUNT_WRONG_MIGRANT_INT_SYNC;
                if (r2VarD.t(y2Var, 0L) == 0) {
                    rg0.j1.u().d().x(y2Var, 2);
                }
            }
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_C2C_RESCUE_OTHER_ACCOUNT_VOICE2_HIT_INT_SYNC;
            if (r2VarD2.r(y2Var2, 0) != 0) {
                rg0.j1.u().d().x(y2Var2, 0);
                ql3.f fVar2 = ql3.f.INSTANCE;
                fVar2.c(21388, "@WrongMigration-voice2", 0, 0, "", 0, 0, 0, 0, 0, 0, 0, 0, com.tencent.mm.sdk.platformtools.z.f182620e);
                fVar2.s(1912, 3);
            }
            com.tencent.mm.storage.r2 r2VarD3 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var3 = com.tencent.mm.storage.y2.USERINFO_C2C_RESCUE_OTHER_ACCOUNT_VIDEO_HIT_INT_SYNC;
            if (r2VarD3.r(y2Var3, 0) != 0) {
                rg0.j1.u().d().x(y2Var3, 0);
                ql3.f fVar3 = ql3.f.INSTANCE;
                fVar3.c(21388, "@WrongMigration-video", 0, 0, "", 0, 0, 0, 0, 0, 0, 0, 0, com.tencent.mm.sdk.platformtools.z.f182620e);
                fVar3.s(1912, 4);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("VFS.DiskFileStatistics", e16, "Cannot report wrong migration", new Object[0]);
        }
        d();
        if (!(qy1.d.g().c(new RepairerConfigCalcTypeMsgsStorage()) == 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "calcMediaMessageStorage expt false", null);
        } else if (System.currentTimeMillis() - com.tencent.mm.sdk.platformtools.r4.G().getLong("last_calcTypeMessageStorage", 0L) < 1209600000) {
            com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "Not time to calcTypeMessageStorage", null);
        } else {
            try {
                xu4.f.p();
                i73.i.eb();
            } finally {
                try {
                } finally {
                }
            }
        }
        if (!(qy1.d.g().c(new RepairerConfigCalcC2CMediaInfo()) == 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "calcC2CMediaInfo expt false", null);
        } else if (System.currentTimeMillis() - com.tencent.mm.sdk.platformtools.r4.G().getLong("last_calcC2CMediaInfo", 0L) < 1209600000) {
            com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "Not time to calcC2CMediaInfo", null);
        } else {
            try {
                i73.i.J3();
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("VFS.DiskFileStatistics", th6, "calcC2CMediaInfo failed", new Object[0]);
            }
        }
        try {
            ((rd5.t0) rd5.t0.f344539d).h(new s0(this, xu4.f.f427799h, true), "saveDbFreePage");
            ((rd5.t0) rd5.t0.f344539d).h(new s0(this, xu4.f.f427800i, false), "saveDbFreePage");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterable<x1> list = new NativeFileSystem("${data}/MicroMsg/${account}").b(a3.f199467a.c()).list("");
            if (list != null) {
                for (x1 x1Var2 : list) {
                    if (!x1Var2.f199922f && x1Var2.f199918b.endsWith(".db")) {
                        String str = "${data}/MicroMsg/${account}/" + x1Var2.f199918b;
                        a1 a1Var = new a1("@DiskSpace-DB", 12, 0, str, x1Var2.f199920d, 1, 0, 1, x1Var2.f199919c, x1Var2.f199921e - jCurrentTimeMillis, 0L, 0L);
                        synchronized (c1.f199534g) {
                            Map map = c1.f199536i;
                            if (map == null) {
                                map = c1.f199535h;
                            }
                            map.put(str + "|@DiskSpace-DB", a1Var);
                        }
                    }
                }
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("VFS.DiskFileStatistics", e17, "Failed to calculate databases.", new Object[0]);
        }
        boolean z19 = "1".equals(qy1.d.g().j("clicfg_diskspace_force_report", "0", true, true)) || c1.j() || vs4.c.a();
        synchronized (c1.f199534g) {
            Map map2 = c1.f199536i;
            c1.f199535h = map2;
            Iterator it5 = map2.values().iterator();
            int i17 = 0;
            while (true) {
                i16 = 14;
                if (!it5.hasNext()) {
                    break;
                }
                a1 a1Var2 = (a1) it5.next();
                Iterator it6 = ((HashSet) c1.f199544q).iterator();
                while (true) {
                    if (it6.hasNext()) {
                        if (((b1) it6.next()).c(a1Var2)) {
                            z18 = true;
                            break;
                        }
                    } else {
                        z18 = false;
                        break;
                    }
                }
                if (!z18) {
                    if (z19 && a1Var2.f199455e > 0) {
                        ql3.f.INSTANCE.c(21388, a1Var2.f199451a, Integer.valueOf(a1Var2.f199452b), Integer.valueOf(a1Var2.f199453c), a1Var2.f199454d, Long.valueOf(a1Var2.f199455e), Integer.valueOf(a1Var2.f199456f), Integer.valueOf(a1Var2.f199457g), Integer.valueOf(a1Var2.f199458h), Long.valueOf(a1Var2.f199459i), 0L, Long.valueOf(a1Var2.f199460j), Long.valueOf(a1Var2.f199461k), Long.valueOf(a1Var2.f199462l), com.tencent.mm.sdk.platformtools.z.f182620e);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "KV > name: %s, type: %d, flags: %d, path: %s, totalSize: %d, fileCount: %d, dirCount: %d, maxDepth: %d, maxFileSize: %d, filesAge: %d", a1Var2.f199451a, Integer.valueOf(a1Var2.f199452b), Integer.valueOf(a1Var2.f199453c), a1Var2.f199454d, Long.valueOf(a1Var2.f199455e), Integer.valueOf(a1Var2.f199456f), Integer.valueOf(a1Var2.f199457g), Integer.valueOf(a1Var2.f199458h), Long.valueOf(a1Var2.f199459i), Long.valueOf(a1Var2.f199460j));
                    i17++;
                }
            }
            Iterator it7 = ((HashSet) c1.f199544q).iterator();
            while (it7.hasNext()) {
                a1 a1VarB = ((b1) it7.next()).b();
                if (a1VarB != null) {
                    if (z19 && a1VarB.f199455e > 0) {
                        ql3.f fVar4 = ql3.f.INSTANCE;
                        Object[] objArr = new Object[i16];
                        objArr[0] = a1VarB.f199451a;
                        objArr[1] = Integer.valueOf(a1VarB.f199452b);
                        objArr[2] = Integer.valueOf(a1VarB.f199453c);
                        objArr[3] = a1VarB.f199454d;
                        objArr[4] = Long.valueOf(a1VarB.f199455e);
                        objArr[5] = Integer.valueOf(a1VarB.f199456f);
                        objArr[6] = Integer.valueOf(a1VarB.f199457g);
                        objArr[7] = Integer.valueOf(a1VarB.f199458h);
                        objArr[8] = Long.valueOf(a1VarB.f199459i);
                        objArr[9] = 0L;
                        objArr[10] = Long.valueOf(a1VarB.f199460j);
                        objArr[11] = Long.valueOf(a1VarB.f199461k);
                        objArr[12] = Long.valueOf(a1VarB.f199462l);
                        objArr[13] = com.tencent.mm.sdk.platformtools.z.f182620e;
                        fVar4.c(21388, objArr);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "KV > name: %s, type: %d, flags: %d, path: %s, totalSize: %d, fileCount: %d, dirCount: %d, maxDepth: %d, maxFileSize: %d, filesAge: %d", a1VarB.f199451a, Integer.valueOf(a1VarB.f199452b), Integer.valueOf(a1VarB.f199453c), a1VarB.f199454d, Long.valueOf(a1VarB.f199455e), Integer.valueOf(a1VarB.f199456f), Integer.valueOf(a1VarB.f199457g), Integer.valueOf(a1VarB.f199458h), Long.valueOf(a1VarB.f199459i), Long.valueOf(a1VarB.f199460j));
                    i17++;
                }
                i16 = 14;
            }
            if (z19) {
                c1.c();
            }
            com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "End statistics maintenance, reported: %d, count: %d", Integer.valueOf(i17), Integer.valueOf(c1.f199536i.size()));
            c1.f199536i = null;
            c1.f199537j = true;
        }
        c1.b();
    }

    public final void d() {
        if (!"1".equals(qy1.d.g().j("clicfg_storage_efficiency_report", "0", true, true))) {
            com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "calcAndSaveMessageStorage expt false", null);
            return;
        }
        long j16 = 0;
        if (System.currentTimeMillis() - com.tencent.mm.sdk.platformtools.r4.G().getLong("last_calcAndSaveMessageStorage", 0L) < 1209600000) {
            com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "Not time to calcAndSaveMessageStorage", null);
            return;
        }
        int i16 = 4;
        try {
            xu4.f.p();
            SQLiteDatabase sQLiteDatabaseR = rg0.j1.u().f345459f.r();
            Cursor cursorRawQuery = sQLiteDatabaseR.rawQuery("SELECT type,sum(1),sum(length(CAST(content AS BLOB))) as contentSize,sum(length(hex(lvbuffer))/2),sum(length(hex(reserved))/2) FROM message GROUP BY type ORDER BY contentSize DESC", null);
            long j17 = 0;
            long j18 = 0;
            long j19 = 0;
            long j26 = 0;
            long j27 = 0;
            while (cursorRawQuery.moveToNext()) {
                int i17 = cursorRawQuery.getInt(0);
                long j28 = cursorRawQuery.getLong(1);
                long j29 = cursorRawQuery.getLong(2) + cursorRawQuery.getLong(3) + cursorRawQuery.getLong(i16);
                com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "type = $type, count = $count, contentSize = $contentSize, lvbufferSize = $lvbufferSize, reservedSize = $reservedSize, sumSize = $sumSize", null);
                if (System.currentTimeMillis() % 10 != j16) {
                    ql3.f.INSTANCE.c(21019, Long.valueOf(j28), Long.valueOf(j29), Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.sensor.z.CTRL_INDEX), "" + i17, "", Long.valueOf(j29 / j28));
                }
                j17 += j28;
                if (i17 == 1) {
                    j18 = j28;
                } else if (i17 == 3) {
                    j19 = j28;
                } else if (i17 == 34) {
                    j27 = j28;
                } else if (i17 == 43) {
                    j26 = j28;
                }
                j16 = 0;
                i16 = 4;
            }
            cursorRawQuery.close();
            Cursor cursorRawQuery2 = sQLiteDatabaseR.rawQuery("SELECT SUM(videolength) FROM videoinfo2,message WHERE message.msgId=videoinfo2.msglocalid", null);
            long j36 = 0;
            while (cursorRawQuery2.moveToNext()) {
                j36 = cursorRawQuery2.getLong(0);
            }
            cursorRawQuery2.close();
            Cursor cursorRawQuery3 = sQLiteDatabaseR.rawQuery("SELECT SUM(VoiceLength) FROM voiceinfo,message WHERE message.msgId=voiceinfo.msglocalid", null);
            long j37 = 0;
            while (cursorRawQuery3.moveToNext()) {
                j37 = cursorRawQuery3.getLong(0) / 1000;
            }
            cursorRawQuery3.close();
            com.tencent.mm.sdk.platformtools.r4.G().y("daily_storage_total_msg_count", j17);
            com.tencent.mm.sdk.platformtools.r4.G().y("daily_storage_text_msg_count", j18);
            com.tencent.mm.sdk.platformtools.r4.G().y("daily_storage_image_msg_count", j19);
            com.tencent.mm.sdk.platformtools.r4.G().y("daily_storage_video_msg_count", j26);
            com.tencent.mm.sdk.platformtools.r4.G().y("daily_storage_voice_msg_count", j27);
            com.tencent.mm.sdk.platformtools.r4.G().y("daily_storage_video_msg_len", j36);
            com.tencent.mm.sdk.platformtools.r4.G().y("daily_storage_voice_msg_len", j37);
            com.tencent.mm.sdk.platformtools.r4.G().y("last_calcAndSaveMessageStorage", System.currentTimeMillis());
        } finally {
            try {
            } finally {
            }
        }
    }
}
