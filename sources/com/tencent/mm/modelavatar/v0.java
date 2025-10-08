package com.tencent.mm.modelavatar;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.lang.ref.WeakReference;
import nt0.w1;
import rg0.j1;
import wq4.ah6;
import wq4.bh6;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes9.dex */
public class v0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f66445d;

    /* renamed from: e, reason: collision with root package name */
    public final String f66446e;

    /* renamed from: f, reason: collision with root package name */
    public final String f66447f;

    /* renamed from: g, reason: collision with root package name */
    public final String f66448g;

    /* renamed from: h, reason: collision with root package name */
    public final int f66449h;

    /* renamed from: i, reason: collision with root package name */
    public final String f66450i;

    /* renamed from: m, reason: collision with root package name */
    public int f66451m;

    /* renamed from: n, reason: collision with root package name */
    public int f66452n;

    /* renamed from: o, reason: collision with root package name */
    public String f66453o;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.network.s f66455q;

    /* renamed from: p, reason: collision with root package name */
    public boolean f66454p = false;

    /* renamed from: r, reason: collision with root package name */
    public final hu0.m0 f66456r = new u0(this);

    /* renamed from: s, reason: collision with root package name */
    public Boolean f66457s = null;

    /* JADX WARN: Removed duplicated region for block: B:100:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0381 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public v0(int r18, java.lang.String r19, java.lang.String r20, boolean r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 901
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelavatar.v0.<init>(int, java.lang.String, java.lang.String, boolean):void");
    }

    public static void K(String str) {
        try {
            ExifInterface exifInterface = new ExifInterface(str);
            exifInterface.setAttribute(ExifInterface.TAG_GPS_LONGITUDE, null);
            exifInterface.setAttribute(ExifInterface.TAG_GPS_LATITUDE, null);
            exifInterface.setAttribute(ExifInterface.TAG_GPS_LONGITUDE_REF, null);
            exifInterface.setAttribute(ExifInterface.TAG_GPS_LATITUDE_REF, null);
            exifInterface.setAttribute(ExifInterface.TAG_GPS_DEST_LONGITUDE, null);
            exifInterface.setAttribute(ExifInterface.TAG_GPS_DEST_LONGITUDE_REF, null);
            exifInterface.saveAttributes();
        } catch (IOException unused) {
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        super.cancel();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        boolean zBooleanValue;
        boolean z16;
        this.f66445d = u0Var;
        this.f66455q = sVar;
        String str = this.f66446e;
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.NetSceneUploadHDHeadImg", "imgPath is null or length = 0", null);
            return -1;
        }
        if (!w6.k(str)) {
            m2.e("MicroMsg.NetSceneUploadHDHeadImg", "The img does not exist, imgPath = " + str, null);
            return -1;
        }
        if (this.f66451m == 0) {
            this.f66451m = (int) w6.l(str);
        }
        m2.j("MicroMsg.NetSceneUploadHDHeadImg", "head total len:%s", Integer.valueOf(this.f66451m));
        Boolean bool = this.f66457s;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("CdnUploadHeadImgSwitch", 0);
            m2.j("MicroMsg.NetSceneUploadHDHeadImg", "DynamicConfig value %s", Integer.valueOf(iB));
            Boolean boolValueOf = Boolean.valueOf(iB == 1);
            this.f66457s = boolValueOf;
            zBooleanValue = boolValueOf.booleanValue();
        }
        String str2 = this.f66448g;
        if (zBooleanValue) {
            if (this.f66454p) {
                m2.s("MicroMsg.NetSceneUploadHDHeadImg", "hasTryCdnUpload", null);
            } else {
                this.f66454p = true;
                dm.l lVar = new dm.l();
                lVar.f214947d = "task_NetSceneUploadHead";
                String str3 = "uploadhead_" + str2;
                lVar.field_mediaId = str3;
                lVar.field_fullpath = str;
                lVar.field_thumbpath = "";
                lVar.field_fileType = 20301;
                lVar.field_talker = "";
                lVar.field_priority = 2;
                lVar.field_needStorage = true;
                lVar.field_isStreamMedia = false;
                lVar.field_appType = 220;
                lVar.field_bzScene = 1;
                m2.j("MicroMsg.NetSceneUploadHDHeadImg", "start cdn upload task mediaId:%s, fullpath:%s", str3, str);
                if (((wv.f) ((xv.x) bv4.n0.c(xv.x.class))).sa(lVar, new WeakReference(this.f66456r)) == null) {
                    m2.e("MicroMsg.NetSceneUploadHDHeadImg", "cdntra addSendTask failed. imgHash:%s", str2);
                } else {
                    z16 = true;
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        if (z16) {
            return 0;
        }
        byte[] bArrO = w6.O(str, this.f66452n, Math.min(this.f66451m - this.f66452n, 8192));
        if (bArrO == null) {
            m2.e("MicroMsg.NetSceneUploadHDHeadImg", "readFromFile error", null);
            return -1;
        }
        m2.j("MicroMsg.NetSceneUploadHDHeadImg", "doScene uploadLen:%d, total: %d", Integer.valueOf(bArrO.length), Integer.valueOf(this.f66451m));
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66574a = new ah6();
        lVar2.f66575b = new bh6();
        lVar2.f66576c = "/cgi-bin/micromsg-bin/uploadhdheadimg";
        lVar2.f66577d = 157;
        lVar2.f66578e = 46;
        lVar2.f66579f = 1000000046;
        com.tencent.mm.modelbase.o oVarA = lVar2.a();
        ah6 ah6Var = (ah6) oVarA.f66620a.f66594a;
        ah6Var.f394798d = this.f66451m;
        ah6Var.f394799e = this.f66452n;
        ah6Var.f394800f = this.f66449h;
        ah6Var.f394802h = str2;
        ah6Var.f394803i = this.f66450i;
        ah6Var.f394806o = w6.q(str);
        if (x8.K0(this.f66453o)) {
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrO);
            ah6Var.f394801g = nh5Var;
            ah6Var.f394807p = 0;
        } else {
            ah6Var.f394801g = new nh5();
            ah6Var.f394805n = this.f66453o;
            ah6Var.f394807p = 1;
        }
        try {
            hs6 hs6Var = new hs6();
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(xc3.r.INSTANCE.l());
            hs6Var.f401007f = nh5Var2;
            nh5 nh5Var3 = new nh5();
            nh5Var3.d(hs6Var.toByteArray());
            ah6Var.f394804m = nh5Var3;
        } catch (Throwable unused) {
        }
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 157;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        boolean z16;
        String str2 = this.f66447f;
        bh6 bh6Var = (bh6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 != 4 && i18 != 0) {
            m2.e("MicroMsg.NetSceneUploadHDHeadImg", "errType:" + i17 + " errCode:" + i18, null);
            this.f66445d.onSceneEnd(i17, i18, str, this);
            return;
        }
        if (i17 == 4 || i17 == 5) {
            this.f66445d.onSceneEnd(i17, i18, str, this);
            m2.e("MicroMsg.NetSceneUploadHDHeadImg", "ErrType:" + i17, null);
            return;
        }
        int retCode = v0Var.getRespObj().getRetCode();
        if (retCode == -4) {
            m2.e("MicroMsg.NetSceneUploadHDHeadImg", "retcode == %d", Integer.valueOf(retCode));
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            m2.e("MicroMsg.NetSceneUploadHDHeadImg", "handleCertainError", null);
            this.f66445d.onSceneEnd(i17, i18, str, this);
            return;
        }
        int i19 = bh6Var.f395571e;
        this.f66452n = i19;
        if (i19 < this.f66451m && x8.K0(bh6Var.f395573g)) {
            if (doScene(dispatcher(), this.f66445d) < 0) {
                m2.e("MicroMsg.NetSceneUploadHDHeadImg", "doScene again failed", null);
                this.f66445d.onSceneEnd(3, -1, "", this);
                return;
            }
            return;
        }
        try {
            w6.x(this.f66446e, str2);
            m2.j("MicroMsg.NetSceneUploadHDHeadImg", "destPath:" + w6.l(str2) + ":" + str2, null);
            j1.u().d().w(12297, bh6Var.f395572f);
            b1.da().q(this.f66450i, com.tencent.mm.sdk.platformtools.x.d0(str2));
            String strS = w1.s();
            if (!x8.K0(strS)) {
                q0 q0Var = new q0();
                q0Var.f66410a = strS;
                q0Var.f66415f = 1;
                q0Var.f66411b = 3;
                q0Var.f66418i = 34;
                b1.ma().x0(q0Var);
            }
            this.f66445d.onSceneEnd(i17, i18, str, this);
        } catch (Exception e16) {
            m2.e("MicroMsg.NetSceneUploadHDHeadImg", "rename temp file failed :" + e16.getMessage(), null);
            this.f66445d.onSceneEnd(3, -1, "", this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 200;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        String str = this.f66446e;
        return (str == null || str.length() == 0) ? p1.EFailed : p1.EOk;
    }
}
