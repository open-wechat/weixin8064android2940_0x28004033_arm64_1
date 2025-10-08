package t32;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f360483d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(r1 r1Var) {
        super(0);
        this.f360483d = r1Var;
    }

    @Override // di5.a
    public Object invoke() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f360483d.h(concurrentHashMap);
        return concurrentHashMap;
    }
}
