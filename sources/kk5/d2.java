package kk5;

import java.util.Map;

/* loaded from: classes14.dex */
public final class d2 extends f2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f291132c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f291133d;

    public d2(Map map, boolean z16) {
        this.f291132c = map;
        this.f291133d = z16;
    }

    @Override // kk5.q2
    public boolean a() {
        return this.f291133d;
    }

    @Override // kk5.q2
    public boolean e() {
        return this.f291132c.isEmpty();
    }

    @Override // kk5.f2
    public l2 g(c2 key) {
        kotlin.jvm.internal.o.g(key, "key");
        return (l2) this.f291132c.get(key);
    }
}
