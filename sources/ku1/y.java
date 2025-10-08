package ku1;

import android.os.MessageQueue;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class y implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public static final y f294143d = new y();

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        m2.j("MicroMsg.EmojiStoreV3HomeUI", "now try to activity the tools process", null);
        ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        return false;
    }
}
