package io1;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.Calendar;
import oh3.g2;
import r53.i3;

/* loaded from: classes14.dex */
public final class r0 {

    /* renamed from: b */
    public static q0 f271664b;

    /* renamed from: a */
    public static final r0 f271663a = new r0();

    /* renamed from: c */
    public static final r4 f271665c = r4.E("ReportC2CFileByOneDay", rg0.j1.b().h(), 1);

    public static /* synthetic */ void h(r0 r0Var, boolean z16, int i16, Object obj) throws Throwable {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        r0Var.g(z16);
    }

    public final void a(x1 x1Var, StringBuilder sb6) {
        long j16 = x1Var.f199919c / 1024;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(j16);
        sb7.append('#');
        sb6.append(sb7.toString());
    }

    public final void b(x1 x1Var, boolean z16, int i16) {
        if (x1Var == null) {
        }
        long j16 = x1Var.f199920d;
        if (i16 == 30) {
            if (z16) {
                c().f271656y++;
                c().f271657z += j16;
                a(x1Var, c().M);
                return;
            }
            c().A++;
            c().B += j16;
            a(x1Var, c().N);
            return;
        }
        if (i16 == 40) {
            if (z16) {
                c().C++;
                c().D += j16;
                a(x1Var, c().Y);
                return;
            }
            c().E++;
            c().F += j16;
            a(x1Var, c().Z);
            return;
        }
        if (i16 == 50) {
            if (z16) {
                c().G++;
                c().H += j16;
                a(x1Var, c().f271631a0);
                return;
            }
            c().I++;
            c().f271629J += j16;
            a(x1Var, c().f271633b0);
            return;
        }
        switch (i16) {
            case 10:
                if (!z16) {
                    c().f271634c++;
                    c().f271635d += j16;
                    a(x1Var, c().P);
                    break;
                } else {
                    c().f271630a++;
                    c().f271632b += j16;
                    a(x1Var, c().O);
                    break;
                }
            case 11:
                if (!z16) {
                    c().f271638g++;
                    c().f271639h += j16;
                    a(x1Var, c().R);
                    break;
                } else {
                    c().f271636e++;
                    c().f271637f += j16;
                    a(x1Var, c().Q);
                    break;
                }
            case 12:
                if (!z16) {
                    c().f271642k++;
                    c().f271643l += j16;
                    a(x1Var, c().L);
                    break;
                } else {
                    c().f271640i++;
                    c().f271641j += j16;
                    a(x1Var, c().K);
                    break;
                }
            default:
                switch (i16) {
                    case 20:
                        if (!z16) {
                            c().f271646o++;
                            c().f271647p += j16;
                            a(x1Var, c().V);
                            break;
                        } else {
                            c().f271644m++;
                            c().f271645n += j16;
                            a(x1Var, c().U);
                            break;
                        }
                    case 21:
                        if (!z16) {
                            c().f271650s++;
                            c().f271651t += j16;
                            a(x1Var, c().X);
                            break;
                        } else {
                            c().f271648q++;
                            c().f271649r += j16;
                            a(x1Var, c().W);
                            break;
                        }
                    case 22:
                        if (!z16) {
                            c().f271654w++;
                            c().f271655x += j16;
                            a(x1Var, c().T);
                            break;
                        } else {
                            c().f271652u++;
                            c().f271653v += j16;
                            a(x1Var, c().S);
                            break;
                        }
                }
        }
    }

    public final q0 c() {
        q0 q0Var = f271664b;
        if (q0Var != null) {
            return q0Var;
        }
        kotlin.jvm.internal.o.o("reportData");
        throw null;
    }

