package com.tencent.mm.plugin.voipmp.platform;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class f0 extends ZidlBaseCaller {

    /* renamed from: b */
    public static final f0 f167272b = new f0();

    /* renamed from: a */
    public final ZIDL_r9_sVJknK f167273a;

    public f0() {
        ZIDL_r9_sVJknK zIDL_r9_sVJknK = new ZIDL_r9_sVJknK();
        this.f167273a = zIDL_r9_sVJknK;
        this.zidlCreateName = "voipmp.VoipmpCoreSdkService@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_voipmp", "aff_biz");
        zIDL_r9_sVJknK.ZIDL_r9_sVJknC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public int A(ByteBuffer byteBuffer, int i16, int i17, int i18, int i19) {
        return this.f167273a.ZIDL_NC(this.nativeHandler, byteBuffer, i16, i17, i18, i19);
    }

    public int B(ByteBuffer byteBuffer, int i16, int i17, int i18, int i19, int i26) {
        return this.f167273a.ZIDL_OC(this.nativeHandler, byteBuffer, i16, i17, i18, i19, i26);
    }

    public int C(int i16, ByteBuffer byteBuffer, int i17) {
        return this.f167273a.ZIDL_HC(this.nativeHandler, i16, byteBuffer, i17);
    }

    public void D() {
        this.f167273a.ZIDL_D(this.nativeHandler);
    }

    public void E(long j16, de4.z zVar, e0 e0Var) {
        this.f167273a.ZIDL_ACV(this.nativeHandler, e0Var, j16, zVar.toByteArrayOrNull());
    }

    public void a(j jVar, String str, m mVar) {
        this.f167273a.ZIDL_BV(this.nativeHandler, mVar, ZidlUtil.javaObjToJni2(jVar), str);
    }

    public void b(h0 h0Var, String str, n nVar) {
        this.f167273a.ZIDL_AV(this.nativeHandler, nVar, ZidlUtil.javaObjToJni2(h0Var), str);
    }

    public void c(String str, String str2, long j16, o oVar) {
        this.f167273a.ZIDL_YBV(this.nativeHandler, oVar, str, str2, j16);
    }

    public void d(boolean z16, boolean z17, p pVar) {
        this.f167273a.ZIDL_GBV(this.nativeHandler, pVar, z16, z17);
    }

    public void e(ArrayList arrayList, q qVar) {
        this.f167273a.ZIDL_JBV(this.nativeHandler, qVar, ZidlUtil.stringListToArray(arrayList));
    }

    public void f(boolean z16, r rVar) {
        this.f167273a.ZIDL_FBV(this.nativeHandler, rVar, z16);
    }

    public boolean g() {
        return this.f167273a.ZIDL_GC(this.nativeHandler);
    }

    public void h(String str, ArrayList arrayList, boolean z16, String str2, long j16, boolean z17, s sVar) {
        this.f167273a.ZIDL_VBV(this.nativeHandler, sVar, str, ZidlUtil.stringListToArray(arrayList), z16, str2, j16, z17);
    }

    public int i(ByteBuffer byteBuffer, int i16) {
        return this.f167273a.ZIDL_LC(this.nativeHandler, byteBuffer, i16);
    }

    public void j() {
        this.f167273a.ZIDL_FC(this.nativeHandler);
    }

    public void k(de4.a0 a0Var, t tVar) {
        this.f167273a.ZIDL_MV(this.nativeHandler, tVar, a0Var.toByteArrayOrNull());
    }

    public void l() {
        this.f167273a.ZIDL_C(this.nativeHandler);
    }

    public boolean m() {
        return this.f167273a.ZIDL_LD(this.nativeHandler);
    }

    public boolean n() {
        return this.f167273a.ZIDL_MD(this.nativeHandler);
    }

    public void o(boolean z16, boolean z17, u uVar) {
        this.f167273a.ZIDL_OBV(this.nativeHandler, uVar, z16, z17);
    }

    public void p(de4.e eVar, v vVar) {
        this.f167273a.ZIDL_QBV(this.nativeHandler, vVar, eVar.toByteArrayOrNull());
    }

    public void q(de4.e eVar, w wVar) {
        this.f167273a.ZIDL_RBV(this.nativeHandler, wVar, eVar.toByteArrayOrNull());
    }

    public void r(de4.e eVar, x xVar) {
        this.f167273a.ZIDL_PBV(this.nativeHandler, xVar, eVar.toByteArrayOrNull());
    }

    public void s(de4.b0 b0Var, byte[] bArr, y yVar) {
        this.f167273a.ZIDL_JCV(this.nativeHandler, yVar, b0Var.f210634d, bArr);
    }

    public void t(z zVar) {
        this.f167273a.ZIDL_CCV(this.nativeHandler, zVar);
    }

    public void u(boolean z16, a0 a0Var) {
        this.f167273a.ZIDL_MBV(this.nativeHandler, a0Var, z16);
    }

    public void v(boolean z16, b0 b0Var) {
        this.f167273a.ZIDL_DCV(this.nativeHandler, b0Var, z16);
    }

    public void w(de4.y yVar, c0 c0Var) {
        this.f167273a.ZIDL_BCV(this.nativeHandler, c0Var, yVar.f210790d);
    }

    public void x(String str, String str2, long j16, String str3, de4.b bVar, d0 d0Var) {
        this.f167273a.ZIDL_WBV(this.nativeHandler, d0Var, str, str2, j16, str3, bVar.f210625d);
    }

    public int y(ByteBuffer byteBuffer, int i16) {
        return this.f167273a.ZIDL_KC(this.nativeHandler, byteBuffer, i16);
    }

    public int z(ByteBuffer byteBuffer, int i16, int i17) {
        return this.f167273a.ZIDL_IC(this.nativeHandler, byteBuffer, i16, i17);
    }
}
