package com.tencent.mm.modelavatar;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.OutputStream;
import wq4.l73;
import wq4.nh5;

/* loaded from: classes11.dex */
public class t0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f66435d;

    /* renamed from: e, reason: collision with root package name */
    public final String f66436e;

    /* renamed from: f, reason: collision with root package name */
    public final String f66437f;

    /* renamed from: g, reason: collision with root package name */
    public final int f66438g;

    /* renamed from: h, reason: collision with root package name */
    public final int f66439h;

    /* renamed from: i, reason: collision with root package name */
    public OutputStream f66440i = null;

    /* renamed from: m, reason: collision with root package name */
    public String f66441m;

    /* renamed from: n, reason: collision with root package name */
    public String f66442n;

    public t0(String str) {
        this.f66436e = str;
        if (d3.E3(str)) {
            this.f66436e = d3.K4(str);
        }
        m2.j("MicroMsg.NetSceneGetHDHeadImg", "init Headimage in_username:" + str + " out_username" + this.f66436e, null);
        this.f66438g = 480;
        this.f66439h = 480;
        this.f66437f = "jpg";
    }

    public static void L(String str, String str2) {
        y yVarDa = b1.da();
        yVarDa.getClass();
        try {
            BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
            int i16 = optionsJ0.outWidth;
            int i17 = optionsJ0.outHeight;
            if (i17 < i16) {
                int i18 = (i16 * 156) / i17;
            } else {
                int i19 = (i17 * 156) / i16;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            options.inSampleSize = 1;
            yVarDa.r(str2, com.tencent.mm.sdk.platformtools.x.F(str, options), 156, 156, 1);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.AvatarStorage", "exception:%s", c4.c(e16));
        }
    }

    public final void K() throws IOException {
        try {
            OutputStream outputStream = this.f66440i;
            if (outputStream != null) {
                outputStream.flush();
                this.f66440i.close();
                this.f66440i = null;
            }
        } catch (IOException e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.NetSceneGetHDHeadImg", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() throws IOException {
        super.cancel();
        K();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r17, com.tencent.mm.modelbase.u0 r18) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelavatar.t0.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 158;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws IOException {
        boolean z16;
        int length;
        com.tencent.mm.protobuf.g gVar;
        l73 l73Var = (l73) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 != 4 && i18 != 0) {
            m2.e("MicroMsg.NetSceneGetHDHeadImg", "errType:" + i17 + " errCode:" + i18, null);
            this.f66435d.onSceneEnd(i17, i18, str, this);
            K();
            return;
        }
        if (i17 == 4 || i17 == 5) {
            this.f66435d.onSceneEnd(i17, i18, str, this);
            m2.e("MicroMsg.NetSceneGetHDHeadImg", "ErrType:" + i17, null);
            K();
            return;
        }
        int retCode = v0Var.getRespObj().getRetCode();
        if (retCode == -4 || retCode == -54 || retCode == -55) {
            m2.e("MicroMsg.NetSceneGetHDHeadImg", "retcode == " + retCode, null);
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            m2.e("MicroMsg.NetSceneGetHDHeadImg", "handleCertainError", null);
            this.f66435d.onSceneEnd(i17, i18, str, this);
            K();
            return;
        }
        nh5 nh5Var = l73Var.f403816g;
        if (nh5Var == null || (gVar = nh5Var.f405660f) == null) {
            length = -1;
        } else {
            byte[] bArr2 = gVar.f181696a;
            try {
                if (this.f66440i == null) {
                    this.f66440i = w6.L(this.f66442n, false);
                }
                this.f66440i.write(bArr2);
                length = bArr2.length;
            } catch (IOException e16) {
                boolean z17 = x8.f182599a;
                m2.e("MicroMsg.NetSceneGetHDHeadImg", "exception:%s", c4.c(e16));
            }
        }
        if (length < 0) {
            m2.e("MicroMsg.NetSceneGetHDHeadImg", "appendBuf fail", null);
            this.f66435d.onSceneEnd(i17, i18, str, this);
            K();
            return;
        }
        n0 n0VarGa = b1.ga();
        String str2 = this.f66436e;
        m0 m0VarE0 = n0VarGa.e0(str2);
        if (m0VarE0 == null) {
            m2.e("MicroMsg.NetSceneGetHDHeadImg", "info == null", null);
            this.f66435d.onSceneEnd(i17, i18, str, this);
            K();
            return;
        }
        m0VarE0.f66383f = l73Var.f403815f + length;
        m0VarE0.f66382e = l73Var.f403814e;
        n0VarGa.f66395d.e("hdheadimginfo", m0VarE0.a(), "username=?", new String[]{str2});
        if (m0VarE0.f66383f >= m0VarE0.f66382e) {
            w6.x(this.f66442n, this.f66441m);
            L(this.f66441m, str2);
            K();
            this.f66435d.onSceneEnd(i17, i18, str, this);
            return;
        }
        m2.j("MicroMsg.NetSceneGetHDHeadImg", "%d doScene again info[%s %d %d]", Integer.valueOf(hashCode()), str2, Integer.valueOf(m0VarE0.f66383f), Integer.valueOf(m0VarE0.f66382e));
        if (doScene(dispatcher(), this.f66435d) < 0) {
            this.f66435d.onSceneEnd(3, -1, "", this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 10;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        String str = this.f66436e;
        return (str == null || str.length() == 0) ? p1.EFailed : p1.EOk;
    }
}
