package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import nt0.kc;

/* loaded from: classes7.dex */
public class f4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f178661d;

    public f4(g4 g4Var) {
        this.f178661d = g4Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        g4 g4Var = this.f178661d;
        p4 p4Var = g4Var.f178677a;
        p4Var.f178786o = false;
        d dVar = p4Var.f178780f;
        boolean z16 = x8.f182599a;
        dVar.field_createTime = System.currentTimeMillis();
        g4Var.f178677a.f178780f.field_lastModifyTime = kc.e();
        d dVar2 = g4Var.f178677a.f178780f;
        dVar2.field_offset = 0L;
        StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = ");
        sb6.append(true);
        sb6.append(", stack = ");
        boolean z17 = x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
        dVar2.field_status = 101;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summersafecdn MM_ERR_GET_AESKEY_FAILED doScene again enableHitcheck[%b], ret[%b] new createtime:%d", Boolean.valueOf(g4Var.f178677a.f178786o), Boolean.valueOf(l5.aa().update(g4Var.f178677a.f178780f, new String[0])), Long.valueOf(g4Var.f178677a.f178780f.field_createTime));
        p4 p4Var2 = g4Var.f178677a;
        p4Var2.doScene(p4Var2.dispatcher(), g4Var.f178677a.f178779e);
    }
}
