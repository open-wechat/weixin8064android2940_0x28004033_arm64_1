package com.tencent.wechat.aff.iam_scan;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl2.ZidlObjHolder2;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicLong;
import rd5.t0;

/* loaded from: classes13.dex */
class ZIDL_hY0gdKVCK {
    static {
        new AtomicLong(0L);
    }

    private void ZIDL_BX(Object obj, int i16) {
        gc5.j jVar = (gc5.j) ((v) obj);
        jVar.getClass();
        m2.j("MicroMsg.AffScanDecodeQueue", "doInitQBar callback ret: " + i16 + ", cost: " + (System.currentTimeMillis() - jVar.f237386a), null);
        ((t0) t0.f344539d).B(new gc5.i(i16, jVar.f237386a, jVar.f237387b));
    }

    private void ZIDL_GX(Object obj, byte[] bArr) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_HX(Object obj, byte[] bArr, boolean z16, boolean z17, byte[] bArr2) {
        n nVar = (n) ZidlUtil.mmpbUnSerialize(n.f202883r, bArr);
        o oVar = (o) ZidlUtil.mmpbUnSerialize(o.f202895f, bArr2);
        gc5.g gVar = (gc5.g) ((u) obj);
        gVar.getClass();
        StringBuilder sb6 = new StringBuilder("addDecodeTask complete bufferKey:");
        sb6.append(nVar != null ? Long.valueOf(nVar.f202884d) : null);
        sb6.append(", added: ");
        sb6.append(z16);
        sb6.append(", cached: ");
        sb6.append(z17);
        sb6.append(", cost: ");
        sb6.append(System.currentTimeMillis() - gVar.f237344a);
        sb6.append(", scanFrameNum: ");
        gc5.v vVar = gVar.f237345b;
        sb6.append(vVar.f237440a);
        m2.j("MicroMsg.AffScanDecodeQueue", sb6.toString(), null);
        if (z16) {
            zs4.b.g(new gc5.d(vVar));
        }
        gc5.v vVar2 = gVar.f237345b;
        vVar2.h(new gc5.f(z16, oVar, vVar2, gVar.f237346c, gVar.f237347d, gVar.f237348e, gVar.f237349f, z17, gVar.f237350g, gVar.f237351h));
    }

    public native void ZIDL_A(long j16, byte[] bArr);

    public native void ZIDL_BV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_C(long j16);

    public native void ZIDL_D(long j16, byte[] bArr, ZidlObjHolder2 zidlObjHolder2);

    public native void ZIDL_E(long j16, byte[] bArr);

    public native void ZIDL_F(long j16, byte[] bArr);

    public native void ZIDL_GV(long j16, Object obj, ByteBuffer byteBuffer, int i16, int i17, int i18, int i19, int i26, byte[] bArr);

    public native void ZIDL_HV(long j16, Object obj, ByteBuffer byteBuffer, byte[] bArr);

    public native void ZIDL_I(long j16, String str, int i16);

    public native void ZIDL_J(long j16, boolean z16, int i16);

    public native void ZIDL_hY0gdKVCC(Object obj, String str, String str2);
}
