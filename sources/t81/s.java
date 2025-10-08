package t81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f362320d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(u uVar) {
        super(1);
        this.f362320d = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u81.j it = (u81.j) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.VideoCast.AppBrandVideoCastHandler", "volume now:" + it.f371357a, null);
        j jVar = u.f362323l;
        u81.c1 c1VarB = this.f362320d.b();
        Object obj2 = it.f371357a;
        kotlin.jvm.internal.o.d(obj2);
        c1VarB.e(((Number) obj2).intValue() + 1);
        return oh5.f0.f319900a;
    }
}
