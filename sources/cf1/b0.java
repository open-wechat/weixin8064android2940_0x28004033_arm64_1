package cf1;

import java.util.List;

/* loaded from: classes9.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f23305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x74.e f23306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f23307f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(List list, x74.e eVar, e0 e0Var) {
        super(0);
        this.f23305d = list;
        this.f23306e = eVar;
        this.f23307f = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        if1.h hVar = if1.h.f269747a;
        List list = this.f23305d;
        x74.e eVar = this.f23306e;
        e0.aa(this.f23307f, hVar.a(list, null, null, eVar), eVar.f421296b);
        return oh5.f0.f319900a;
    }
}
