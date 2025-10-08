package hg3;

import wq4.yk;

/* loaded from: classes9.dex */
public final class w implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final yk f261514d;

    public w(yk serviceInfo) {
        kotlin.jvm.internal.o.g(serviceInfo, "serviceInfo");
        this.f261514d = serviceInfo;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f261514d.f415287g.hashCode();
    }

    @Override // c75.c
    public int h() {
        return this.f261514d.f415285e;
    }
}
