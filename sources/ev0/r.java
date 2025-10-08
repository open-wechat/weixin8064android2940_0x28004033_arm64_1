package ev0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes11.dex */
public final class r implements ThreadFactory {

    /* renamed from: d, reason: collision with root package name */
    public static final r f224117d = new r();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        m2.j("MicroMsg.NetSceneInit.dkInit", "tryBatchGetContact() new thread", null);
        return wd5.i.b("HighPriority-" + System.currentTimeMillis(), runnable, 10);
    }
}
