package h32;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class q extends pj0.r {

    /* renamed from: i, reason: collision with root package name */
    public final zk5.w f258815i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(zk5.w channel, di5.l task) {
        super(task, null, 2, null);
        kotlin.jvm.internal.o.g(channel, "channel");
        kotlin.jvm.internal.o.g(task, "task");
        this.f258815i = channel;
    }

    @Override // pj0.r
    public void e() {
        this.f258815i.b(null);
        m2.s("Finder.EnhanceStreamFetcher", "Task cancel", null);
    }
}
