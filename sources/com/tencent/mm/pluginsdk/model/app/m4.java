package com.tencent.mm.pluginsdk.model.app;

import nt0.kc;

/* loaded from: classes7.dex */
public class m4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n4 f178742d;

    public m4(n4 n4Var) {
        this.f178742d = n4Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        n4 n4Var = this.f178742d;
        p4 p4Var = n4Var.f178752b.f178759d;
        p4Var.f178786o = false;
        p4Var.f178780f.field_createTime = kc.a();
        o4 o4Var = n4Var.f178752b;
        o4Var.f178759d.f178780f.field_lastModifyTime = kc.e();
        p4 p4Var2 = o4Var.f178759d;
        d dVar = p4Var2.f178780f;
        dVar.field_offset = 0L;
        p4Var2.L(true);
        dVar.field_status = 101;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summersafecdn MM_ERR_GET_AESKEY_FAILED doScene again enableHitcheck[%b], ret[%b] new createtime:%d", Boolean.valueOf(o4Var.f178759d.f178786o), Boolean.valueOf(l5.aa().update(o4Var.f178759d.f178780f, new String[0])), Long.valueOf(o4Var.f178759d.f178780f.field_createTime));
        p4 p4Var3 = o4Var.f178759d;
        p4Var3.doScene(p4Var3.dispatcher(), o4Var.f178759d.f178779e);
    }
}
