package tl1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.fc5;

/* loaded from: classes4.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f365425d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar) {
        super(0);
        this.f365425d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        fc5 fc5Var = new fc5();
        byte[] bArr = this.f365425d.f365435a;
        if (bArr != null) {
            try {
                fc5Var.parseFrom(bArr);
            } catch (Throwable th6) {
                m2.n("MicroMsg.ReliableSync.SyncTask", th6, "parse ReliableSyncNotifyData err", new Object[0]);
            }
        }
        return fc5Var;
    }
}
