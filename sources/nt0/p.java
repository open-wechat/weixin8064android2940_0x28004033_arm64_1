package nt0;

/* loaded from: classes7.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f314390d;

    public p(s sVar, com.tencent.mm.storage.i8 i8Var) {
        this.f314390d = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j7 j7Var = (j7) bv4.n0.c(j7.class);
        com.tencent.mm.storage.i8 i8Var = this.f314390d;
        int type = i8Var.getType();
        ((com.tencent.mm.pluginsdk.model.app.h0) j7Var).getClass();
        int iC = com.tencent.mm.pluginsdk.model.app.t0.c(type);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BigBallSysCmdMsgConsumer", "[deleteLocalFile] id:%s type:%s serverType:%s", Long.valueOf(i8Var.getMsgId()), Integer.valueOf(i8Var.getType()), Integer.valueOf(iC));
        if (iC == 3 || iC == 34 || iC == 49 || iC == 62 || iC == 268435505 || iC == 43 || iC == 44) {
            g9.e(i8Var, true);
        }
    }
}
