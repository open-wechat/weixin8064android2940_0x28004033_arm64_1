package com.tencent.wechat.aff.mm_foundation;

import a10.x;
import b10.a0;
import b10.u;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import wq4.tu2;
import wq4.uu2;

/* loaded from: classes8.dex */
class ZIDL_JhX8nIbfB extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public c f202956a;

    public byte[] ZIDL_A(byte[] bArr) {
        a0 a0Var;
        ((x) this.f202956a).getClass();
        HashMap map = u.f10891a;
        tu2 tu2Var = new tu2();
        if (bArr != null) {
            try {
                tu2Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        uu2 uu2Var = new uu2();
        String str = tu2Var.f411056d;
        if (!(str == null || str.length() == 0) && (a0Var = (a0) u.f10891a.get(tu2Var.f411056d)) != null) {
            byte[] bArrG = tu2Var.f411058f.g();
            String str2 = tu2Var.f411057e;
            com.tencent.mm.protobuf.f fVarC = a0Var.c(bArrG, str2 != null ? str2 : "");
            if (fVarC != null) {
                uu2Var.f411957d = new g(fVarC.toByteArray());
            }
        }
        byte[] byteArray = uu2Var.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.f202956a = (c) obj;
    }
}
