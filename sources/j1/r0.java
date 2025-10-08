package j1;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f275779d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(di5.a aVar) {
        super(3);
        this.f275779d = aVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        c4 rememberManager = (c4) obj3;
        kotlin.jvm.internal.o.g((e) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g((n4) obj2, "<anonymous parameter 1>");
        kotlin.jvm.internal.o.g(rememberManager, "rememberManager");
        di5.a effect = this.f275779d;
        kotlin.jvm.internal.o.g(effect, "effect");
        ((ArrayList) ((i1) rememberManager).f275637d).add(effect);
        return oh5.f0.f319900a;
    }
}
