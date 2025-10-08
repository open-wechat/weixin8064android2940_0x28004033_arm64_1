package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f180287d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x1 f180288e;

    public w1(x1 x1Var, String str) {
        this.f180288e = x1Var;
        this.f180287d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f180287d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "onTxtMsgSend, msg is null or nil? %s.", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(str)));
        x1 x1Var = this.f180288e;
        if (x1Var.f180321a.Q == null || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        x1Var.f180321a.Q.d(str);
    }
}
