package j1;

import java.util.Set;

/* loaded from: classes11.dex */
public final class z4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk5.w f275905d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(zk5.w wVar) {
        super(2);
        this.f275905d = wVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Set changed = (Set) obj;
        kotlin.jvm.internal.o.g(changed, "changed");
        kotlin.jvm.internal.o.g((t1.m) obj2, "<anonymous parameter 1>");
        this.f275905d.g(changed);
        return oh5.f0.f319900a;
    }
}
