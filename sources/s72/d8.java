package s72;

import wq4.jp1;

/* loaded from: classes.dex */
public final class d8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.f1 f352892d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8(sf2.f1 f1Var) {
        super(0);
        this.f352892d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("feedId = ");
        sf2.f1 f1Var = this.f352892d;
        sb6.append(ah0.v.t(f1Var.getFeedObject().getFeedObject().getId()));
        sb6.append(", liveId = ");
        jp1 liveInfo = f1Var.getFeedObject().getFeedObject().getLiveInfo();
        sb6.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
        return sb6.toString();
    }
}
