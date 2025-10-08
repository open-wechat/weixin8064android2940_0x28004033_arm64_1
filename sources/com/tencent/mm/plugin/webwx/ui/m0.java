package com.tencent.mm.plugin.webwx.ui;

import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.UpdateExtDeviceEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import dv0.y1;
import vr.v1;

/* loaded from: classes6.dex */
public class m0 implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f177855d;

    public m0(n0 n0Var) {
        this.f177855d = n0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.setHasCallbackToQueue(true);
        em.k kVar = (em.k) bv4.n0.c(em.k.class);
        n0 n0Var = this.f177855d;
        m2.j("MicroMsg.WebWxPopUnlockUI", "onSceneEnd() called with handleErrMsg:%s errType = [" + i16 + "], errCode = [" + i17 + "], errMsg = [" + str + "], scene = [" + n1Var + "]", Boolean.valueOf(((em.a) kVar).Ca(n0Var.f177860g, i16, i17, str)));
        ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).getClass();
        y1.aa().h(1);
        m2.j("MicroMsg.WebWxPopUnlockUI", "trigger netSceneSync notify", null);
        n0Var.f177860g.finish();
        new UpdateExtDeviceEvent().e();
    }
}
