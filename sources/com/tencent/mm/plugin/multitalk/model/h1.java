package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import k83.d4;
import k83.e4;

/* loaded from: classes13.dex */
public class h1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i1 f141189d;

    public h1(i1 i1Var) {
        this.f141189d = i1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        i1 i1Var = this.f141189d;
        if (i1Var.f141198d.f141368s == e4.Talking) {
            d4 d4VarCa = e3.Ca();
            int i16 = i1Var.f141198d.f141377x;
            k83.q3 q3Var = d4VarCa.f287347d;
            if (q3Var != null) {
                String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i16 / 60), Integer.valueOf(i16 % 60)}, 2));
                kotlin.jvm.internal.o.f(str, "format(...)");
                q3Var.l(str);
            }
            i4 i4Var = i4.INSTANCE;
            i4Var.getClass();
            byte[] bArr = new byte[4];
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.f140784c.SetAppCmd(54, bArr, 1);
            int i17 = 0;
            if (bArr[0] > 0) {
                i4Var.f140843t++;
                v0 v0Var = i1Var.f141198d;
                if (v0Var.C != null) {
                    if (!v0Var.f141361p && yc4.v.ma()) {
                        v0Var.f141361p = true;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onNetWorkChangeToMobileNet", null);
                        z zVar = v0Var.C;
                        if (zVar != null) {
                            zVar.o();
                        }
                    }
                    v0 v0Var2 = i1Var.f141198d;
                    v0Var2.getClass();
                    if (yc4.v.ma()) {
                        v0Var2.f141361p = true;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onNetWorkCostMax", null);
                        z zVar2 = v0Var2.C;
                        if (zVar2 != null) {
                            zVar2.f();
                        }
                    }
                }
            }
            z zVar3 = i1Var.f141198d.C;
            if (zVar3 != null) {
                zVar3.b4();
            }
            int iL = dh.m.l(com.tencent.mm.sdk.platformtools.a3.f181960a);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byte[] bArrArray = byteBufferAllocate.order(byteOrder).putInt(iL).array();
            int length = bArrArray.length;
            i4Var.getClass();
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(85, bArrArray, length);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "batTemp = " + iL, null);
            int i18 = dh.m.i(com.tencent.mm.sdk.platformtools.a3.f181960a);
            byte[] bArrArray2 = ByteBuffer.allocate(4).order(byteOrder).putInt(i18).array();
            int length2 = bArrArray2.length;
            i4Var.getClass();
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(86, bArrArray2, length2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "batQuan = " + i18, null);
            boolean zA = nd4.d.a();
            byte[] bArrArray3 = ByteBuffer.allocate(4).order(byteOrder).putInt(zA ? 1 : 0).array();
            int length3 = bArrArray3.length;
            i4Var.getClass();
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(87, bArrArray3, length3);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "lowBat = " + (zA ? 1 : 0), null);
            byte[] bArrArray4 = ByteBuffer.allocate(4).order(byteOrder).putInt(wg.t.k().c().d() ? 1 : 0).array();
            int length4 = bArrArray4.length;
            i4Var.getClass();
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(96, bArrArray4, length4);
            int[] iArrP = dh.m.p();
            int[] iArrC = vn.r.c();
            float fD = 1.0f / vn.t.d();
            if (iArrP.length > 0 && iArrC.length > 0) {
                float f16 = 0.0f;
                while (i17 < iArrP.length) {
                    try {
                        f16 += ((100.0f * fD) * iArrP[i17]) / iArrC[i17];
                    } catch (Exception unused) {
                    }
                    i17++;
                }
                i17 = (int) f16;
            }
            byte[] bArrArray5 = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i17).array();
            i4 i4Var2 = i4.INSTANCE;
            int length5 = bArrArray5.length;
            i4Var2.getClass();
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(91, bArrArray5, length5);
        }
    }
}
