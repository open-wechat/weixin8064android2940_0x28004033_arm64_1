package qd2;

import wq4.k91;

/* loaded from: classes.dex */
public final class e implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final k91 f335574d;

    public e(k91 aliasInfo) {
        kotlin.jvm.internal.o.g(aliasInfo, "aliasInfo");
        this.f335574d = aliasInfo;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f335574d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
