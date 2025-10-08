package ax;

import com.tencent.mm.ipc.GetSimpleDnsResponse;
import di5.l;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f10193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f10194e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AtomicReference atomicReference, CountDownLatch countDownLatch) {
        super(1);
        this.f10193d = atomicReference;
        this.f10194e = countDownLatch;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        GetSimpleDnsResponse it = (GetSimpleDnsResponse) obj;
        o.g(it, "it");
        this.f10193d.set(it.f64324d.toArray(new String[0]));
        this.f10194e.countDown();
        return f0.f319900a;
    }
}
