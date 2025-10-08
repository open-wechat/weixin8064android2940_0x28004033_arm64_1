package com.tencent.wechat.aff.mm_foundation;

import a10.u;
import a10.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;

/* loaded from: classes7.dex */
class ZIDL_JhX8INZsB extends ZidlBaseBridge implements a {

    /* renamed from: a, reason: collision with root package name */
    public b f202955a;

    private native void ZIDL_AX(long j16, long j17, long j18, long j19, byte[] bArr);

    @Override // com.tencent.wechat.aff.mm_foundation.a
    public void E(long j16, long j17, long j18, byte[] bArr) {
        ZIDL_AX(this.nativeHandler, j16, j17, j18, bArr);
    }

    public void ZIDL_AV(long j16, long j17, String str, byte[] bArr, boolean z16, long j18, long j19) {
        v vVar = (v) this.f202955a;
        l.d(vVar.f410a, p1.f293216c, null, new u(j16, j17, str, bArr, z16, j18, vVar, null), 2, null);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        b bVar = (b) obj;
        this.f202955a = bVar;
        v vVar = (v) bVar;
        vVar.getClass();
        m2.j("MicroMsg.FlutterEngineService", "setCallback: " + this, null);
        vVar.f411b = this;
    }
}
