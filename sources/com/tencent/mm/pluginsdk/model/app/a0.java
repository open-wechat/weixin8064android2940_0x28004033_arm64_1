package com.tencent.mm.pluginsdk.model.app;

import android.graphics.Bitmap;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_AskShare;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import nt0.n8;

/* loaded from: classes7.dex */
public class a0 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ long f178591d;

    /* renamed from: e */
    public final /* synthetic */ String f178592e;

    /* renamed from: f */
    public final /* synthetic */ String f178593f;

    /* renamed from: g */
    public final /* synthetic */ String f178594g;

    /* renamed from: h */
    public final /* synthetic */ int f178595h;

    /* renamed from: i */
    public final /* synthetic */ boolean f178596i;

    /* renamed from: m */
    public final /* synthetic */ int f178597m;

    public a0(c0 c0Var, long j16, String str, String str2, String str3, int i16, boolean z16, int i17) {
        this.f178591d = j16;
        this.f178592e = str;
        this.f178593f = str2;
        this.f178594g = str3;
        this.f178595h = i16;
        this.f178596i = z16;
        this.f178597m = i17;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) throws Throwable {
        String strZ6;
        String str2 = this.f178592e;
        long j16 = this.f178591d;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMessageExtension", "getThumbByCdn start failed: msgid:%d startRet:%d thumbUrl:%s", Long.valueOf(j16), Integer.valueOf(i16), str2);
            return i16;
        }
        if (gVar == null) {
            return 0;
        }
        int i17 = gVar.field_retCode;
        String str3 = this.f178593f;
        if (i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMessageExtension", "getThumbByCdn failed: msgid:%d sceneResult.field_retCode:%d thumbUrl:%s", Long.valueOf(j16), Integer.valueOf(gVar.field_retCode), str2);
            w6.h(str3);
        } else {
            k8 k8Var = (k8) n8.b().v();
            String str4 = this.f178594g;
            i8 i8VarH2 = k8Var.H2(str4, j16);
            if (i8VarH2.P0() != j16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMessageExtension", "hy: appmsg %d has been deleted", Long.valueOf(j16));
                return 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageExtension", "hy: %d current msg type is %d", Long.valueOf(j16), Integer.valueOf(i8VarH2.getType()));
            byte[] bArrO = w6.O(str3, 0, -1);
            int i18 = this.f178595h;
            if (i18 == 33 || i18 == 36 || i18 == 46 || i18 == 44 || i18 == 48 || i18 == 101 || i18 == 76 || i18 == 92 || i18 == 93) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                String strD6 = com.tencent.mm.modelimage.c2.ya().d6(i8VarH2, bArrO, 100, Bitmap.CompressFormat.JPEG);
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                String strP3 = com.tencent.mm.modelimage.c2.ya().p3(i8VarH2, strD6, true);
                lx.b bVarCa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ca(strP3, 33, null, null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageExtension", "fileCheckDup %s ret:%s hitCache:%s deleteResult:%s copyResult:%s replaceResult:%s", strP3, Integer.valueOf(bVarCa.f301238a), Boolean.valueOf(bVarCa.f301239b), Boolean.FALSE, Boolean.valueOf(bVarCa.f301240c), Long.valueOf(bVarCa.f301241d));
                w6.h(str3);
                strZ6 = strD6;
            } else if (i18 == 68 && oy4.l.b(RepairerConfigMvvmItem_AskShare.class)) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                strZ6 = com.tencent.mm.modelimage.c2.ya().z6(i8VarH2, bArrO, Bitmap.CompressFormat.PNG, false, 480, 480);
            } else {
                boolean zP2 = i8VarH2.p2();
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                com.tencent.mm.modelimage.o0 o0VarYa = com.tencent.mm.modelimage.c2.ya();
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
                o0VarYa.getClass();
                boolean z17 = this.f178596i;
                strZ6 = o0VarYa.z6(i8VarH2, bArrO, compressFormat, zP2, z17 ? 128 : 120, z17 ? 128 : 120);
            }
            if (!x8.K0(strZ6)) {
                i8VarH2.m1(strZ6);
                ((k8) n8.b().v()).Db(i8VarH2.P0(), i8VarH2);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageExtension", "getThumbByCdn finished msgid:%d talker:%s thumbUrl:%s path:%s", Long.valueOf(j16), str4, str2, strZ6);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(198L, 16L, this.f178597m, false);
            g0Var.idkeyStat(198L, 17L, 1L, false);
            g0Var.idkeyStat(198L, com.tencent.mm.storage.d3.E4(str4) ? 19L : 18L, 1L, false);
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.c2.ya().doNotify();
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
