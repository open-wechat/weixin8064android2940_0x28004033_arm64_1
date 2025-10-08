package mr2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class s extends androidx.activity.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f306348a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(u uVar) {
        super(true);
        this.f306348a = uVar;
    }

    @Override // androidx.activity.g
    public void handleOnBackPressed() {
        m2.j("MicroMsg.MegaVideoFloatBallAnimationUIC", "handleOnBackPressed", null);
        u.F3(this.f306348a, true, false, false, null, 14, null);
    }
}
