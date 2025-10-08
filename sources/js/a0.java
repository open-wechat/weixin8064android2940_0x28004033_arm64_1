package js;

import android.net.Uri;
import android.os.SystemClock;
import au0.h0;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.y6;
import com.tencent.mm.vfs.z7;
import hu0.g2;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import rg0.j1;
import sn0.f0;
import sn0.g0;
import wk5.i0;

/* loaded from: classes7.dex */
public final class a0 extends zs.a {

    /* renamed from: o */
    public static final b f283258o = new b(null);

    /* renamed from: i */
    public final b0 f283259i;

    /* renamed from: m */
    public final g2 f283260m;

    /* renamed from: n */
    public final g2 f283261n;

    public a0(b0 params) {
        kotlin.jvm.internal.o.g(params, "params");
        this.f283259i = params;
        this.f283260m = new g(this);
        this.f283261n = new z(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0200  */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v26, types: [int] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object s(js.a0 r18, g73.f r19, bn4.b r20, boolean r21, java.lang.String r22, long r23, com.tencent.mm.pluginsdk.model.app.d r25, boolean r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js.a0.s(js.a0, g73.f, bn4.b, boolean, java.lang.String, long, com.tencent.mm.pluginsdk.model.app.d, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0227  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object t(js.a0 r23, g73.f r24, bn4.b r25, boolean r26, long r27, com.tencent.mm.pluginsdk.model.app.d r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instructions count: 863
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js.a0.t(js.a0, g73.f, bn4.b, boolean, long, com.tencent.mm.pluginsdk.model.app.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final long u(a0 a0Var, String str, String str2) throws FileNotFoundException {
        r6 r6VarR;
        b0 b0Var = a0Var.f283259i;
        boolean z16 = true;
        if (!i0.w(str, "content://", false)) {
            return w6.d(str, str2, true);
        }
        try {
            r6 r6Var = new r6(z7.a(str2));
            r6 r6VarR2 = r6Var.r();
            if (r6VarR2 == null || !r6VarR2.m()) {
                z16 = false;
            }
            if (!z16 && (r6VarR = r6Var.r()) != null) {
                r6VarR.H();
            }
            long jD = w6.d(str, str2, false);
            if (jD > 0) {
                return jD;
            }
            InputStream inputStreamOpenInputStream = a3.f181960a.getContentResolver().openInputStream(Uri.parse(str));
            if (inputStreamOpenInputStream == null) {
                b0Var.f283269h.put("send_copy_file_err", "FisIsNull");
                m2.j("MicroMsg.AppMsg.SendFileTask", a0Var.j() + " copyFile fis is null", null);
                return -3L;
            }
            try {
                y6 y6Var = new y6(str2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i16 = inputStreamOpenInputStream.read(bArr);
                        if (i16 <= 0) {
                            ai5.b.a(y6Var, null);
                            m2.j("MicroMsg.AppMsg.SendFileTask", a0Var.j() + " copyFile use fis", null);
                            long jL = w6.l(str2);
                            ai5.b.a(inputStreamOpenInputStream, null);
                            return jL;
                        }
                        y6Var.write(bArr, 0, i16);
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e16) {
            b0Var.f283269h.put("send_copy_file_err", String.valueOf(e16.getMessage()));
            m2.n("MicroMsg.AppMsg.SendFileTask", e16, a0Var.j() + " copyFile error " + str, new Object[0]);
            return -1L;
        }
    }

    public static final void w(a0 a0Var, g73.f fVar, int i16) {
        LifecycleScope lifecycleScope;
        a0Var.getClass();
        StringBuilder sb6 = new StringBuilder("onMsgSendFail Id:");
        sb6.append(fVar.getLong(fVar.f236587d + 0));
        sb6.append(" Talker:");
        int i17 = fVar.f236587d;
        int i18 = i17 + 3;
        sb6.append(fVar.getString(i18));
        sb6.append(" retCode:");
        sb6.append(i16);
        m2.j("MicroMsg.AppMsg.SendFileTask", sb6.toString(), null);
        switch (i16) {
            case -520023:
            case -520019:
            case -520008:
            case -520002:
            case -510001:
                StringBuilder sb7 = new StringBuilder("download_file_");
                int i19 = i17 + 0;
                sb7.append(fVar.getLong(i19));
                sb7.append('_');
                sb7.append(fVar.getString(i18));
                sb7.append('_');
                int i26 = i17 + 2;
                sb7.append(fVar.getLong(i26));
                kotlinx.coroutines.flow.m2 m2VarDa = ((wv.f) ((xv.x) n0.c(xv.x.class))).da(sb7.toString());
                kotlinx.coroutines.flow.m2 m2VarFa = ((wv.f) ((xv.x) n0.c(xv.x.class))).fa("upload_file_" + fVar.getLong(i19) + '_' + fVar.getString(i18) + '_' + fVar.getLong(i26));
                rg0.b bVar = j1.b().f345549g;
                if (bVar != null && (lifecycleScope = bVar.f345451e) != null) {
                    us4.i.d(lifecycleScope, null, new j(m2VarDa, m2VarFa, a0Var, null), 1, null);
                    break;
                }
                break;
            default:
                i8 i8VarK = g0.U0.k(fVar.getString(i18), fVar.getLong(i17 + 0));
                if (i8VarK != null) {
                    i8VarK.C1(5);
                    ((u1) n0.c(u1.class)).Ka().vb(i8VarK.getMsgId(), i8VarK, true);
                    ((oh3.u1) ((a80.i) n0.c(a80.i.class))).da(i8VarK.getMsgId());
                    ((com.tencent.mm.insane_statistic.a) ((j50.u) n0.c(j50.u.class))).aa(i8VarK);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object x(js.a0 r16, g73.f r17, bn4.b r18, boolean r19, java.lang.String r20, long r21, com.tencent.mm.pluginsdk.model.app.d r23, kotlin.coroutines.Continuation r24) {
        /*
            r0 = r24
            r16.getClass()
            boolean r1 = r0 instanceof js.k
            if (r1 == 0) goto L1a
            r1 = r0
            js.k r1 = (js.k) r1
            int r2 = r1.f283317f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L1a
            int r2 = r2 - r3
            r1.f283317f = r2
            r3 = r16
            goto L21
        L1a:
            js.k r1 = new js.k
            r3 = r16
            r1.<init>(r3, r0)
        L21:
            r10 = r1
            java.lang.Object r0 = r10.f283315d
            uh5.a r11 = uh5.a.f373049d
            int r1 = r10.f283317f
            r12 = 1
            if (r1 == 0) goto L3a
            if (r1 != r12) goto L32
            kotlin.ResultKt.throwOnFailure(r0)
            goto La7
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3a:
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = 104857600(0x6400000, double:5.1806538E-316)
            int r0 = (r21 > r0 ? 1 : (r21 == r0 ? 0 : -1))
            if (r0 <= 0) goto L47
            r0 = 1800(0x708, double:8.893E-321)
            goto L67
        L47:
            r0 = 10485760(0xa00000, double:5.180654E-317)
            int r0 = (r21 > r0 ? 1 : (r21 == r0 ? 0 : -1))
            if (r0 <= 0) goto L51
            r0 = 600(0x258, double:2.964E-321)
            goto L67
        L51:
            r0 = 5242880(0x500000, double:2.590327E-317)
            int r0 = (r21 > r0 ? 1 : (r21 == r0 ? 0 : -1))
            if (r0 <= 0) goto L5b
            r0 = 180(0xb4, double:8.9E-322)
            goto L67
        L5b:
            r0 = 1048576(0x100000, double:5.180654E-318)
            int r0 = (r21 > r0 ? 1 : (r21 == r0 ? 0 : -1))
            if (r0 <= 0) goto L65
            r0 = 60
            goto L67
        L65:
            r0 = 30
        L67:
            r4 = 1000(0x3e8, double:4.94E-321)
            long r13 = r0 * r4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r16.j()
            r0.append(r1)
            java.lang.String r1 = " parallelUploadFile timeout:"
            r0.append(r1)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.AppMsg.SendFileTask"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            js.n r15 = new js.n
            r9 = 0
            r0 = r15
            r1 = r19
            r2 = r18
            r3 = r16
            r4 = r17
            r5 = r20
            r6 = r23
            r7 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9)
            r10.f283317f = r12
            java.lang.Object r0 = kotlinx.coroutines.y3.c(r13, r15, r10)
            if (r0 != r11) goto La7
            goto Lb8
        La7:
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lb0
            int r0 = r0.intValue()
            goto Lb3
        Lb0:
            r0 = -520021(0xfffffffffff810ab, float:NaN)
        Lb3:
            java.lang.Integer r11 = new java.lang.Integer
            r11.<init>(r0)
        Lb8:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: js.a0.x(js.a0, g73.f, bn4.b, boolean, java.lang.String, long, com.tencent.mm.pluginsdk.model.app.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final int y(a0 a0Var, g73.f fVar) {
        a0Var.getClass();
        f0 f0Var = g0.U0;
        String string = fVar.getString(fVar.f236587d + 3);
        int i16 = fVar.f236587d;
        int i17 = i16 + 0;
        i8 i8VarK = f0Var.k(string, fVar.getLong(i17));
        if (i8VarK == null) {
            return -520002;
        }
        i8VarK.C1(2);
        int i18 = i16 + 3;
        int iS = f0Var.s(fVar.getString(i18), fVar.getLong(i17), i8VarK);
        if (iS <= 0) {
            m2.j("MicroMsg.AppMsg.SendFileTask", a0Var.j() + " update first msg info fail localId:" + fVar.getLong(i17) + " talker:" + fVar.getString(i18) + " updateResult:" + iS, null);
            return -520015;
        }
        m2.j("MicroMsg.AppMsg.SendFileTask", a0Var.j() + " update first msg info sucesss localId:" + fVar.getLong(i17) + " talker:" + fVar.getString(i18) + " svrId:" + fVar.getLong(i16 + 1), null);
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object B(dm.g r19, bn4.b r20, com.tencent.mm.pluginsdk.model.app.d r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js.a0.B(dm.g, bn4.b, com.tencent.mm.pluginsdk.model.app.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void D(com.tencent.mm.modelbase.f fVar) {
        n1 n1Var;
        h0 h0VarTrackState;
        int i16 = fVar.f66521b;
        if (i16 == -24 || i16 == -44 || (n1Var = fVar.f66524e) == null || (h0VarTrackState = n1Var.trackState()) == null) {
            return;
        }
        for (Map.Entry entry : ((LinkedHashMap) h0VarTrackState.i()).entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                this.f283259i.f283269h.put(entry.getKey(), value);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object E(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof js.s
            if (r0 == 0) goto L13
            r0 = r8
            js.s r0 = (js.s) r0
            int r1 = r0.f283364i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f283364i = r1
            goto L18
        L13:
            js.s r0 = new js.s
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f283362g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f283364i
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            long r1 = r0.f283361f
            java.lang.Object r4 = r0.f283360e
            js.c0 r4 = (js.c0) r4
            java.lang.Object r0 = r0.f283359d
            js.a0 r0 = (js.a0) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L62
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            long r4 = android.os.SystemClock.elapsedRealtime()
            js.c0 r8 = new js.c0
            r2 = 0
            r8.<init>(r2)
            js.b0 r2 = r7.f283259i
            r2.f283276o = r8
            js.t r2 = new js.t
            r6 = 0
            r2.<init>(r7, r8, r6)
            r0.f283359d = r7
            r0.f283360e = r8
            r0.f283361f = r4
            r0.f283364i = r3
            java.lang.Object r0 = r2.invoke(r0)
            if (r0 != r1) goto L5f
            return r1
        L5f:
            r0 = r7
            r1 = r4
            r4 = r8
        L62:
            r8 = 1097859072(0x41700000, float:15.0)
            r0.H(r8, r3)
            java.util.Map r8 = r4.f283288b
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r5 = r5 - r1
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r5)
            java.lang.String r1 = "send_first_cgi_cost"
            r8.put(r1, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: js.a0.E(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object F(dm.g r6, bn4.b r7, com.tencent.mm.pluginsdk.model.app.d r8, boolean r9, kotlin.coroutines.Continuation r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof js.u
            if (r0 == 0) goto L13
            r0 = r10
            js.u r0 = (js.u) r0
            int r1 = r0.f283376i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f283376i = r1
            goto L18
        L13:
            js.u r0 = new js.u
            r0.<init>(r5, r10)
        L18:
            java.lang.Object r10 = r0.f283374g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f283376i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r10)
            goto L72
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            boolean r9 = r0.f283373f
            java.lang.Object r6 = r0.f283372e
            r7 = r6
            bn4.b r7 = (bn4.b) r7
            java.lang.Object r6 = r0.f283371d
            js.a0 r6 = (js.a0) r6
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5a
        L41:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = r6.b()
            if (r10 == 0) goto L79
            r0.f283371d = r5
            r0.f283372e = r7
            r0.f283373f = r9
            r0.f283376i = r4
            java.lang.Object r10 = r5.B(r6, r7, r8, r0)
            if (r10 != r1) goto L59
            return r1
        L59:
            r6 = r5
        L5a:
            java.lang.Number r10 = (java.lang.Number) r10
            int r8 = r10.intValue()
            if (r8 != 0) goto L73
            if (r9 == 0) goto L73
            r8 = 0
            r0.f283371d = r8
            r0.f283372e = r8
            r0.f283376i = r3
            java.lang.Object r10 = r6.z(r7, r0)
            if (r10 != r1) goto L72
            return r1
        L72:
            return r10
        L73:
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r8)
            return r6
        L79:
            int r6 = r5.G(r6, r7, r8)
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: js.a0.F(dm.g, bn4.b, com.tencent.mm.pluginsdk.model.app.d, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int G(dm.g gVar, bn4.b bVar, com.tencent.mm.pluginsdk.model.app.d dVar) {
        bn4.a aVar = (bn4.a) bVar.getCustom(bVar.f17155e + 8);
        if (aVar == null) {
            return -520009;
        }
        String str = gVar.field_fileId;
        if (str == null) {
            str = "";
        }
        int i16 = aVar.f437857d;
        aVar.set(i16 + 2, str);
        String str2 = gVar.field_aesKey;
        aVar.set(i16 + 3, str2 != null ? str2 : "");
        aVar.set(i16 + 1, "@cdn_" + aVar.getString(i16 + 2) + '_' + aVar.getString(i16 + 3) + "_1");
        long j16 = gVar.field_fileLength;
        if (j16 != 0) {
            aVar.set(i16 + 0, Long.valueOf(j16));
        }
        String field_filemd5 = gVar.field_filemd5;
        kotlin.jvm.internal.o.f(field_filemd5, "field_filemd5");
        if (!wk5.n0.K(field_filemd5)) {
            String field_filemd52 = gVar.field_filemd5;
            kotlin.jvm.internal.o.f(field_filemd52, "field_filemd5");
            bVar.set(bVar.f17155e + 24, field_filemd52);
        }
        this.f283259i.f283273l = gVar;
        return 0;
    }

    public final void H(float f16, boolean z16) {
        b0 b0Var = this.f283259i;
        if (b0Var.f283274m < f16) {
            b0Var.f283274m = f16;
        }
        if (z16) {
            r();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    @Override // i73.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof js.x
            if (r0 == 0) goto L13
            r0 = r9
            js.x r0 = (js.x) r0
            int r1 = r0.f283388i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f283388i = r1
            goto L18
        L13:
            js.x r0 = new js.x
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f283386g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f283388i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            long r1 = r0.f283385f
            java.lang.Object r4 = r0.f283384e
            i73.q r4 = (i73.q) r4
            java.lang.Object r0 = r0.f283383d
            js.a0 r0 = (js.a0) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7c
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r2 = r8.j()
            r9.append(r2)
            java.lang.String r2 = " start to uploadAttach"
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            java.lang.String r2 = "MicroMsg.AppMsg.SendFileTask"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r5)
            long r6 = android.os.SystemClock.elapsedRealtime()
            i73.q r9 = new i73.q
            r9.<init>(r3)
            js.b0 r2 = r8.f283259i
            r2.f283277p = r9
            js.y r2 = new js.y
            r2.<init>(r8, r9, r5)
            r0.f283383d = r8
            r0.f283384e = r9
            r0.f283385f = r6
            r0.f283388i = r4
            java.lang.Object r0 = r2.invoke(r0)
            if (r0 != r1) goto L79
            return r1
        L79:
            r0 = r8
            r4 = r9
            r1 = r6
        L7c:
            int r9 = r4.f268071a
            if (r9 != 0) goto L85
            r9 = 1119092736(0x42b40000, float:90.0)
            r0.H(r9, r3)
        L85:
            java.util.Map r9 = r4.f268072b
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r5 = r5 - r1
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r5)
            java.lang.String r1 = "upload_cost"
            r9.put(r1, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: js.a0.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // i73.k
    public Object b(Continuation continuation) {
        int i16;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        b0 b0Var = this.f283259i;
        linkedHashMap.putAll(b0Var.f283269h);
        i73.n nVar = b0Var.f283275n;
        String str2 = "PrepareError";
        if (nVar != null) {
            i16 = 0;
            str = "Success";
        } else {
            i16 = -520009;
            str = "PrepareError";
        }
        if (nVar != null) {
            linkedHashMap.putAll(nVar.f268060b);
            int i17 = nVar.f268059a;
            if (i17 != 0) {
                i16 = i17;
            } else {
                str2 = str;
            }
            str = str2;
        }
        c0 c0Var = b0Var.f283276o;
        if (c0Var != null) {
            linkedHashMap.putAll(c0Var.f283288b);
            int i18 = c0Var.f283287a;
            if (i18 != 0) {
                str = "SendFirstCgiError";
                i16 = i18;
            }
        }
        i73.q qVar = b0Var.f283277p;
        if (qVar != null) {
            linkedHashMap.putAll(qVar.f268072b);
            int i19 = qVar.f268071a;
            if (i19 != 0) {
                str = "UploadError";
                i16 = i19;
            }
        }
        i73.l lVar = b0Var.f283278q;
        if (lVar != null) {
            linkedHashMap.putAll(lVar.f268046b);
            int i26 = lVar.f268045a;
            if (i26 != 0) {
                str = "SendCgiError";
                i16 = i26;
            }
        }
        i73.r rVar = b0Var.f283279r;
        if (rVar != null) {
            linkedHashMap.putAll(rVar.f268074b);
            int i27 = rVar.f268073a;
            if (i27 != 0) {
                str = "UpdateMsgError";
                i16 = i27;
            }
        }
        if (i16 == -520007) {
            ss4.f fVarCa = ((mo3.h) ((ss4.e) n0.c(ss4.e.class))).Ca();
            linkedHashMap.put("send_from_last_screen", new Integer(fVarCa.s()));
            linkedHashMap.put("send_network_tick_rate", new Float(fVarCa.x()));
            linkedHashMap.put("send_from_last_network_min", new Integer(fVarCa.p()));
            linkedHashMap.put("send_process_status", new Integer(fVarCa.y()));
        }
        linkedHashMap.put("send_result_ret_code", new Integer(i16));
        linkedHashMap.put("send_result_type", str);
        linkedHashMap.put("send_total_cost", new Long(SystemClock.elapsedRealtime() - this.f268038e));
        linkedHashMap.put("inner_version", new Integer(31));
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ob(32784, linkedHashMap, 10);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc(b0Var.f283266e, linkedHashMap, 32784);
        m2.j("MicroMsg.AppMsg.SendFileTask", "report32784: " + b0Var.f283266e + ' ' + linkedHashMap, null);
        return oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0013  */
    @Override // i73.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof js.v
            if (r0 == 0) goto L13
            r0 = r6
            js.v r0 = (js.v) r0
            int r1 = r0.f283380g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f283380g = r1
            goto L18
        L13:
            js.v r0 = new js.v
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f283378e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f283380g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f283377d
            i73.r r0 = (i73.r) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L6c
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r2 = r5.j()
            r6.append(r2)
            java.lang.String r2 = " start to updateMsg"
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            java.lang.String r2 = "MicroMsg.AppMsg.SendFileTask"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r4)
            i73.r r6 = new i73.r
            r2 = 0
            r6.<init>(r2)
            js.b0 r2 = r5.f283259i
            r2.f283279r = r6
            js.w r2 = new js.w
            r2.<init>(r5, r6, r4)
            r0.f283377d = r6
            r0.f283380g = r3
            java.lang.Object r0 = r2.invoke(r0)
            if (r0 != r1) goto L6b
            return r1
        L6b:
            r0 = r6
        L6c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: js.a0.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0017  */
    @Override // i73.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(di5.l r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js.a0.d(di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0013  */
    @Override // i73.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof js.q
            if (r0 == 0) goto L13
            r0 = r9
            js.q r0 = (js.q) r0
            int r1 = r0.f283355i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f283355i = r1
            goto L18
        L13:
            js.q r0 = new js.q
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f283353g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f283355i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            long r1 = r0.f283352f
            java.lang.Object r4 = r0.f283351e
            i73.l r4 = (i73.l) r4
            java.lang.Object r0 = r0.f283350d
            js.a0 r0 = (js.a0) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7c
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r2 = r8.j()
            r9.append(r2)
            java.lang.String r2 = " start to sendCgi"
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            java.lang.String r2 = "MicroMsg.AppMsg.SendFileTask"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r5)
            long r6 = android.os.SystemClock.elapsedRealtime()
            i73.l r9 = new i73.l
            r9.<init>(r3)
            js.b0 r2 = r8.f283259i
            r2.f283278q = r9
            js.r r2 = new js.r
            r2.<init>(r8, r9, r5)
            r0.f283350d = r8
            r0.f283351e = r9
            r0.f283352f = r6
            r0.f283355i = r4
            java.lang.Object r0 = r2.invoke(r0)
            if (r0 != r1) goto L79
            return r1
        L79:
            r0 = r8
            r4 = r9
            r1 = r6
        L7c:
            r9 = 1120403456(0x42c80000, float:100.0)
            r0.H(r9, r3)
            java.util.Map r9 = r4.f268046b
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r5 = r5 - r1
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r5)
            java.lang.String r1 = "send_cost"
            r9.put(r1, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: js.a0.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // i73.c
    public Integer g(boolean z16) {
        bn4.a aVar;
        Integer numG = super.g(z16);
        if (numG != null) {
            return numG;
        }
        g73.f fVar = this.f283259i.f283270i;
        if (fVar == null) {
            return -520009;
        }
        f0 f0Var = g0.U0;
        int i16 = fVar.f236587d;
        i8 i8VarK = f0Var.k(fVar.getString(i16 + 3), fVar.getLong(i16 + 0));
        if (i8VarK == null) {
            return -520002;
        }
        if (!i8VarK.V2()) {
            if (!((i8VarK.F & 4) == 4)) {
                if (i8VarK.P0() == 0 || i8VarK.S0() != 2) {
                    return null;
                }
                qn4.c cVar = new qn4.c();
                String strX1 = i8VarK.X1();
                if (strX1 == null) {
                    strX1 = "";
                }
                cVar.fromXml(strX1);
                bn4.b bVarM = cVar.m();
                if (bVarM == null || (aVar = (bn4.a) bVarM.getCustom(bVarM.f17155e + 8)) == null) {
                    return null;
                }
                Long lValueOf = Long.valueOf(aVar.u());
                if (!(lValueOf.longValue() != 0)) {
                    lValueOf = null;
                }
                return (lValueOf == null || lValueOf.longValue() == i8VarK.P0()) ? null : -520008;
            }
        }
        return -520023;
    }

    @Override // i73.c
    public i73.m i() {
        g73.a aVar;
        i73.m mVar = new i73.m(this.f268039f, this);
        b0 b0Var = this.f283259i;
        g73.f fVar = b0Var.f283270i;
        if (fVar != null) {
            int i16 = fVar.f236587d;
            aVar = new g73.a(fVar.getLong(i16 + 0), fVar.getString(i16 + 3));
        } else {
            aVar = null;
        }
        mVar.f268057f = aVar;
        mVar.f268058g = b0Var.f283274m;
        mVar.f268054c = b0Var.f283275n;
        mVar.f268055d = b0Var.f283277p;
        mVar.f268056e = b0Var.f283278q;
        i73.r rVar = b0Var.f283279r;
        return mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object z(bn4.b r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js.a0.z(bn4.b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
