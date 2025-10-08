package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.event.pending.UIPendingEventNotifier;

/* loaded from: classes4.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326477d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(MvvmList mvvmList) {
        super(0);
        this.f326477d = mvvmList;
    }

    @Override // di5.a
    public Object invoke() {
        MvvmList mvvmList = this.f326477d;
        return new UIPendingEventNotifier(mvvmList.f143244t, (p) ((oh5.n) mvvmList.f143248x).getValue(), mvvmList.f143233f);
    }
}
