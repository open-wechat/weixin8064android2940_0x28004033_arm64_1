package com.tencent.mm.booter;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.q3;
import nt0.n8;

/* loaded from: classes7.dex */
public abstract class c2 {
    public static void a() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        b2 b2Var = new b2();
        if (context != null) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("crash_status_file", 4);
                String[] strArrSplit = sharedPreferences.getString("crashlist", "").split(";");
                if (strArrSplit != null && strArrSplit.length >= 1) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString("crashlist", "");
                    editorEdit.commit();
                    for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                        String str = strArrSplit[i16];
                        String[] strArrSplit2 = str == null ? null : str.split(",");
                        if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                            if (strArrSplit2[1].equals(MMBugReportContents.f50574c)) {
                                b2Var.a(10, 1);
                            } else {
                                b2Var.a(11, 1);
                                if (com.tencent.mm.sdk.platformtools.a3.f181961b.equals(strArrSplit2[0])) {
                                    b2Var.a(14, 1);
                                }
                                if ((com.tencent.mm.sdk.platformtools.a3.f181961b + ":push").equals(strArrSplit2[0])) {
                                    b2Var.a(17, 1);
                                }
                                if ((com.tencent.mm.sdk.platformtools.a3.f181961b + ":tools").equals(strArrSplit2[0])) {
                                    b2Var.a(20, 1);
                                }
                                if (strArrSplit2[1].equals("java")) {
                                    b2Var.a(12, 1);
                                    if (com.tencent.mm.sdk.platformtools.a3.f181961b.equals(strArrSplit2[0])) {
                                        b2Var.a(15, 1);
                                    }
                                    if ((com.tencent.mm.sdk.platformtools.a3.f181961b + ":push").equals(strArrSplit2[0])) {
                                        b2Var.a(18, 1);
                                    }
                                    if ((com.tencent.mm.sdk.platformtools.a3.f181961b + ":tools").equals(strArrSplit2[0])) {
                                        b2Var.a(21, 1);
                                    }
                                }
                                if (strArrSplit2[1].equals("jni")) {
                                    b2Var.a(13, 1);
                                    if (com.tencent.mm.sdk.platformtools.a3.f181961b.equals(strArrSplit2[0])) {
                                        b2Var.a(16, 1);
                                    }
                                    if ((com.tencent.mm.sdk.platformtools.a3.f181961b + ":push").equals(strArrSplit2[0])) {
                                        b2Var.a(19, 1);
                                    }
                                    if ((com.tencent.mm.sdk.platformtools.a3.f181961b + ":tools").equals(strArrSplit2[0])) {
                                        b2Var.a(22, 1);
                                    }
                                }
                                if (strArrSplit2[1].equals("first")) {
                                    if (com.tencent.mm.sdk.platformtools.a3.f181961b.equals(strArrSplit2[0])) {
                                        b2Var.a(23, 1);
                                    }
                                    if ((com.tencent.mm.sdk.platformtools.a3.f181961b + ":push").equals(strArrSplit2[0])) {
                                        b2Var.a(24, 1);
                                    }
                                    if ((com.tencent.mm.sdk.platformtools.a3.f181961b + ":tools").equals(strArrSplit2[0])) {
                                        b2Var.a(25, 1);
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("AndroidGooglePlayCrashUploadSizeLimit", 8192);
        if (context2 != null && iB > 0) {
            try {
                SharedPreferences sharedPreferences2 = context2.getSharedPreferences("crash_status_file", 4);
                if (sharedPreferences2.getInt("googleplaysizelimit", 8192) != iB) {
                    SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                    editorEdit2.putInt("googleplaysizelimit", iB);
                    editorEdit2.commit();
                }
            } catch (Throwable unused2) {
            }
        }
        com.tencent.mm.storage.r2 r2VarQ = n8.b().q();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_REPORT_LAST_TIME_REPORT_DYNACFG_VER_LONG;
        if (System.currentTimeMillis() - x8.k1((Long) r2VarQ.m(y2Var, null), 0L) > 21600000) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(279L, ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("AndroidDynamicConfigVer", 0) % 16, 1L, false);
            n8.b().q().x(y2Var, Long.valueOf(System.currentTimeMillis()));
        }
        com.tencent.mm.storage.r2 r2VarQ2 = n8.b().q();
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_REPORT_LAST_TIME_REPORT_VIDEO_SEND_RECV_COUNT_LONG;
        if (System.currentTimeMillis() - x8.k1((Long) r2VarQ2.m(y2Var2, null), 0L) > 21600000) {
            n8.b().q().x(y2Var2, Long.valueOf(System.currentTimeMillis()));
            ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
            aw0.u2 u2VarYa = aw0.m2.ya();
            u2VarYa.getClass();
            int[] iArr = {0, 0, 0, 0, 0, 0};
            try {
                String str2 = "select status, videofuncflag, human from videoinfo2 where lastmodifytime > " + (x8.i1() - 21600);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoInfoStorage", "reportVideoMsgCount sql:%s", str2);
                Cursor cursorA = u2VarYa.f10016a.a(str2, null, 2);
                while (true) {
                    if (!cursorA.moveToNext()) {
                        break;
                    }
                    int i17 = cursorA.getInt(0);
                    int i18 = cursorA.getInt(1);
                    String string = cursorA.getString(2);
                    if (111 == i17) {
                        char c16 = i18 == 3 ? (char) 0 : (char) 3;
                        iArr[c16] = iArr[c16] + 1;
                    } else if (199 == i17) {
                        if (nt0.w1.s().equals(string)) {
                            char c17 = i18 == 3 ? (char) 1 : (char) 4;
                            iArr[c17] = iArr[c17] + 1;
                        } else {
                            char c18 = i18 == 3 ? (char) 2 : (char) 5;
                            iArr[c18] = iArr[c18] + 1;
                        }
                    }
                }
                cursorA.close();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12696, 10010, Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]), Integer.valueOf(iArr[2]), Integer.valueOf(iArr[3]), Integer.valueOf(iArr[4]), Integer.valueOf(iArr[5]));
            } catch (Exception unused3) {
            }
        }
        if (System.currentTimeMillis() - x8.k1((Long) rg0.j1.u().d().l(81939, null), 0L) > 86400000) {
            new mv0.c0();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.storage.r2 r2VarQ3 = n8.b().q();
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) r2VarQ3.l(233475, bool)).booleanValue();
        com.tencent.mm.storage.o3 o3Var = (com.tencent.mm.storage.o3) n8.b().r();
        Cursor cursorA2 = ((xu4.a0) o3Var.f183662d).a("select count(rowid) from rcontact " + o3Var.I("@biz.contact", null, null), null, 2);
        int i19 = cursorA2.moveToFirst() ? cursorA2.getInt(0) : 0;
        cursorA2.close();
        if (i19 <= 0) {
            if (!zBooleanValue) {
                ((q3) n8.b().s()).k("officialaccounts");
                n8.b().q().w(233475, Boolean.TRUE);
            }
        } else if (zBooleanValue) {
            n8.b().q().w(233475, bool);
        }
        ((wk4.s0) bv4.n0.c(wk4.s0.class)).aa().b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PostTaskLightweightJob", "use time %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
