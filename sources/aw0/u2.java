package aw0;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

/* loaded from: classes7.dex */
public class u2 implements hb0.u0 {

    /* renamed from: c */
    public static final rj.l f10015c = new rj.l(20);

    /* renamed from: a */
    public final xu4.a0 f10016a;

    /* renamed from: b */
    public final ht4.t0 f10017b;

    public u2(xu4.a0 a0Var) {
        v2 v2Var = new v2(this);
        this.f10017b = v2Var;
        v2Var.a(new u2$$a(), Looper.getMainLooper());
        this.f10016a = a0Var;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00af: MOVE (r3 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:68:0x00af */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int B(java.lang.String r9, int r10, byte[] r11) throws java.lang.Throwable {
        /*
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            java.lang.String r1 = "MicroMsg.VideoInfoStorage"
            r2 = 0
            r3 = 0
            java.lang.String r4 = "ERR:"
            if (r0 == 0) goto L2a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r4)
            java.lang.String r10 = eo.k.c()
            r9.append(r10)
            java.lang.String r10 = " invalid fileName"
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r9, r3)
            int r9 = eo.k.a()
        L28:
            int r2 = r2 - r9
            return r2
        L2a:
            java.lang.String r0 = "["
            if (r10 >= 0) goto L54
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r4)
            java.lang.String r4 = eo.k.c()
            r11.append(r4)
            r11.append(r0)
            r11.append(r9)
            java.lang.String r9 = "]  invalid startOffset:"
            r11.append(r9)
            r11.append(r10)
            java.lang.String r9 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r9, r3)
            int r9 = eo.k.a()
            goto L28
        L54:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.M0(r11)
            if (r5 == 0) goto L7d
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r4)
            java.lang.String r11 = eo.k.c()
            r10.append(r11)
            r10.append(r0)
            r10.append(r9)
            java.lang.String r9 = "]  invalid writeBuf"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r9, r3)
            int r9 = eo.k.a()
            goto L28
        L7d:
            eo.j r5 = new eo.j
            r5.<init>()
            com.tencent.mm.vfs.z7 r6 = com.tencent.mm.vfs.z7.a(r9)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb5
            r7 = 1
            java.io.RandomAccessFile r6 = com.tencent.mm.vfs.w6.B(r6, r7)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb5
            r5.a()     // Catch: java.lang.Throwable -> Lae java.lang.Exception -> Lb1
            long r7 = (long) r10     // Catch: java.lang.Throwable -> Lae java.lang.Exception -> Lb1
            r6.seek(r7)     // Catch: java.lang.Throwable -> Lae java.lang.Exception -> Lb1
            r5.a()     // Catch: java.lang.Throwable -> Lae java.lang.Exception -> Lb1
            int r7 = r11.length     // Catch: java.lang.Throwable -> Lae java.lang.Exception -> Lb1
            r6.write(r11, r2, r7)     // Catch: java.lang.Throwable -> Lae java.lang.Exception -> Lb1
            r5.a()     // Catch: java.lang.Throwable -> Lae java.lang.Exception -> Lb1
            long r7 = r6.getFilePointer()     // Catch: java.lang.Throwable -> Lae java.lang.Exception -> Lb1
            int r11 = (int) r7     // Catch: java.lang.Throwable -> Lae java.lang.Exception -> Lb1
            r5.a()     // Catch: java.lang.Throwable -> Lae java.lang.Exception -> Lb1
            r6.close()     // Catch: java.lang.Exception -> La7
        La7:
            eo.k.c()
            eo.k.c()
            return r11
        Lae:
            r9 = move-exception
            r3 = r6
            goto Lf4
        Lb1:
            r11 = move-exception
            goto Lb7
        Lb3:
            r9 = move-exception
            goto Lf4
        Lb5:
            r11 = move-exception
            r6 = r3
        Lb7:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lae
            r5.<init>(r4)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r4 = eo.k.c()     // Catch: java.lang.Throwable -> Lae
            r5.append(r4)     // Catch: java.lang.Throwable -> Lae
            r5.append(r0)     // Catch: java.lang.Throwable -> Lae
            r5.append(r9)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r9 = "] \t\tOffset:"
            r5.append(r9)     // Catch: java.lang.Throwable -> Lae
            r5.append(r10)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r9 = " failed:["
            r5.append(r9)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r9 = r11.getMessage()     // Catch: java.lang.Throwable -> Lae
            r5.append(r9)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r9 = "]"
            r5.append(r9)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r9 = r5.toString()     // Catch: java.lang.Throwable -> Lae
            com.tencent.mm.sdk.platformtools.m2.e(r1, r9, r3)     // Catch: java.lang.Throwable -> Lae
            int r9 = eo.k.a()     // Catch: java.lang.Throwable -> Lae
            int r2 = r2 - r9
            if (r6 == 0) goto Lf3
            r6.close()     // Catch: java.lang.Exception -> Lf3
        Lf3:
            return r2
        Lf4:
            if (r3 == 0) goto Lf9
            r3.close()     // Catch: java.lang.Exception -> Lf9
        Lf9:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.u2.B(java.lang.String, int, byte[]):int");
    }

    public static String[] a(String str) {
        return new String[]{"CREATE TABLE IF NOT EXISTS " + str + " ( filename text  PRIMARY KEY , clientid text  , msgsvrid int  , netoffset int  , filenowsize int  , totallen int  , thumbnetoffset int  , thumblen int  , status int  , createtime long  , lastmodifytime long  , downloadtime long  , videolength int  , msglocalid int  , nettimes int  , cameratype int  , user text  , human text  , reserved1 int  , reserved2 int  , reserved3 text  , reserved4 text  , videofuncflag int ,masssendid long ,masssendlist text,videomd5 text, streamvideo byte[], statextstr text, downloadscene int, mmsightextinfo byte[], preloadsize int, videoformat int, forward_msg_local_id int,msg_uuid text)", "CREATE INDEX IF NOT EXISTS " + str + "video_status_index ON " + str + " ( status,downloadtime )", "CREATE INDEX IF NOT EXISTS " + str + "massSendIdIndex ON " + str + " ( masssendid )", "CREATE INDEX IF NOT EXISTS " + str + "LastModifyTimeIndex ON " + str + " ( lastmodifytime )", "CREATE TABLE IF NOT EXISTS " + str + "VideoHash  (size int , CreateTime long, hash text ,  cdnxml text, orgpath text);", "CREATE INDEX IF NOT EXISTS " + str + "VideoHashSizeIndex ON VideoHash ( size  )", "CREATE INDEX IF NOT EXISTS " + str + "VideoHashTimeIndex ON VideoHash ( CreateTime  )", "alter table " + str + " add share_app_info text ;", "alter table " + str + " add origin_file_name text ;", "alter table " + str + " add had_clicked_video int ;", "alter table " + str + " add media_id text ;", "alter table " + str + " add media_flag text ;", "alter table " + str + " add video_path text ;", "alter table " + str + " add media_cdnid text ;", "alter table " + str + " add video_wxa_info BLOB ;", "alter table " + str + " add weapp_source_username text ;", "alter table " + str + " add msg_talker text ;", "alter table " + str + " add forward_msg_talker text ;", "CREATE INDEX IF NOT EXISTS  " + str + "_MediaIdIndex ON " + str + " ( media_id  )"};
    }

    public static String e(String str) {
        return a3.a(str);
    }

    public static String m() {
        r7 r7Var = q7.f199827a;
        r6 r6VarI0 = vj0.b.i0("media");
        if (!r6VarI0.m()) {
            r6VarI0.H();
        }
        r6 r6Var = new r6(r6VarI0.o() + "/video");
        if (!r6Var.m()) {
            r6Var.H();
        }
        return r6Var.o();
    }

    public static String n(String str) {
        return "select " + str + ".filename," + str + ".clientid," + str + ".msgsvrid," + str + ".netoffset," + str + ".filenowsize," + str + ".totallen," + str + ".thumbnetoffset," + str + ".thumblen," + str + ".status," + str + ".createtime," + str + ".lastmodifytime," + str + ".downloadtime," + str + ".videolength," + str + ".msglocalid," + str + ".nettimes," + str + ".cameratype," + str + ".user," + str + ".human," + str + ".reserved1," + str + ".reserved2," + str + ".reserved3," + str + ".reserved4," + str + ".videofuncflag," + str + ".masssendid," + str + ".masssendlist," + str + ".videomd5," + str + ".streamvideo," + str + ".statextstr," + str + ".downloadscene," + str + ".mmsightextinfo," + str + ".preloadsize," + str + ".videoformat," + str + ".forward_msg_local_id," + str + ".msg_uuid," + str + ".share_app_info," + str + ".origin_file_name," + str + ".had_clicked_video," + str + ".media_id," + str + ".media_flag," + str + ".video_path," + str + ".media_cdnid," + str + ".video_wxa_info," + str + ".weapp_source_username," + str + ".msg_talker," + str + ".forward_msg_talker from " + str + "  ";
    }

    public static String o(String str, String[] strArr) {
        StringBuilder sb6 = new StringBuilder("select ");
        for (String str2 : strArr) {
            sb6.append(str + "." + str2 + ",");
        }
        sb6.deleteCharAt(sb6.length() - 1);
        sb6.append(" from " + str + "  ");
        return sb6.toString();
    }

    public static String p(String str) {
        return "select " + str + ".filename,downloadtime from " + str + "  ";
    }

    public static int q(String str) {
        int iZ;
        if (x8.K0(str)) {
            return -1;
        }
        r6 r6Var = new r6(z7.a(str));
        if (r6Var.m() && (iZ = (int) r6Var.z()) > 0) {
            return iZ;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static aw0.x2 w(java.lang.String r10, int r11, int r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.u2.w(java.lang.String, int, int):aw0.x2");
    }

    public boolean A(t2 t2Var) {
        nh5.a.g(null, t2Var != null);
        nh5.a.g(null, t2Var.d().length() > 0);
        x(t2Var.O);
        if (TextUtils.isEmpty(t2Var.L)) {
            t2Var.K = t2Var.K;
            t2Var.V = true;
            t2Var.L = "";
            t2Var.f9966c0 = true;
        }
        if (TextUtils.isEmpty(t2Var.f9981r)) {
            t2Var.n("");
        }
        sn0.p.a6(t2Var.f9977n, t2Var.f9981r);
        sn0.p.a6(t2Var.K, t2Var.L);
        ContentValues contentValuesB = t2Var.b();
        if (contentValuesB.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoInfoStorage", "update failed, no values set", null);
        } else {
            if (this.f10016a.e(z2.a(t2Var.d()), contentValuesB, "filename= ?", new String[]{t2Var.d()}) > 0) {
                hb0.r0 r0Var = hb0.r0.NORMAL;
                int i16 = t2Var.f9972i;
                if (i16 == 112) {
                    r0Var = hb0.r0.DOWNLOAD;
                } else if (i16 == 103 || i16 == 104) {
                    r0Var = hb0.r0.UPLOAD;
                }
                hb0.p0 p0Var = new hb0.p0(t2Var.d(), hb0.q0.UPDATE, r0Var, t2Var.f9987x, t2Var.f9988y);
                ht4.t0 t0Var = this.f10017b;
                t0Var.d(p0Var);
                t0Var.c();
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoInfoStorage", "update failed, fileName:%s", t2Var.d());
        }
        return false;
    }

    public void b(hb0.s0 s0Var, Looper looper) {
        this.f10017b.a(s0Var, looper);
    }

    public boolean c(String str, String str2) {
        x(str2);
        if (this.f10016a.delete(z2.a(str), "filename= ?", new String[]{"" + str}) <= 0) {
            return false;
        }
        hb0.p0 p0Var = new hb0.p0(str, hb0.q0.DELETE, hb0.r0.NORMAL, 1, -1L);
        ht4.t0 t0Var = this.f10017b;
        t0Var.d(p0Var);
        t0Var.c();
        return true;
    }

    public boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoInfoStorage", "deleteSnsAdByMediaId >> media is no valid", null);
            return false;
        }
        x(str);
        int iDelete = this.f10016a.delete("videoinfo2", "media_id= ?", new String[]{str});
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoInfoStorage", "deleteSnsAdByMediaId >> %s, %d", str, Integer.valueOf(iDelete));
        return iDelete > 0;
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0092: MOVE (r6 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:82:0x0092 */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int[] f(java.lang.String r17) throws java.lang.Throwable {
        /*
            r16 = this;
            r1 = r17
            r0 = 33
            int[] r0 = new int[r0]
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = com.tencent.mm.vfs.w6.l(r17)
            int r4 = (int) r4
            r5 = 102400(0x19000, float:1.43493E-40)
            java.lang.String r8 = "MicroMsg.VideoInfoStorage"
            r9 = 1
            r10 = 0
            if (r4 < r5) goto L99
            r11 = 1073741824(0x40000000, float:2.0)
            if (r4 < r11) goto L20
            goto L99
        L20:
            r5 = 32
            r0[r5] = r4
            int r11 = r4 + (-20480)
            int r11 = r11 / r5
            r12 = 512(0x200, float:7.17E-43)
            byte[] r13 = new byte[r12]
            com.tencent.mm.vfs.z7 r14 = com.tencent.mm.vfs.z7.a(r17)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L78
            java.io.RandomAccessFile r14 = com.tencent.mm.vfs.w6.B(r14, r10)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L78
            r15 = r10
        L34:
            if (r15 >= r5) goto L50
            int r5 = r15 * r11
            int r5 = r5 + 10240
            long r6 = (long) r5
            r14.seek(r6)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            r14.readFully(r13)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            int r5 = rj.m.a(r13, r10, r10, r12)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            int r5 = r5 % r6
            r5 = r5 | r6
            r0[r15] = r5     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            int r15 = r15 + 1
            r5 = 32
            goto L34
        L50:
            r14.close()     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            java.lang.String r5 = "genVideoHash finish time:%d size:%d path:%s"
            r6 = 3
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            long r11 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            long r11 = r11 - r2
            java.lang.Long r2 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            r6[r10] = r2     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            r6[r9] = r2     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            r2 = 2
            r6[r2] = r1     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            com.tencent.mm.sdk.platformtools.m2.j(r8, r5, r6)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L91
            r14.close()     // Catch: java.lang.Exception -> L72
        L72:
            return r0
        L73:
            r0 = move-exception
            goto L7a
        L75:
            r0 = move-exception
            r6 = 0
            goto L93
        L78:
            r0 = move-exception
            r14 = 0
        L7a:
            java.lang.String r2 = "genVideoHash path:%s e:%s"
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L91
            r3[r10] = r1     // Catch: java.lang.Throwable -> L91
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.c4.c(r0)     // Catch: java.lang.Throwable -> L91
            r3[r9] = r0     // Catch: java.lang.Throwable -> L91
            com.tencent.mm.sdk.platformtools.m2.e(r8, r2, r3)     // Catch: java.lang.Throwable -> L91
            if (r14 == 0) goto L8f
            r14.close()     // Catch: java.lang.Exception -> L8f
        L8f:
            r1 = 0
            return r1
        L91:
            r0 = move-exception
            r6 = r14
        L93:
            if (r6 == 0) goto L98
            r6.close()     // Catch: java.lang.Exception -> L98
        L98:
            throw r0
        L99:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "genVideoHash file size :%d , give up. :%s "
            com.tencent.mm.sdk.platformtools.m2.e(r8, r1, r0)
            com.tencent.mm.plugin.report.service.g0 r0 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            if (r4 >= r5) goto Lb0
            r2 = 10
            goto Lb2
        Lb0:
            r2 = 20
        Lb2:
            int r2 = r2 + 101
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1[r10] = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r1[r9] = r2
            r2 = 12696(0x3198, float:1.7791E-41)
            r0.c(r2, r1)
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.u2.f(java.lang.String):int[]");
    }

    public t2 g(String str) {
        t2 t2Var;
        try {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(n(z2.a(str)));
            sb6.append(" where ");
            sb6.append(z2.a(str));
            sb6.append(".filename = '");
            String str2 = "" + str;
            x8.n(str2);
            sb6.append(str2);
            sb6.append("'");
            Cursor cursorA = this.f10016a.a(sb6.toString(), null, 2);
            if (cursorA == null) {
                return null;
            }
            if (cursorA.moveToFirst()) {
                t2Var = new t2();
                t2Var.a(cursorA);
            } else {
                t2Var = null;
            }
            cursorA.close();
            return t2Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoInfoStorage", e16, "getByFileName error[%s]", e16.toString());
            return null;
        }
    }

    public String[] h(String str, int i16) throws Throwable {
        String str2;
        xu4.a0 a0Var;
        long j16;
        int[] iArr;
        int i17;
        Integer numValueOf = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoInfoStorage", "checkVideoHash in fullCheckRatio:%s path:%s stack:%s", numValueOf, str, new c4());
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str3 = "";
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoInfoStorage", "checkVideoHash failed , path:%s ", str);
        } else {
            int[] iArrF = f(str);
            if (iArrF == null || iArrF.length < 33) {
                str2 = "";
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoInfoStorage", "checkVideoHash  readHash failed :%s", str);
            } else {
                String str4 = "delete from VideoHash where CreateTime < " + (x8.i1() - 432000);
                xu4.a0 a0Var2 = this.f10016a;
                a0Var2.i("VideoHash", str4);
                int i18 = iArrF[32];
                StringBuffer stringBuffer = new StringBuffer();
                for (int i19 = 0; i19 < 32; i19++) {
                    stringBuffer.append(Integer.toHexString(iArrF[i19]));
                }
                int length = stringBuffer.length();
                Vector vector = new Vector();
                Vector vector2 = new Vector();
                Vector vector3 = new Vector();
                Vector vector4 = new Vector();
                str2 = "";
                Cursor cursorA = a0Var2.a("select size, CreateTime, hash, cdnxml, orgpath from VideoHash where size = " + i18, null, 0);
                int size = -1;
                while (true) {
                    a0Var = a0Var2;
                    if (!cursorA.moveToNext()) {
                        break;
                    }
                    long j17 = cursorA.getLong(1);
                    String string = cursorA.getString(2);
                    String string2 = cursorA.getString(3);
                    String string3 = cursorA.getString(4);
                    if (x8.K0(string) || x8.K0(string2)) {
                        j16 = jCurrentTimeMillis;
                        iArr = iArrF;
                        i17 = length;
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12696, 104, Integer.valueOf(i18));
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoInfoStorage", "checkVideoHash select error [%s][%s]", string, string2);
                    } else {
                        iArr = iArrF;
                        if (length != string.length()) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12696, 105, Integer.valueOf(i18));
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoInfoStorage", "checkVideoHash err length file:%d cursor:%d", Integer.valueOf(length), Integer.valueOf(string.length()));
                            j16 = jCurrentTimeMillis;
                            i17 = length;
                        } else {
                            j16 = jCurrentTimeMillis;
                            int i26 = 0;
                            int i27 = 0;
                            while (i27 < length) {
                                int i28 = length;
                                if (stringBuffer.charAt(i27) == string.charAt(i27)) {
                                    i26++;
                                }
                                i27++;
                                length = i28;
                            }
                            i17 = length;
                            if (size < 0 || vector3.size() <= size || ((Integer) vector3.get(size)).intValue() < i26) {
                                size = vector3.size();
                            }
                            vector3.add(Integer.valueOf(i26));
                            vector.add(string2);
                            vector2.add(string3);
                            vector4.add(Long.valueOf(j17));
                            vector3.get(size);
                            vector3.size();
                        }
                    }
                    a0Var2 = a0Var;
                    iArrF = iArr;
                    jCurrentTimeMillis = j16;
                    length = i17;
                }
                long j18 = jCurrentTimeMillis;
                int[] iArr2 = iArrF;
                cursorA.close();
                if (size < 0 || vector3.size() <= 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12696, 201, Integer.valueOf(i18));
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoInfoStorage", "checkVideoHash cursor empty maxHitIndex:%d vector:%d", Integer.valueOf(size), Integer.valueOf(vector3.size()));
                } else {
                    int iIntValue = ((Integer) vector3.get(size)).intValue();
                    int i29 = (iIntValue * 100) / 256;
                    if (i29 < 77) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12696, 202, Integer.valueOf(i18), Integer.valueOf(iIntValue), 0, Integer.valueOf(vector4.size()));
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoInfoStorage", "checkVideoHash NotEnoughHit. time:%d hit:%d percentMatch:%s arr:%d path:%s", Long.valueOf(System.currentTimeMillis() - j18), Integer.valueOf(iIntValue), Integer.valueOf(i29), Integer.valueOf(iArr2.length - 1), str);
                    } else {
                        String str5 = (String) vector.get(size);
                        String str6 = str5 == null ? str2 : str5;
                        int i36 = 0;
                        for (int i37 = 0; i37 < vector3.size(); i37++) {
                            if (i37 != size && ((Integer) vector3.get(i37)).intValue() >= iIntValue && str6.hashCode() != ((String) vector.get(i37)).hashCode()) {
                                i36++;
                            }
                        }
                        if (i36 > 0) {
                            a0Var.i("VideoHash", "delete from VideoHash where size = " + i18);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12696, 203, Integer.valueOf(i18), Integer.valueOf(iIntValue), 0, Integer.valueOf(vector4.size()), 0, "", "", "", Integer.valueOf(i36));
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoInfoStorage", "checkVideoHash Not ONE hash hit this path, give up duplicate:%s path:%s", Integer.valueOf(i36), str);
                        } else {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - j18;
                            long jK1 = x8.k1((Long) vector4.get(size), 0L);
                            String str7 = String.format("%s,%s,%s,%s,%s", Integer.valueOf(i18), Integer.valueOf(iIntValue), Long.valueOf(jK1), Integer.valueOf(vector4.size()), Long.valueOf(jCurrentTimeMillis2));
                            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                            g0Var.c(12696, 300, str7);
                            g0Var.c(12696, Integer.valueOf(i29 + 3000), str7);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoInfoStorage", "checkVideoHash Succ time:%s hit:%s match:%s%% savetime:%s path:%s xml:%s orgpath:%s", Long.valueOf(jCurrentTimeMillis2), Integer.valueOf(iIntValue), Integer.valueOf(i29), Long.valueOf(jK1), str, str6, vector2.get(size));
                            String str8 = (String) vector2.get(size);
                            long jCurrentTimeMillis3 = System.currentTimeMillis() % 1000;
                            boolean z17 = jCurrentTimeMillis3 < ((long) (i16 * 10)) || i29 < 90;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoInfoStorage", "checkVideoHashByteDiff should:%s now:%s ratio:%s percentMatch:%s debuger:%s", Boolean.valueOf(z17), Long.valueOf(jCurrentTimeMillis3), Integer.valueOf(i16), Integer.valueOf(i29), Boolean.valueOf(vs4.c.a()));
                            if (z17 || vs4.c.a()) {
                                ot4.d.c(new w2(this, str, str8, str7), "checkVideoHashByteDiff", 1);
                            }
                            str3 = str6;
                        }
                    }
                }
            }
            str3 = str2;
        }
        if (x8.K0(str3)) {
            return null;
        }
        return str3.split("##");
    }

    public final List i(String str, Long l16) {
        try {
            String strB = z2.b(str);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(n(strB));
            sb6.append(" where ");
            sb6.append(strB);
            sb6.append(".msg_talker = '");
            x8.n(str);
            sb6.append(str);
            sb6.append("' AND ");
            sb6.append(strB);
            sb6.append(".msglocalid = ");
            sb6.append(l16);
            Cursor cursorA = this.f10016a.a(sb6.toString(), null, 2);
            if (cursorA == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            if (cursorA.moveToFirst()) {
                do {
                    t2 t2Var = new t2();
                    t2Var.a(cursorA);
                    arrayList.add(t2Var);
                } while (cursorA.moveToNext());
            }
            cursorA.close();
            return arrayList;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoInfoStorage", e16, "getByFileName error[%s]", e16.toString());
            return null;
        }
    }

    public final List j(String str, Long l16) {
        try {
            String strB = z2.b(str);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(n(strB));
            sb6.append(" where ");
            sb6.append(strB);
            sb6.append(".msg_talker = '");
            x8.n(str);
            sb6.append(str);
            sb6.append("' AND ");
            sb6.append(strB);
            sb6.append(".msgsvrid = ");
            sb6.append(l16);
            Cursor cursorA = this.f10016a.a(sb6.toString(), null, 2);
            if (cursorA == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            if (cursorA.moveToFirst()) {
                do {
                    t2 t2Var = new t2();
                    t2Var.a(cursorA);
                    arrayList.add(t2Var);
                } while (cursorA.moveToNext());
            }
            cursorA.close();
            return arrayList;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoInfoStorage", e16, "getByFileName error[%s]", e16.toString());
            return null;
        }
    }

    public List k(int i16) {
        String str;
        LinkedList linkedList = new LinkedList();
        Iterator it = z2.f10046a.iterator();
        while (it.hasNext()) {
            String str2 = ((y2) it.next()).f10039a;
            if (i16 <= 0) {
                str = " ) ";
            } else {
                str = " LIMIT " + i16 + " )";
            }
            String str3 = (((" SELECT * FROM ( " + p(str2) + " WHERE status=122" + str) + " UNION SELECT * FROM ( ") + p(str2) + " WHERE status=120" + str) + " ORDER BY downloadtime DESC";
            LinkedList linkedList2 = new LinkedList();
            Cursor cursorA = null;
            try {
                cursorA = this.f10016a.a(str3, null, 2);
                if (cursorA.moveToFirst()) {
                    do {
                        linkedList2.add(cursorA.getString(0));
                    } while (cursorA.moveToNext());
                }
                cursorA.close();
                linkedList.addAll(linkedList2);
            } catch (Throwable th6) {
                if (cursorA != null) {
                    cursorA.close();
                }
                throw th6;
            }
        }
        return linkedList;
    }

    public List l(int i16, int i17, long j16) {
        LinkedList linkedList = new LinkedList();
        Iterator it = z2.f10046a.iterator();
        while (it.hasNext()) {
            String str = n(((y2) it.next()).f10039a) + " where status=" + i16 + " AND preloadsize > 0 AND lastmodifytime <= " + j16 + " ORDER BY createtime LIMIT " + i17;
            LinkedList linkedList2 = new LinkedList();
            Cursor cursorA = null;
            try {
                try {
                    cursorA = this.f10016a.a(str, null, 2);
                    if (cursorA.moveToFirst()) {
                        do {
                            t2 t2Var = new t2();
                            t2Var.a(cursorA);
                            linkedList2.add(t2Var);
                        } while (cursorA.moveToNext());
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoInfoStorage", e16, "getNeedDeletePreloadVideo error", new Object[0]);
                    if (cursorA != null) {
                    }
                }
                cursorA.close();
                linkedList.addAll(linkedList2);
            } catch (Throwable th6) {
                if (cursorA != null) {
                    cursorA.close();
                }
                throw th6;
            }
        }
        return linkedList;
    }

    public List r(int i16) {
        String str;
        LinkedList linkedList = new LinkedList();
        Iterator it = z2.f10046a.iterator();
        while (it.hasNext()) {
            String str2 = ((y2) it.next()).f10039a;
            if (i16 <= 0) {
                str = "";
            } else {
                str = " LIMIT " + i16;
            }
            String str3 = p(str2) + " WHERE status=112 ORDER BY downloadtime DESC " + str;
            LinkedList linkedList2 = new LinkedList();
            Cursor cursorA = null;
            try {
                cursorA = this.f10016a.a(str3, null, 2);
                if (cursorA.moveToFirst()) {
                    do {
                        linkedList2.add(cursorA.getString(0));
                    } while (cursorA.moveToNext());
                }
                cursorA.close();
                linkedList.addAll(linkedList2);
            } catch (Throwable th6) {
                if (cursorA != null) {
                    cursorA.close();
                }
                throw th6;
            }
        }
        return linkedList;
    }

    public List s(int i16) {
        String str;
        LinkedList linkedList = new LinkedList();
        Iterator it = z2.f10046a.iterator();
        while (it.hasNext()) {
            String str2 = ((y2) it.next()).f10039a;
            if (i16 <= 0) {
                str = " ) ";
            } else {
                str = " LIMIT " + i16 + " )";
            }
            String str3 = (((" SELECT * FROM ( " + p(str2) + " WHERE status=103" + str) + " UNION SELECT * FROM ( ") + p(str2) + " WHERE status=104" + str) + " ORDER BY downloadtime DESC";
            LinkedList linkedList2 = new LinkedList();
            Cursor cursorA = null;
            try {
                cursorA = this.f10016a.a(str3, null, 2);
                if (cursorA.moveToFirst()) {
                    do {
                        linkedList2.add(cursorA.getString(0));
                    } while (cursorA.moveToNext());
                }
                cursorA.close();
                linkedList.addAll(linkedList2);
            } catch (Throwable th6) {
                if (cursorA != null) {
                    cursorA.close();
                }
                throw th6;
            }
        }
        return linkedList;
    }

    public Cursor t(int i16, CancellationSignal cancellationSignal) {
        xu4.a0 a0Var = this.f10016a;
        if (a0Var == null) {
            return null;
        }
        return a0Var.r().query(false, "videoinfo2", new String[]{FFmpegMetadataRetriever.METADATA_KEY_FILENAME, "forward_msg_local_id", "msglocalid", "msgsvrid"}, "msg_talker IS NULL", new String[0], null, null, null, i16 + "", cancellationSignal);
    }

    public boolean u(t2 t2Var) {
        return v(t2Var, true);
    }

    public boolean v(t2 t2Var, boolean z16) {
        if (t2Var == null) {
            return false;
        }
        if (TextUtils.isEmpty(t2Var.L)) {
            t2Var.K = t2Var.K;
            t2Var.V = true;
            t2Var.L = "";
            t2Var.f9966c0 = true;
        }
        if (TextUtils.isEmpty(t2Var.f9981r)) {
            t2Var.n("");
        }
        sn0.p.a6(t2Var.f9977n, t2Var.f9981r);
        sn0.p.a6(t2Var.K, t2Var.L);
        x(t2Var.O);
        t2Var.U = -1;
        ContentValues contentValuesB = t2Var.b();
        if (((int) this.f10016a.y(z2.a(t2Var.d()), FFmpegMetadataRetriever.METADATA_KEY_FILENAME, contentValuesB, false)) == -1) {
            return false;
        }
        if (z16) {
            hb0.p0 p0Var = new hb0.p0(t2Var.d(), hb0.q0.INSERT, hb0.r0.NORMAL, t2Var.f9987x, t2Var.f9988y);
            ht4.t0 t0Var = this.f10017b;
            t0Var.d(p0Var);
            t0Var.c();
        }
        return true;
    }

    public void x(String str) {
        rj.l lVar = f10015c;
        if (lVar.get(str) != null) {
            lVar.remove(str);
        }
    }

    public void y(hb0.s0 s0Var) {
        this.f10017b.j(s0Var);
    }

    public boolean z(String str, String str2, String str3) throws Throwable {
        boolean z16;
        long j16;
        String str4 = str2 + "##" + str3;
        boolean z17 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoInfoStorage", "saveVideoHash path:%s xml:%s stack:%s", str, str4, new c4());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (x8.K0(str) || x8.K0(str4)) {
            z16 = false;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoInfoStorage", "saveVideoHash failed , path:%s xml:%s", str, str4);
        } else {
            int[] iArrF = f(str);
            if (iArrF != null && iArrF.length >= 33) {
                int i16 = iArrF[32];
                StringBuffer stringBuffer = new StringBuffer();
                for (int i17 = 0; i17 < 32; i17++) {
                    stringBuffer.append(Integer.toHexString(iArrF[i17]));
                }
                String str5 = "select cdnxml from VideoHash where size = " + i16 + " and hash = \"" + stringBuffer.toString() + "\"";
                xu4.a0 a0Var = this.f10016a;
                Cursor cursorA = a0Var.a(str5, null, 2);
                Vector vector = new Vector();
                while (cursorA.moveToNext()) {
                    vector.add(cursorA.getString(0));
                    vector.size();
                    vector.get(vector.size() - 1);
                }
                cursorA.close();
                if (vector.size() == 1 && str4.equals(vector.get(0))) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoInfoStorage", "saveVideoHash Check exist now return,time:%d,  path:%s xml:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), str, str4);
                    return true;
                }
                if (vector.size() >= 1) {
                    j16 = jCurrentTimeMillis;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12696, 102, Integer.valueOf(i16), "", "", Integer.valueOf(vector.size()));
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoInfoStorage", "saveVideoHash Err Check  xml diff OR  select more than one row,  rowCount:%d size:%d ", Integer.valueOf(vector.size()), Integer.valueOf(i16));
                    a0Var.i("VideoHash", "delete from VideoHash where size = " + i16 + " and hash = \"" + stringBuffer.toString() + "\"");
                } else {
                    j16 = jCurrentTimeMillis;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("size", Integer.valueOf(i16));
                contentValues.put("CreateTime", Long.valueOf(x8.i1()));
                contentValues.put("hash", stringBuffer.toString());
                contentValues.put("cdnxml", str4);
                contentValues.put("orgpath", str);
                long jY = a0Var.y("VideoHash", "", contentValues, false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoInfoStorage", "summersafecdn saveVideoHash time:%d insert:%d path:%s hash:%s xml:%s", Long.valueOf(System.currentTimeMillis() - j16), Long.valueOf(jY), str, stringBuffer, str4);
                if (jY < 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12696, 103, Integer.valueOf(i16));
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoInfoStorage", "saveVideoHash insert failed :%d  path:%s", Long.valueOf(jY), str);
                }
                return true;
            }
            z16 = false;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoInfoStorage", "saveVideoHash  readHash failed :%s", str);
        }
        return z16;
    }
}