    public final boolean d() {
        if (kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_report_yesterday_c2c_storage_android", "0", false, true)) || vs4.c.a()) {
            return true;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return false;
    }

    public final void e(int i16, int i17, long j16, long j17, long j18, String str) {
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("file_memory_statistics", ph5.c1.j(new oh5.l("file_memory_type", Integer.valueOf(i16)), new oh5.l("file_source_type", Integer.valueOf(i17)), new oh5.l("file_size_kb", Long.valueOf(j16 / 1024)), new oh5.l("file_nums", Long.valueOf(j17)), new oh5.l("target_ds", Long.valueOf(j18)), new oh5.l("file_size_kb_list", str)), 32337);
        m2.j("MicroMsg.ReportC2CFileByOneDay", "report done", null);
    }

    public final void f(x1 x1Var, int i16, int i17, int i18, int i19, long j16) {
        if (x1Var == null) {
            return;
        }
        m2.j("MicroMsg.ReportC2CFileByOneDay", "report35066, filePath = " + x1Var.f199917a + ", fileType = " + i16 + ", talkerType = " + i17 + ", fileIsUploadType = " + i18 + ", msgIsSendType = " + i19 + ", startTimeStamp = " + j16, null);
        String strO = w6.o(x1Var.f199918b);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("incremental_chat_record_report", ph5.c1.j(new oh5.l("file_memory_type", Integer.valueOf(i16)), new oh5.l("scan_start_timestamp", Long.valueOf(j16)), new oh5.l("file_scene", Integer.valueOf(i17)), new oh5.l("file_upload_or_download", Integer.valueOf(i18)), new oh5.l("file_from_type", Integer.valueOf(i19)), new oh5.l("file_size_kb", Long.valueOf(x1Var.f199920d / ((long) 1024))), new oh5.l("file_send_type", ""), new oh5.l("file_extension", strO)), 35066);
        m2.j("MicroMsg.ReportC2CFileByOneDay", "report done", null);
    }

    public final synchronized void g(boolean z16) throws Throwable {
        char c16;
        char c17;
        char c18;
        int i16;
        d30.e0 e0Var;
        Cursor cursor;
        x1 x1VarN;
        char c19;
        r0 r0Var;
        boolean z17;
        try {
            if (!d()) {
                m2.i("MicroMsg.ReportC2CFileByOneDay", "scan not open, return");
                return;
            }
            m2.i("MicroMsg.ReportC2CFileByOneDay", "report");
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis();
            calendar.add(6, -1);
            long timeInMillis2 = calendar.getTimeInMillis();
            long jCurrentTimeMillis = timeInMillis - 1;
            calendar.add(6, -1);
            r4 r4Var = f271665c;
            r4Var.remove("ReportC2CFileByOneDay_" + calendar.getTimeInMillis());
            if (z16) {
                timeInMillis2 = System.currentTimeMillis() - 86400000;
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            long j16 = timeInMillis2;
            boolean z18 = r4Var.getBoolean("ReportC2CFileByOneDay_" + j16, false);
            m2.i("MicroMsg.ReportC2CFileByOneDay", "report, yesterdayStartTime = " + j16 + ", yesterdayEndTime = " + jCurrentTimeMillis);
            if (z18) {
                m2.i("MicroMsg.ReportC2CFileByOneDay", j16 + " has reported, return");
                return;
            }
            i(new q0(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 4194303, null));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            int i17 = 3;
            Cursor cursorK1 = ((k8) ((u1) ((i3) rg0.j1.s(i3.class))).Ka()).K1(StateEvent.Name.MESSAGE, new String[]{"msgId", "msgSvrId", "status", "type", "createTime", "talker", "imgPath", "isSend"}, new int[]{3, 43, 1090519089, 34, 49}, j16, jCurrentTimeMillis);
            StringBuilder sb6 = new StringBuilder("report, calendar = ");
            sb6.append(calendar.getTime().getDay());
            m2.i("MicroMsg.ReportC2CFileByOneDay", sb6.toString());
            d30.e0 e0VarGa = ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).ga();
            m2.i("MicroMsg.ReportC2CFileByOneDay", "cursor count = " + cursorK1.getCount());
            while (cursorK1.moveToNext()) {
                try {
                    long j17 = cursorK1.getLong(0);
                    long j18 = cursorK1.getLong(1);
                    int i18 = cursorK1.getInt(2);
                    int i19 = cursorK1.getInt(i17);
                    long j19 = cursorK1.getLong(4);
                    String string = cursorK1.getString(5);
                    long j26 = j16;
                    String string2 = cursorK1.getString(6);
                    int i26 = cursorK1.getInt(7);
                    i8 i8Var = new i8();
                    i8Var.setMsgId(j17);
                    i8Var.v1(j18);
                    i8Var.G1(string);
                    i8Var.h1(j19);
                    i8Var.m1(string2);
                    int i27 = d3.A4(string) ? 2 : 1;
                    int i28 = i26 == 1 ? 1 : 2;
                    StringBuilder sb7 = new StringBuilder();
                    Cursor cursor2 = cursorK1;
                    sb7.append("report, msgId = ");
                    sb7.append(j17);
                    sb7.append(", status = ");
                    sb7.append(i18);
                    sb7.append(", type = ");
                    sb7.append(i19);
                    m2.i("MicroMsg.ReportC2CFileByOneDay", sb7.toString());
                    boolean z19 = i18 == 1 || i18 == 2;
                    int i29 = z19 ? 1 : 2;
                    if (i19 == 3) {
                        c16 = '\"';
                        c17 = '+';
                        c18 = '1';
                        i16 = 3;
                        e0Var = e0VarGa;
                        cursor = cursor2;
                        com.tencent.mm.modelimage.o0 o0Var = (com.tencent.mm.modelimage.o0) e0Var;
                        com.tencent.mm.modelimage.e0 e0VarV2 = o0Var.v2(i8Var);
                        p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
                        v55.w wVar = v55.w.f378984i;
                        String strBa = ((y40.b) t0Var).Ba(i8Var, wVar, e0VarV2.i(), "", "");
                        x1 x1VarN2 = w6.n(strBa);
                        if (x1VarN2 == null) {
                            v55.t tVar = v55.t.f378974a;
                            v55.m mVar = v55.m.f378936f;
                            kotlin.jvm.internal.o.d(string);
                            String strL = tVar.l(mVar, wVar, string, j17, j18, (32 & 32) != 0 ? false : false);
                            x1VarN2 = w6.n(strL);
                            m2.i("MicroMsg.ReportC2CFileExist", "newThumbPath = " + strL + ", exist = " + w6.k(strBa));
                        }
                        x1 x1Var = x1VarN2;
                        b(x1Var, z19, 12);
                        int i36 = i28;
                        f(x1Var, 12, i27, i29, i28, jCurrentTimeMillis2);
                        com.tencent.mm.modelimage.e0 e0VarI2 = o0Var.i2(Long.valueOf(e0VarV2.g()));
                        if (e0VarV2.j()) {
                            String strE = e0VarI2.e();
                            kotlin.jvm.internal.o.f(strE, "getBigImgPath(...)");
                            if (!wk5.i0.x(strE, "SERVERID://", false, 2, null)) {
                                bv4.m mVarC = bv4.n0.c(p53.t0.class);
                                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                                p53.t0 t0Var2 = (p53.t0) mVarC;
                                v55.w wVar2 = v55.w.f378982g;
                                x1 x1VarN3 = w6.n(p53.t0.X9(t0Var2, i8Var, wVar2, e0VarI2.e(), "", "", false, false, 64, null));
                                if (x1VarN3 == null) {
                                    v55.t tVar2 = v55.t.f378974a;
                                    v55.m mVar2 = v55.m.f378936f;
                                    kotlin.jvm.internal.o.d(string);
                                    x1VarN3 = w6.n(tVar2.l(mVar2, wVar2, string, j17, j18, (32 & 32) != 0 ? false : false));
                                }
                                x1 x1Var2 = x1VarN3;
                                b(x1Var2, z19, 10);
                                f(x1Var2, 10, i27, i29, i36, jCurrentTimeMillis2);
                            }
                        }
                        p53.t0 t0Var3 = (p53.t0) bv4.n0.c(p53.t0.class);
                        v55.t tVar3 = v55.t.f378974a;
                        String strBa2 = ((y40.b) t0Var3).Ba(i8Var, tVar3.d(e0VarV2.l()), e0VarV2.e(), "", "");
                        p53.t0 t0Var4 = (p53.t0) bv4.n0.c(p53.t0.class);
                        v55.w wVar3 = v55.w.f378983h;
                        String strBa3 = ((y40.b) t0Var4).Ba(i8Var, wVar3, e0VarV2.h(), "", "");
                        x1 x1VarN4 = w6.n(strBa2);
                        x1 x1VarN5 = w6.n(strBa3);
                        if (x1VarN4 == null) {
                            v55.m mVar3 = v55.m.f378936f;
                            kotlin.jvm.internal.o.d(string);
                            x1VarN4 = w6.n(tVar3.l(mVar3, wVar3, string, j17, j18, (32 & 32) != 0 ? false : false));
                        }
                        x1 x1Var3 = x1VarN4;
                        b(x1Var3, z19, 11);
                        f(x1Var3, 11, i27, i29, i36, jCurrentTimeMillis2);
                        if (!kotlin.jvm.internal.o.b(strBa2, strBa3)) {
                            if (x1VarN5 == null) {
                                v55.m mVar4 = v55.m.f378936f;
                                kotlin.jvm.internal.o.d(string);
                                x1VarN = w6.n(tVar3.l(mVar4, wVar3, string, j17, j18, (32 & 32) != 0 ? false : false));
                            } else {
                                x1VarN = x1VarN5;
                            }
                            b(x1VarN, z19, 11);
                            f(x1VarN, 11, i27, i29, i36, jCurrentTimeMillis2);
                        }
                    } else if (i19 == 34) {
                        c17 = '+';
                        c18 = '1';
                        c16 = '\"';
                        i16 = 3;
                        e0Var = e0VarGa;
                        cursor = cursor2;
                        x1 x1VarN6 = w6.n(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).ob(i8Var, string2, null, false));
                        b(x1VarN6, z19, 40);
                        f(x1VarN6, 40, i27, i29, i28, jCurrentTimeMillis2);
                    } else if (i19 != 43) {
                        if (i19 != 49) {
                            c19 = '1';
                            if (i19 != 1090519089) {
                                i16 = 3;
                                r0Var = this;
                                c16 = '\"';
                                c18 = '1';
                                c17 = '+';
                                cursor = cursor2;
                            } else {
                                try {
                                    i8 i8VarN = sn0.g0.U0.n(string, j17);
                                    if (i8VarN != null) {
                                        com.tencent.mm.pluginsdk.model.app.d dVarO0 = l5.aa().O0(rn0.q.u(i8VarN.j()).f347459o);
                                        if (dVarO0 == null) {
                                            dVarO0 = l5.aa().R0(i8VarN.getMsgId(), string);
                                        }
                                        if (dVarO0 != null) {
                                            x1 x1VarN7 = w6.n(dVarO0.field_fileFullPath);
                                            r0Var = this;
                                            r0Var.b(x1VarN7, z19, 30);
                                            c16 = '\"';
                                            c17 = '+';
                                            c18 = '1';
                                            cursor = cursor2;
                                            i16 = 3;
                                            f(x1VarN7, 30, i27, i29, i28, jCurrentTimeMillis2);
                                        }
                                    }
                                    c16 = '\"';
                                    c18 = '1';
                                    c17 = '+';
                                    cursor = cursor2;
                                    i16 = 3;
                                    e0Var = e0VarGa;
                                } catch (Throwable th6) {
                                    th = th6;
                                    throw th;
                                }
                            }
                        } else {
                            c19 = '1';
                            i16 = 3;
                            r0Var = this;
                            c16 = '\"';
                            c18 = '1';
                            c17 = '+';
                            cursor = cursor2;
                            r6 r6VarL = g2.l(string, j17, false);
                            if (r6VarL.m()) {
                                z17 = true;
                                Iterable<x1> iterableT = w6.t(r6VarL.o(), true);
                                if (iterableT != null) {
                                    for (x1 x1Var4 : iterableT) {
                                        if (x1Var4 != null && !x1Var4.f199922f) {
                                            r0 r0Var2 = f271663a;
                                            r0Var2.b(x1Var4, z19, 50);
                                            r0Var2.f(x1Var4, 50, i27, i29, i28, jCurrentTimeMillis2);
                                        }
                                    }
                                }
                            }
                            e0Var = e0VarGa;
                        }
                        z17 = true;
                        e0Var = e0VarGa;
                    } else {
                        c18 = '1';
                        i16 = 3;
                        c16 = '\"';
                        c17 = '+';
                        cursor = cursor2;
                        try {
                            ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).aa();
                            bv4.m mVarC2 = bv4.n0.c(p53.t0.class);
                            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                            p53.t0 t0Var5 = (p53.t0) mVarC2;
                            v55.w wVar4 = v55.w.f378991s;
                            x1 x1VarN8 = w6.n(p53.t0.G5(t0Var5, i8Var, wVar4, string2, false, 8, null));
                            if (x1VarN8 == null) {
                                v55.t tVar4 = v55.t.f378974a;
                                v55.m mVar5 = v55.m.f378937g;
                                kotlin.jvm.internal.o.d(string);
                                x1VarN8 = w6.n(tVar4.l(mVar5, wVar4, string, j17, j18, (32 & 32) != 0 ? false : false));
                            }
                            b(x1VarN8, z19, 21);
                            e0Var = e0VarGa;
                            f(x1VarN8, 21, i27, i29, i28, jCurrentTimeMillis2);
                            x1 x1VarN9 = w6.n(((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(i8Var, false));
                            if (x1VarN9 == null) {
                                v55.t tVar5 = v55.t.f378974a;
                                v55.m mVar6 = v55.m.f378937g;
                                v55.w wVar5 = v55.w.f378990r;
                                kotlin.jvm.internal.o.d(string);
                                x1VarN9 = w6.n(tVar5.l(mVar6, wVar5, string, j17, j18, (32 & 32) != 0 ? false : false));
                            }
                            x1 x1Var5 = x1VarN9;
                            b(x1Var5, z19, 20);
                            f(x1Var5, 20, i27, i29, i28, jCurrentTimeMillis2);
                            bv4.m mVarC3 = bv4.n0.c(p53.t0.class);
                            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                            x1 x1VarN10 = w6.n(p53.t0.E9((p53.t0) mVarC3, i8Var, string2, false, 4, null));
                            if (x1VarN10 == null) {
                                v55.t tVar6 = v55.t.f378974a;
                                v55.m mVar7 = v55.m.f378937g;
                                v55.w wVar6 = v55.w.f378992t;
                                kotlin.jvm.internal.o.d(string);
                                x1VarN10 = w6.n(tVar6.l(mVar7, wVar6, string, j17, j18, (32 & 32) != 0 ? false : false));
                            }
                            x1 x1Var6 = x1VarN10;
                            b(x1Var6, z19, 22);
                            f(x1Var6, 22, i27, i29, i28, jCurrentTimeMillis2);
                        } catch (Throwable th7) {
                            th = th7;
                            throw th;
                        }
                    }
                    e0VarGa = e0Var;
                    cursorK1 = cursor;
                    i17 = i16;
                    j16 = j26;
                } catch (Throwable th8) {
                    th = th8;
                }
            }
            long j27 = j16;
            cursorK1.close();
            m2.i("MicroMsg.ReportC2CFileByOneDay", "report, reportData = " + c());
            long jI = c().I();
            long jH = c().H();
            String string3 = c().J().toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            e(10, 2, jI, jH, j27, string3);
            long jH2 = c().h();
            long jG = c().g();
            String string4 = c().i().toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            e(10, 1, jH2, jG, j27, string4);
            long jP = c().P();
            long jO = c().O();
            String string5 = c().Q().toString();
            kotlin.jvm.internal.o.f(string5, "toString(...)");
            e(11, 2, jP, jO, j27, string5);
            long jO2 = c().o();
            long jN = c().n();
            String string6 = c().p().toString();
            kotlin.jvm.internal.o.f(string6, "toString(...)");
            e(11, 1, jO2, jN, j27, string6);
            long jV = c().V();
            long jU = c().U();
            String string7 = c().N().toString();
            kotlin.jvm.internal.o.f(string7, "toString(...)");
            e(12, 2, jV, jU, j27, string7);
            long jU2 = c().u();
            long jT = c().t();
            String string8 = c().m().toString();
            kotlin.jvm.internal.o.f(string8, "toString(...)");
            e(12, 1, jU2, jT, j27, string8);
            long jL = c().L();
            long jK = c().K();
            String string9 = c().M().toString();
            kotlin.jvm.internal.o.f(string9, "toString(...)");
            e(20, 2, jL, jK, j27, string9);
            long jK2 = c().k();
            long j28 = c().j();
            String string10 = c().l().toString();
            kotlin.jvm.internal.o.f(string10, "toString(...)");
            e(20, 1, jK2, j28, j27, string10);
            long jF = c().F();
            long jE = c().E();
            String string11 = c().G().toString();
            kotlin.jvm.internal.o.f(string11, "toString(...)");
            e(21, 2, jF, jE, j27, string11);
            long jE2 = c().e();
            long jD = c().d();
            String string12 = c().f().toString();
            kotlin.jvm.internal.o.f(string12, "toString(...)");
            e(21, 1, jE2, jD, j27, string12);
            long jX = c().X();
            long jW = c().W();
            String string13 = c().Y().toString();
            kotlin.jvm.internal.o.f(string13, "toString(...)");
            e(22, 2, jX, jW, j27, string13);
            long jW2 = c().w();
            long jV2 = c().v();
            String string14 = c().x().toString();
            kotlin.jvm.internal.o.f(string14, "toString(...)");
            e(22, 1, jW2, jV2, j27, string14);
            long jC = c().C();
            long jB = c().B();
            String string15 = c().D().toString();
            kotlin.jvm.internal.o.f(string15, "toString(...)");
            e(30, 2, jC, jB, j27, string15);
            long jB2 = c().b();
            long jA = c().a();
            String string16 = c().c().toString();
            kotlin.jvm.internal.o.f(string16, "toString(...)");
            e(30, 1, jB2, jA, j27, string16);
            long jA0 = c().a0();
            long jZ = c().Z();
            String string17 = c().b0().toString();
            kotlin.jvm.internal.o.f(string17, "toString(...)");
            e(40, 2, jA0, jZ, j27, string17);
            long jZ2 = c().z();
            long jY = c().y();
            String string18 = c().A().toString();
            kotlin.jvm.internal.o.f(string18, "toString(...)");
            e(40, 1, jZ2, jY, j27, string18);
            long jS = c().S();
            long jR = c().R();
            String string19 = c().T().toString();
            kotlin.jvm.internal.o.f(string19, "toString(...)");
            e(50, 2, jS, jR, j27, string19);
            long jR2 = c().r();
            long jQ = c().q();
            String string20 = c().s().toString();
            kotlin.jvm.internal.o.f(string20, "toString(...)");
            e(50, 1, jR2, jQ, j27, string20);
            f271665c.putBoolean("ReportC2CFileByOneDay_" + j27, true);
        } catch (Throwable th9) {
            th = th9;
        }
    }

    public final void i(q0 q0Var) {
        kotlin.jvm.internal.o.g(q0Var, "<set-?>");
        f271664b = q0Var;
    }
}
