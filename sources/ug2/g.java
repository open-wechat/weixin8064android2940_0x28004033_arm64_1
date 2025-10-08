package ug2;

import wq4.i91;
import wq4.z81;

/* loaded from: classes2.dex */
public final class g implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final i91 f372847d;

    /* renamed from: e, reason: collision with root package name */
    public final z81 f372848e;

    public g(i91 productGroup, z81 aggregationCard) {
        kotlin.jvm.internal.o.g(productGroup, "productGroup");
        kotlin.jvm.internal.o.g(aggregationCard, "aggregationCard");
        this.f372847d = productGroup;
        this.f372848e = aggregationCard;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
