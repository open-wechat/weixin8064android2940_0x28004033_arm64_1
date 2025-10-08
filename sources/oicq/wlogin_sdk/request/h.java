package oicq.wlogin_sdk.request;

import android.os.Build;
import com.eclipsesource.mmv8.Platform;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mars.cdn.CdnLogic;
import java.io.IOException;
import nl5.a0;
import nl5.c0;
import nl5.d0;
import nl5.f0;
import nl5.j0;
import nl5.k0;
import nl5.o;
import nl5.u;
import nl5.w;
import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class h extends e {
    public h(g gVar) {
        this.f320162e = 2064;
        this.f320163f = 9;
        this.f320164g = gVar;
    }

    public byte[] g(long j16, int i16, long j17, int i17, byte[] bArr, byte[] bArr2, int i18, int i19, long[] jArr, int i26, long j18, int i27, int i28, int i29, int i36, int i37, byte[] bArr3) throws IOException {
        byte[] bArr4;
        int i38;
        byte[] bArr5;
        byte[] bArr6;
        int i39;
        byte[] bArr7;
        byte[] bArr8;
        byte[] bArrI;
        int i46;
        byte[] bArr9;
        int i47;
        byte[] bArr10;
        g gVar = this.f320164g;
        int i48 = gVar.f320173i;
        gVar.f320170f = j17;
        if (bArr2 == null || bArr2.length < 16) {
            bArr4 = null;
        } else {
            byte[] bArr11 = (byte[]) bArr2.clone();
            int length = bArr11.length - 16;
            byte[] bArr12 = new byte[length];
            System.arraycopy(bArr11, 0, bArr12, 0, length);
            byte[] bArr13 = new byte[16];
            this.f320164g.f320166b = bArr13;
            System.arraycopy(bArr11, length, bArr13, 0, 16);
            bArr4 = bArr12;
        }
        if (bArr4 == null) {
            return null;
        }
        g gVar2 = this.f320164g;
        byte[] bArr14 = gVar2.f320175k;
        byte[] bArrD = gVar2.f320168d.d();
        byte[] bArr15 = this.f320164g.f320178n;
        j0 j0Var = new j0();
        k0 k0Var = new k0();
        o oVar = new o();
        nl5.a aVar = new nl5.a();
        nl5.g gVar3 = new nl5.g();
        byte[] bArr16 = new byte[128];
        byte[] bArr17 = new byte[128];
        nl5.d dVar = new nl5.d();
        u uVar = new u();
        w wVar = new w();
        a0 a0Var = new a0();
        c0 c0Var = new c0();
        d0 d0Var = new d0();
        f0 f0Var = new f0();
        byte[] bArr18 = new byte[128];
        byte[] bArrI2 = j0Var.i(j16, i48, j17, i17);
        byte[] bArrI3 = k0Var.i(j17, bArr);
        this.f320164g.f320188x = a(bArr4);
        int length2 = bArr4.length;
        int i49 = length2 + 4;
        if (i49 > 128) {
            byte[] bArr19 = new byte[i49 + 128];
            i38 = 0;
            System.arraycopy(bArr18, 0, bArr19, 0, 4);
            bArr18 = bArr19;
        } else {
            i38 = 0;
        }
        System.arraycopy(bArr4, i38, bArr18, 4, length2);
        util.n(bArr18, i38, 262);
        util.n(bArr18, 2, length2);
        byte[] bArr20 = new byte[i49];
        System.arraycopy(bArr18, i38, bArr20, i38, i49);
        util.b("req2 a1:", util.h(bArr20));
        int i56 = i38;
        byte[] bArrI4 = aVar.i(j16, j18, i48, i26);
        byte[] bArrI5 = gVar3.i(i28, i29, i36, i37);
        byte[] bArrI6 = oVar.i(i18, i19, jArr);
        byte[] bArrI7 = d0Var.i(this.f320164g.f320175k);
        byte[] bArr21 = new byte[i56];
        byte[] bArr22 = new byte[i56];
        byte[] bArr23 = new byte[i56];
        byte[] bArr24 = new byte[i56];
        if (bArr3.length > 0) {
            int length3 = bArr3.length;
            byte[] bArr25 = new byte[length3];
            bArr6 = bArr22;
            bArr5 = bArr24;
            System.arraycopy(bArr3, 0, bArr25, 0, bArr3.length);
            util.n(bArr16, 0, CdnLogic.kGroupNoticeCDNAppType);
            int i57 = 0 + 2;
            util.n(bArr16, i57, 0);
            int i58 = i57 + 2;
            if (length3 > 128 - 4) {
                bArr10 = new byte[length3 + 4 + 64];
                i47 = 0;
                System.arraycopy(bArr16, 0, bArr10, 0, i58);
            } else {
                i47 = 0;
                bArr10 = bArr16;
            }
            System.arraycopy(bArr25, i47, bArr10, i58, length3);
            int i59 = i58 + length3;
            util.n(bArr10, 2, i59 - 4);
            bArr21 = new byte[i59];
            System.arraycopy(bArr10, 0, bArr21, 0, i59);
            i39 = 8;
        } else {
            bArr5 = bArr24;
            bArr6 = bArr22;
            i39 = 7;
        }
        if (bArr14.length > 0) {
            int length4 = bArr14.length;
            byte[] bArr26 = new byte[length4];
            System.arraycopy(bArr14, 0, bArr26, 0, bArr14.length);
            util.n(bArr17, 0, 265);
            int i66 = 0 + 2;
            util.n(bArr17, i66, 0);
            int i67 = i66 + 2;
            if (length4 > 128 - 4) {
                bArr9 = new byte[length4 + 4 + 64];
                bArr7 = bArr20;
                i46 = 0;
                System.arraycopy(bArr17, 0, bArr9, 0, i67);
            } else {
                bArr7 = bArr20;
                i46 = 0;
                bArr9 = bArr17;
            }
            System.arraycopy(bArr26, i46, bArr9, i67, length4);
            int i68 = i67 + length4;
            util.n(bArr9, 2, i68 - 4);
            bArr8 = new byte[i68];
            System.arraycopy(bArr9, 0, bArr8, 0, i68);
        } else {
            bArr7 = bArr20;
            bArr8 = bArr6;
        }
        byte[] bytes = new String(Platform.ANDROID).getBytes();
        byte[] bytes2 = Build.VERSION.RELEASE.getBytes();
        g gVar4 = this.f320164g;
        byte[] bArr27 = bArr21;
        byte[] bArrI8 = uVar.i(bytes, bytes2, gVar4.f320177m, gVar4.f320176l, new byte[0], gVar4.f320179o);
        g gVar5 = this.f320164g;
        byte[] bArrI9 = wVar.i(gVar5.f320183s, gVar5.f320184t, gVar5.f320185u, 0, gVar5.f320182r, gVar5.f320175k);
        g gVar6 = this.f320164g;
        byte[] bArrI10 = c0Var.i(bArr8, bArrI8, bArrI9, f0Var.i(j16, gVar6.f320180p, gVar6.f320181q), this.f320164g.f320166b);
        byte[] bArrI11 = a0Var.i(bArr15);
        int i69 = i39 + 1 + 1;
        if (bArrD.length > 0) {
            bArrI = dVar.i(bArrD);
            i69++;
        } else {
            bArrI = bArr23;
        }
        byte[] bArr28 = new byte[bArrI2.length + bArrI3.length + i49 + bArrI6.length + bArrI4.length + bArrI5.length + bArr27.length + bArrI10.length + bArrI.length + bArrI11.length + 0 + bArrI7.length];
        System.arraycopy(bArrI2, 0, bArr28, 0, bArrI2.length);
        int length5 = bArrI2.length + 0;
        System.arraycopy(bArrI3, 0, bArr28, length5, bArrI3.length);
        int length6 = length5 + bArrI3.length;
        System.arraycopy(bArr7, 0, bArr28, length6, i49);
        int i76 = length6 + i49;
        System.arraycopy(bArrI6, 0, bArr28, i76, bArrI6.length);
        int length7 = i76 + bArrI6.length;
        System.arraycopy(bArrI4, 0, bArr28, length7, bArrI4.length);
        int length8 = length7 + bArrI4.length;
        System.arraycopy(bArrI5, 0, bArr28, length8, bArrI5.length);
        int length9 = length8 + bArrI5.length;
        System.arraycopy(bArr27, 0, bArr28, length9, bArr27.length);
        int length10 = length9 + bArr27.length;
        System.arraycopy(bArrI10, 0, bArr28, length10, bArrI10.length);
        int length11 = length10 + bArrI10.length;
        System.arraycopy(bArrI11, 0, bArr28, length11, bArrI11.length);
        int length12 = length11 + bArrI11.length;
        System.arraycopy(bArr5, 0, bArr28, length12, 0);
        int i77 = length12 + 0;
        System.arraycopy(bArrI, 0, bArr28, i77, bArrI.length);
        System.arraycopy(bArrI7, 0, bArr28, i77 + bArrI.length, bArrI7.length);
        d(TXLiteAVCode.WARNING_VIRTUAL_BACKGROUND_DEVICE_UNSURPORTED, this.f320162e, e.f320157h, j17, 0, 0, i48, 0, b(bArr28, this.f320163f, i69));
        int i78 = this.f320159b;
        byte[] bArr29 = new byte[i78];
        System.arraycopy(this.f320161d, 0, bArr29, 0, i78);
        return bArr29;
    }

    public byte[] h(long j16, int i16, long j17, int i17, byte[] bArr, byte[] bArr2, int i18, byte[] bArr3, int i19, int i26, long[] jArr, int i27, long j18, int i28, int i29, int i36, int i37, int i38, byte[] bArr4) throws IOException {
        byte[] bArr5;
        byte[] bArr6;
        byte[] bArr7;
        byte[] bArr8;
        int i39;
        int i46;
        byte[] bArr9;
        byte[] bArr10;
        byte[] bArr11;
        byte[] bArr12;
        byte[] bArrI;
        int i47;
        byte[] bArr13;
        int i48;
        g gVar = this.f320164g;
        int i49 = gVar.f320173i;
        gVar.f320170f = j17;
        util.b("IMEI", util.h(gVar.f320175k));
        g gVar2 = this.f320164g;
        byte[] bArr14 = gVar2.f320166b;
        byte[] bArr15 = gVar2.f320175k;
        byte[] bArrD = gVar2.f320168d.d();
        byte[] bArr16 = this.f320164g.f320178n;
        j0 j0Var = new j0();
        k0 k0Var = new k0();
        byte[] bArr17 = new byte[128];
        o oVar = new o();
        nl5.a aVar = new nl5.a();
        nl5.g gVar3 = new nl5.g();
        byte[] bArr18 = new byte[128];
        byte[] bArr19 = new byte[128];
        nl5.d dVar = new nl5.d();
        u uVar = new u();
        w wVar = new w();
        a0 a0Var = new a0();
        c0 c0Var = new c0();
        d0 d0Var = new d0();
        f0 f0Var = new f0();
        byte[] bArrI2 = j0Var.i(j16, i49, j17, i17);
        byte[] bArrI3 = k0Var.i(j17, bArr);
        g gVar4 = this.f320164g;
        int i56 = gVar4.f320184t;
        byte[] bArr20 = gVar4.f320175k;
        byte[] bArr21 = new byte[90];
        util.n(bArr21, 0, 2);
        util.o(bArr21, 2, util.l());
        util.o(bArr21, 6, 5);
        util.o(bArr21, 10, (int) j16);
        util.o(bArr21, 14, i49);
        util.p(bArr21, 18, j17);
        System.arraycopy(bArr2, 0, bArr21, 26, bArr2.length);
        int length = bArr2.length + 26;
        System.arraycopy(bArr, 0, bArr21, length, bArr.length);
        int length2 = length + bArr.length;
        bArr21[length2 + 0] = (byte) 1;
        int i57 = length2 + 1;
        System.arraycopy(bArr3, 0, bArr21, i57, bArr3.length);
        int length3 = i57 + bArr3.length;
        System.arraycopy(bArr14, 0, bArr21, length3, bArr14.length);
        int length4 = length3 + bArr14.length;
        util.o(bArr21, length4, 0);
        int i58 = length4 + 4;
        bArr21[i58 + 0] = (byte) (i56 >> 0);
        int i59 = i58 + 1;
        if (bArr20 == null || bArr20.length <= 0) {
            byte[] bArr22 = new byte[16];
            util.o(bArr22, 0, util.l());
            util.o(bArr22, 4, util.l());
            util.o(bArr22, 8, util.l());
            util.o(bArr22, 12, util.l());
        } else {
            System.arraycopy(bArr20, 0, bArr21, i59, bArr20.length);
        }
        byte[] bArr23 = new byte[24];
        System.arraycopy(bArr3, 0, bArr23, 0, bArr3.length);
        util.p(bArr23, 16, j17);
        byte[] bArrB = ol5.e.b(bArr21, 0, 90, ol5.d.k(bArr23));
        int length5 = bArrB.length;
        util.n(bArr17, 0, 262);
        util.n(bArr17, 2, 0);
        if (length5 > 124) {
            bArr5 = new byte[length5 + 4 + 64];
            System.arraycopy(bArr17, 0, bArr5, 0, 4);
        } else {
            bArr5 = bArr17;
        }
        System.arraycopy(bArrB, 0, bArr5, 4, length5);
        int i66 = length5 + 4;
        util.n(bArr5, 2, i66 - 4);
        byte[] bArr24 = new byte[i66];
        System.arraycopy(bArr5, 0, bArr24, 0, i66);
        g gVar5 = this.f320164g;
        byte[] bArr25 = new byte[length5];
        System.arraycopy(bArr5, 4, bArr25, 0, length5);
        gVar5.f320188x = a(bArr25);
        byte[] bArrI4 = aVar.i(j16, j18, i49, i27);
        byte[] bArrI5 = gVar3.i(i29, i36, i37, i38);
        byte[] bArrI6 = oVar.i(i19, i26, jArr);
        byte[] bArrI7 = d0Var.i(this.f320164g.f320175k);
        byte[] bArr26 = new byte[0];
        byte[] bArr27 = new byte[0];
        byte[] bArr28 = new byte[0];
        byte[] bArr29 = new byte[0];
        if (bArr4.length > 0) {
            int length6 = bArr4.length;
            bArr6 = bArr27;
            byte[] bArr30 = new byte[length6];
            bArr7 = bArr28;
            i39 = i49;
            System.arraycopy(bArr4, 0, bArr30, 0, bArr4.length);
            byte[] bArr31 = bArr18;
            util.n(bArr31, 0, CdnLogic.kGroupNoticeCDNAppType);
            int i67 = 0 + 2;
            util.n(bArr31, i67, 0);
            int i68 = i67 + 2;
            if (length6 > 128 - 4) {
                byte[] bArr32 = new byte[length6 + 4 + 64];
                bArr8 = bArr29;
                i48 = 0;
                System.arraycopy(bArr31, 0, bArr32, 0, i68);
                bArr31 = bArr32;
            } else {
                bArr8 = bArr29;
                i48 = 0;
            }
            System.arraycopy(bArr30, i48, bArr31, i68, length6);
            int i69 = i68 + length6;
            util.n(bArr31, 2, i69 - 4);
            bArr9 = new byte[i69];
            System.arraycopy(bArr31, 0, bArr9, 0, i69);
            bArr10 = bArr15;
            i46 = 8;
        } else {
            bArr6 = bArr27;
            bArr7 = bArr28;
            bArr8 = bArr29;
            i39 = i49;
            i46 = 7;
            bArr9 = bArr26;
            bArr10 = bArr15;
        }
        if (bArr10.length > 0) {
            int length7 = bArr10.length;
            byte[] bArr33 = new byte[length7];
            bArr12 = bArr24;
            System.arraycopy(bArr10, 0, bArr33, 0, bArr10.length);
            util.n(bArr19, 0, 265);
            int i76 = 0 + 2;
            util.n(bArr19, i76, 0);
            int i77 = i76 + 2;
            if (length7 > 128 - 4) {
                bArr13 = new byte[length7 + 4 + 64];
                bArr11 = bArrI7;
                i47 = 0;
                System.arraycopy(bArr19, 0, bArr13, 0, i77);
            } else {
                bArr11 = bArrI7;
                i47 = 0;
                bArr13 = bArr19;
            }
            System.arraycopy(bArr33, i47, bArr13, i77, length7);
            int i78 = i77 + length7;
            util.n(bArr13, 2, i78 - 4);
            byte[] bArr34 = new byte[i78];
            System.arraycopy(bArr13, 0, bArr34, 0, i78);
            bArr6 = bArr34;
        } else {
            bArr11 = bArrI7;
            bArr12 = bArr24;
        }
        byte[] bytes = new String(Platform.ANDROID).getBytes();
        byte[] bytes2 = Build.VERSION.RELEASE.getBytes();
        g gVar6 = this.f320164g;
        byte[] bArr35 = bArr9;
        byte[] bArrI8 = uVar.i(bytes, bytes2, gVar6.f320177m, gVar6.f320176l, new byte[0], gVar6.f320179o);
        g gVar7 = this.f320164g;
        byte[] bArrI9 = wVar.i(gVar7.f320183s, gVar7.f320184t, gVar7.f320185u, 0, gVar7.f320182r, gVar7.f320175k);
        g gVar8 = this.f320164g;
        byte[] bArrI10 = c0Var.i(bArr6, bArrI8, bArrI9, f0Var.i(j16, gVar8.f320180p, gVar8.f320181q), this.f320164g.f320166b);
        byte[] bArrI11 = a0Var.i(bArr16);
        int i79 = i46 + 1 + 1;
        if (bArrD.length > 0) {
            bArrI = dVar.i(bArrD);
            i79++;
        } else {
            bArrI = bArr7;
        }
        byte[] bArr36 = bArr11;
        byte[] bArr37 = new byte[bArrI2.length + bArrI3.length + i66 + bArrI6.length + bArrI4.length + bArrI5.length + bArr35.length + bArrI10.length + bArrI.length + bArrI11.length + 0 + bArr36.length];
        System.arraycopy(bArrI2, 0, bArr37, 0, bArrI2.length);
        int length8 = bArrI2.length + 0;
        System.arraycopy(bArrI3, 0, bArr37, length8, bArrI3.length);
        int length9 = length8 + bArrI3.length;
        System.arraycopy(bArr12, 0, bArr37, length9, i66);
        int i86 = length9 + i66;
        System.arraycopy(bArrI6, 0, bArr37, i86, bArrI6.length);
        int length10 = i86 + bArrI6.length;
        System.arraycopy(bArrI4, 0, bArr37, length10, bArrI4.length);
        int length11 = length10 + bArrI4.length;
        System.arraycopy(bArrI5, 0, bArr37, length11, bArrI5.length);
        int length12 = length11 + bArrI5.length;
        System.arraycopy(bArr35, 0, bArr37, length12, bArr35.length);
        int length13 = length12 + bArr35.length;
        System.arraycopy(bArrI10, 0, bArr37, length13, bArrI10.length);
        int length14 = length13 + bArrI10.length;
        System.arraycopy(bArrI11, 0, bArr37, length14, bArrI11.length);
        int length15 = length14 + bArrI11.length;
        System.arraycopy(bArr8, 0, bArr37, length15, 0);
        int i87 = length15 + 0;
        System.arraycopy(bArrI, 0, bArr37, i87, bArrI.length);
        System.arraycopy(bArr36, 0, bArr37, i87 + bArrI.length, bArr36.length);
        d(TXLiteAVCode.WARNING_VIRTUAL_BACKGROUND_DEVICE_UNSURPORTED, this.f320162e, e.f320157h, j17, 0, 0, i39, 0, b(bArr37, this.f320163f, i79));
        int i88 = this.f320159b;
        byte[] bArr38 = new byte[i88];
        System.arraycopy(this.f320161d, 0, bArr38, 0, i88);
        return bArr38;
    }
}
