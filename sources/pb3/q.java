package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes4.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326473d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(MvvmList mvvmList) {
        super(0);
        this.f326473d = mvvmList;
    }

    @Override // di5.a
    public Object invoke() {
        return new p(this.f326473d);
    }
}
