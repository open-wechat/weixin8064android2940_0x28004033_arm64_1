package nd2;

import java.util.List;

/* loaded from: classes3.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f310128d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(List list) {
        super(0);
        this.f310128d = list;
    }

    @Override // di5.a
    public Object invoke() {
        ld2.j1 j1Var;
        StringBuilder sb6 = new StringBuilder("executeBatchMockCommand thread ");
        tb2.e eVar = tb2.e.f363001m;
        sb6.append(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444149g : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftMockUtil", sb6.toString(), null);
        tb2.e eVar2 = tb2.e.f363001m;
        if (eVar2 != null && (j1Var = ((zd2.v0) eVar2.a(zd2.v0.class)).f444149g) != null) {
            ((ld2.e1) j1Var).a(this.f310128d);
        }
        return oh5.f0.f319900a;
    }
}
