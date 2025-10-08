package com.tencent.mm.pluginsdk.model.app;

/* loaded from: classes7.dex */
public class i4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j4 f178696d;

    public i4(j4 j4Var) {
        this.f178696d = j4Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summerbig doScene again", null);
        j4 j4Var = this.f178696d;
        p4 p4Var = j4Var.f178703b.f178759d;
        p4Var.doScene(p4Var.dispatcher(), j4Var.f178703b.f178759d.f178779e);
    }
}
