package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class k2 implements c63.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i2 f166659a;

    public k2(i2 i2Var) {
        this.f166659a = i2Var;
    }

    @Override // c63.e
    public void a(int i16, int i17) {
        int iHandleCommand;
        if (i17 == 3 && i16 == 1 && (iHandleCommand = this.f166659a.f166574a.f166394a.f166478x.handleCommand(2, null, 0)) < 0) {
            nd4.d0.b("MicroMsg.Voip.VoipService", "v2protocal handlecommand failed ret:" + iHandleCommand);
        }
    }
}
