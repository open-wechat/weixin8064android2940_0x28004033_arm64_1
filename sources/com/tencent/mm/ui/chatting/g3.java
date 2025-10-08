package com.tencent.mm.ui.chatting;

import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class g3 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ String f188548d;

    /* renamed from: e */
    public final /* synthetic */ String f188549e;

    /* renamed from: f */
    public final /* synthetic */ int f188550f;

    /* renamed from: g */
    public final /* synthetic */ int f188551g;

    /* renamed from: h */
    public final /* synthetic */ String f188552h;

    /* renamed from: i */
    public final /* synthetic */ String f188553i;

    /* renamed from: m */
    public final /* synthetic */ String f188554m;

    /* renamed from: n */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188555n;

    /* renamed from: o */
    public final /* synthetic */ int f188556o;

    /* renamed from: p */
    public final /* synthetic */ aw0.t2 f188557p;

    public g3(String str, String str2, int i16, int i17, String str3, String str4, String str5, com.tencent.mm.storage.i8 i8Var, int i18, aw0.t2 t2Var) {
        this.f188548d = str;
        this.f188549e = str2;
        this.f188550f = i16;
        this.f188551g = i17;
        this.f188552h = str3;
        this.f188553i = str4;
        this.f188554m = str5;
        this.f188555n = i8Var;
        this.f188556o = i18;
        this.f188557p = t2Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        if (gVar != null) {
            boolean z17 = gVar.field_exist_whencheck;
            com.tencent.mm.storage.i8 i8Var = this.f188555n;
            String str2 = this.f188552h;
            if (z17) {
                String str3 = this.f188548d;
                gVar.field_fileId = str3;
                String str4 = this.f188549e;
                gVar.field_aesKey = str4;
                int i17 = this.f188550f;
                gVar.field_thumbimgLength = i17;
                int i18 = this.f188551g;
                gVar.field_fileLength = i18;
                gVar.field_toUser = str2;
                gVar.field_filemd5 = this.f188553i;
                gVar.field_mp4identifymd5 = this.f188554m;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingEditModeLogic", "support second!! sceneResult: %s", gVar);
                rj.l lVar = aw0.u2.f10015c;
                String strA = aw0.a3.a(str2);
                com.tencent.mm.vfs.w6.c(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8Var, i8Var.I0(), false), ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, strA, true));
                String str5 = ((("<msg><videomsg aeskey=\"" + str4 + "\" cdnthumbaeskey=\"" + str4 + "\" cdnvideourl=\"" + str3 + "\" ") + "cdnthumburl=\"" + str3 + "\" ") + "length=\"" + i18 + "\" ") + "cdnthumblength=\"" + i17 + "\"/></msg>";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingEditModeLogic", "cdn callback new build cdnInfo:%s", str5);
                int i19 = this.f188556o;
                String str6 = this.f188552h;
                g73.a aVarA = p53.k1.a(i8Var);
                aw0.t2 t2Var = this.f188557p;
                aw0.b3.r(strA, i19, str6, str5, 43, aVarA, t2Var.Q, t2Var.R, this.f188551g);
                com.tencent.mm.modelimage.n2 n2VarJ = com.tencent.mm.modelimage.n2.j();
                n2VarJ.f66998o = strA;
                n2VarJ.f66999p = 0;
                n2VarJ.f67000q = gVar;
                n2VarJ.f67001r = new f3(this, strA);
                n2VarJ.f216438i = 4;
                n2VarJ.a().a();
            } else {
                rg0.j1.e().j(new h3(i8Var, str2));
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
