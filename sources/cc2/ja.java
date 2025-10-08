package cc2;

import com.tencent.mm.autogen.events.FinderLiveUninterestedEvent;
import dl.ec;

/* loaded from: classes2.dex */
public final class ja extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22367d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(p8 p8Var) {
        super(0);
        this.f22367d = p8Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveUninterestedEvent finderLiveUninterestedEvent = new FinderLiveUninterestedEvent();
        long j16 = ((zd2.x0) this.f22367d.c(zd2.x0.class)).f444313m;
        ec ecVar = finderLiveUninterestedEvent.f51646g;
        ecVar.f212696a = j16;
        ecVar.f212697b = true;
        finderLiveUninterestedEvent.e();
        return oh5.f0.f319900a;
    }
}
