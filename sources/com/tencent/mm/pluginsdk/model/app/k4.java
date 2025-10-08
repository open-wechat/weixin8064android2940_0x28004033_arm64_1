package com.tencent.mm.pluginsdk.model.app;

import nt0.kc;

/* loaded from: classes7.dex */
public class k4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l4 f178723d;

    public k4(l4 l4Var) {
        this.f178723d = l4Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        l4 l4Var = this.f178723d;
        p4 p4Var = l4Var.f178735a.f178752b.f178759d;
        p4Var.f178786o = false;
        p4Var.f178780f.field_createTime = kc.a();
        n4 n4Var = l4Var.f178735a;
        n4Var.f178752b.f178759d.f178780f.field_lastModifyTime = kc.e();
        p4 p4Var2 = n4Var.f178752b.f178759d;
        d dVar = p4Var2.f178780f;
        dVar.field_offset = 0L;
        p4Var2.L(true);
        dVar.field_status = 101;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summersafecdn big file MM_ERR_GET_AESKEY_FAILED doScene again enableHitcheck[%b], ret[%b] new createtime:%d", Boolean.valueOf(n4Var.f178752b.f178759d.f178786o), Boolean.valueOf(l5.aa().update(n4Var.f178752b.f178759d.f178780f, new String[0])), Long.valueOf(n4Var.f178752b.f178759d.f178780f.field_createTime));
        p4 p4Var3 = n4Var.f178752b.f178759d;
        p4Var3.doScene(p4Var3.dispatcher(), n4Var.f178752b.f178759d.f178779e);
    }
}
