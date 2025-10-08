package com.tencent.wechat.aff.star;

import bv4.n0;
import com.tencent.mm.plugin.multitask.j1;
import com.tencent.mm.plugin.multitask.k0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.dw;
import java.util.ArrayList;

/* loaded from: classes9.dex */
class ZIDL_dZKgH7aUoB extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public h f202964a;

    public boolean ZIDL_A(byte[][] bArr) {
        h hVar = this.f202964a;
        ArrayList arrayListMmpbListUnSerializeFromBasic = ZidlUtil.mmpbListUnSerializeFromBasic(dw.f239420g, bArr);
        ((a93.a) hVar).getClass();
        int i16 = k0.A0;
        int i17 = l0.B0;
        k0 k0Var = ((p1) ((l0) n0.c(l0.class))).da() ? (k0) n0.c(k0.class) : null;
        ft4.f fVarDa = k0Var != null ? ((j1) k0Var).da() : null;
        if (fVarDa == null) {
            return false;
        }
        fVarDa.v(new a93.d(arrayListMmpbListUnSerializeFromBasic));
        return false;
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.f202964a = (h) obj;
    }
}
