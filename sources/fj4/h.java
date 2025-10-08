package fj4;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class h extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f229841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f229842e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f229843f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AtomicBoolean atomicBoolean, h0 h0Var, CountDownLatch countDownLatch) {
        super(1);
        this.f229841d = atomicBoolean;
        this.f229842e = h0Var;
        this.f229843f = countDownLatch;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        if (this.f229841d.compareAndSet(false, true)) {
            this.f229842e.f292782d = str;
            this.f229843f.countDown();
        }
        return f0.f319900a;
    }
}
