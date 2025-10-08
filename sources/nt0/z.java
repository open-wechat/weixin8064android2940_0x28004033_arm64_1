package nt0;

/* loaded from: classes3.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f314558d;

    public z(a0 a0Var, com.tencent.mm.storage.i8 i8Var) {
        this.f314558d = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.i8 i8Var = this.f314558d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizChatSysCmdMsgConsumerHandleRevokeMsg", "[deleteLocalFile] id:%s type:%s", Long.valueOf(i8Var.getMsgId()), Integer.valueOf(i8Var.getType()));
        int type = i8Var.getType();
        if (type == 3 || type == 34 || type == 49 || type == 62 || type == 268435505 || type == 43 || type == 44) {
            g9.e(i8Var, true);
        }
    }
}
