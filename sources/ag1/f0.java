package ag1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes14.dex */
public class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final s f3009a;

    /* renamed from: b, reason: collision with root package name */
    public c0 f3010b = null;

    /* renamed from: c, reason: collision with root package name */
    public long f3011c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicInteger f3012d = new AtomicInteger(0);

    public f0(s sVar) {
        this.f3009a = sVar;
    }

    public boolean a() {
        AtomicInteger atomicInteger = this.f3012d;
        m2.j("MicroMsg.BackupPackAndSend.TagQueueSucker", "endCount:%d", Integer.valueOf(atomicInteger.get()));
        return atomicInteger.get() == 0;
    }
}
