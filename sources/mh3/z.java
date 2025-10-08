package mh3;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import java.io.IOException;
import java.util.HashSet;
import kotlin.coroutines.Continuation;
import oh3.g2;
import oh3.y0;
import p53.t0;
import sn0.f0;
import sn0.g0;
import wk5.i0;
import wq4.tl0;

@cv4.b
/* loaded from: classes7.dex */
public final class z extends ug0.o implements a80.k {
    public String Ca(String str, String str2, tl0 protoItem) {
        kotlin.jvm.internal.o.g(protoItem, "protoItem");
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        String strG = g2.g(str, str2, protoItem);
        kotlin.jvm.internal.o.f(strG, "buildRecordAppMsgXML(...)");
        return strG;
    }

    public final void Fa(i8 i8Var, String str) {
        lx.b bVarIa = ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia(str, i8Var.getType(), null, null);
        m2.j("MicroMsg.RecordMsgFeatureService", "recordCheckDup:%s ret:%s hitCache:%s copyResult:%s replaceResult:%s", str, Integer.valueOf(bVarIa.f301238a), Boolean.valueOf(bVarIa.f301239b), Boolean.valueOf(bVarIa.f301240c), Long.valueOf(bVarIa.f301241d));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public dm.l Ia(java.lang.String r4, java.lang.String r5, wq4.zk0 r6) {
        /*
            r3 = this;
            java.lang.String r0 = "taskName"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "fullPath"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "favDataItem"
            kotlin.jvm.internal.o.g(r6, r0)
            dm.l r0 = new dm.l
            r0.<init>()
            r0.f214947d = r4
            java.lang.String r4 = r6.T
            r0.field_mediaId = r4
            r4 = 0
            r0.f214948e = r4
            r1 = 2
            r0.field_priority = r1
            long r1 = r6.R
            r0.field_totalLen = r1
            r0.field_fullpath = r5
            java.lang.String r5 = r6.M
            r0.field_filemd5 = r5
            java.lang.String r5 = r6.f416111u
            r1 = 1
            if (r5 == 0) goto L39
            boolean r5 = wk5.n0.K(r5)
            if (r5 == 0) goto L37
            goto L39
        L37:
            r5 = r4
            goto L3a
        L39:
            r5 = r1
        L3a:
            if (r5 != 0) goto L5d
            java.lang.String r5 = r6.f416107s
            if (r5 == 0) goto L46
            boolean r5 = wk5.n0.K(r5)
            if (r5 == 0) goto L47
        L46:
            r4 = r1
        L47:
            if (r4 != 0) goto L5d
            int r4 = r6.I
            long r1 = r6.R
            int r5 = (int) r1
            int r4 = oh3.g2.r(r4, r5)
            r0.field_fileType = r4
            java.lang.String r4 = r6.f416111u
            r0.field_aesKey = r4
            java.lang.String r4 = r6.f416107s
            r0.field_fileId = r4
            goto L71
        L5d:
            r4 = 19
            r0.field_fileType = r4
            java.lang.String r4 = r6.W1
            r0.field_authKey = r4
            java.lang.String r4 = r6.V1
            r0.field_aesKey = r4
            java.lang.String r4 = r6.X1
            r0.f214975z = r4
            java.lang.String r4 = ""
            r0.field_fileId = r4
        L71:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: mh3.z.Ia(java.lang.String, java.lang.String, wq4.zk0):dm.l");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public dm.l Ka(java.lang.String r10, java.lang.String r11, wq4.zk0 r12) {
        /*
            r9 = this;
            java.lang.String r0 = "taskName"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "fullPath"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "favDataItem"
            kotlin.jvm.internal.o.g(r12, r0)
            dm.l r0 = new dm.l
            r0.<init>()
            r0.f214947d = r10
            java.lang.String r10 = r12.T
            r0.field_mediaId = r10
            r10 = 0
            r0.f214948e = r10
            r1 = 2
            r0.field_priority = r1
            long r1 = r12.f416118x0
            r0.field_totalLen = r1
            java.lang.String r1 = r12.X
            r0.field_filemd5 = r1
            r0.field_fullpath = r11
            int r11 = r12.I
            r1 = 5
            java.lang.String r2 = ""
            r3 = 19
            r4 = 1
            if (r11 != r1) goto L67
            long r5 = r12.f416089j2
            r7 = 0
            int r11 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r11 == 0) goto L67
            java.lang.String r11 = r12.U1
            if (r11 == 0) goto L47
            boolean r11 = wk5.n0.K(r11)
            if (r11 == 0) goto L48
        L47:
            r10 = r4
        L48:
            if (r10 == 0) goto L56
            r10 = 3
            r0.field_fileType = r10
            java.lang.String r10 = r12.f416093m
            r0.field_aesKey = r10
            java.lang.String r10 = r12.f416085h
            r0.field_fileId = r10
            goto L9f
        L56:
            r0.field_fileType = r3
            java.lang.String r10 = r12.W1
            r0.field_authKey = r10
            java.lang.String r10 = r12.Y1
            r0.field_aesKey = r10
            java.lang.String r10 = r12.U1
            r0.f214975z = r10
            r0.field_fileId = r2
            goto L9f
        L67:
            java.lang.String r11 = r12.f416093m
            if (r11 == 0) goto L74
            boolean r11 = wk5.n0.K(r11)
            if (r11 == 0) goto L72
            goto L74
        L72:
            r11 = r10
            goto L75
        L74:
            r11 = r4
        L75:
            if (r11 != 0) goto L8f
            java.lang.String r11 = r12.f416085h
            if (r11 == 0) goto L81
            boolean r11 = wk5.n0.K(r11)
            if (r11 == 0) goto L82
        L81:
            r10 = r4
        L82:
            if (r10 != 0) goto L8f
            r0.field_fileType = r4
            java.lang.String r10 = r12.f416093m
            r0.field_aesKey = r10
            java.lang.String r10 = r12.f416085h
            r0.field_fileId = r10
            goto L9f
        L8f:
            r0.field_fileType = r3
            java.lang.String r10 = r12.W1
            r0.field_authKey = r10
            java.lang.String r10 = r12.Y1
            r0.field_aesKey = r10
            java.lang.String r10 = r12.U1
            r0.f214975z = r10
            r0.field_fileId = r2
        L9f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: mh3.z.Ka(java.lang.String, java.lang.String, wq4.zk0):dm.l");
    }

    public void Ma(i8 i8Var, boolean z16) {
        String str;
        Iterable<x1> iterableT;
        g0.U0.getClass();
        String str2 = "MicroMsg.RecordMsgFeatureService";
        if (!((Boolean) ((oh5.n) f0.f357601n).getValue()).booleanValue()) {
            m2.j("MicroMsg.RecordMsgFeatureService", "c2c path is close", null);
            return;
        }
        if (i8Var != null) {
            String strPa = ((y40.b) ((t0) n0.c(t0.class))).Pa(i8Var, i8Var.I0(), false);
            if (w6.k(strPa)) {
                str = "] -> dst[";
                String strA = v55.u.a(i8Var, v55.w.f378984i, false, true, 2, null);
                if (!kotlin.jvm.internal.o.b(strA, strPa)) {
                    boolean zY = w6.y(strPa, strA, true);
                    Fa(i8Var, strA);
                    m2.j("MicroMsg.RecordMsgFeatureService", "move old recordMsg thumb to c2c file success: " + zY + ", src[" + strPa + str + strA + "], talker: " + i8Var.V0() + ", localId: " + i8Var.getMsgId() + ", svrId: " + i8Var.P0(), null);
                }
            } else {
                str = "] -> dst[";
            }
            v55.o oVar = v55.p.f378948i;
            v55.w wVar = v55.w.f378994v;
            String strD = v55.q.d(oVar.a(i8Var, wVar), false);
            if (w6.k(strD)) {
                String strA2 = v55.q.a(oVar.a(i8Var, wVar), true);
                if (!kotlin.jvm.internal.o.b(strD, strA2) && (iterableT = w6.t(strD, false)) != null) {
                    for (x1 x1Var : iterableT) {
                        String name = x1Var.f199918b;
                        kotlin.jvm.internal.o.f(name, "name");
                        StringBuilder sb6 = new StringBuilder();
                        String str3 = str2;
                        sb6.append(i8Var.getMsgId());
                        sb6.append('_');
                        String string = sb6.toString();
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(i8Var.P0());
                        sb7.append('_');
                        r6 r6Var = new r6(strA2, i0.u(name, string, sb7.toString(), false));
                        m2.j(str3, "move c2c temp dir, src[" + x1Var.f199917a + str + r6Var + "], talker: " + i8Var.V0() + ", localId: " + i8Var.getMsgId() + ", svrId: " + i8Var.P0() + ", ret: " + w6.y(new r6(strD, x1Var.f199918b).o(), r6Var.o(), true), null);
                        String strO = r6Var.o();
                        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                        Fa(i8Var, strO);
                        str2 = str3;
                    }
                }
                v55.t.f378974a.c(strD, true);
            }
        }
    }

    public String Na(xn4.h dataItem, String str, long j16, long j17, int i16) throws IOException {
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        int i17 = dataItem.f329097d;
        String strS = g2.s(dataItem.getString(i17 + 3), dataItem.getInteger(i17 + 2), dataItem.getString(i17 + 0), dataItem.p(), str, j16, j17, i16);
        kotlin.jvm.internal.o.f(strS, "getDataPath(...)");
        return strS;
    }

    public Object Pa(c80.b bVar, Continuation continuation) {
        lh3.i iVar = (lh3.i) n0.c(lh3.i.class);
        kotlin.jvm.internal.o.d(iVar);
        if (!ug0.g.class.isAssignableFrom(y0.class)) {
            throw new IllegalArgumentException(lh3.i.class.getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(iVar.getViewModel(), new ug0.e(iVar)).a(y0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return ((y0) ((ug0.g) c1VarA)).P3(bVar, continuation);
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(y0.class);
    }
}
