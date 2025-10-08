package ga2;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class g implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final z52.h f236965d;

    public g(z52.h giftInfo) {
        o.g(giftInfo, "giftInfo");
        this.f236965d = giftInfo;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f236965d.field_rewardProductId.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
