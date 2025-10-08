package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes4.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326481d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(MvvmList mvvmList) {
        super(0);
        this.f326481d = mvvmList;
    }

    @Override // di5.a
    public Object invoke() {
        return new androidx.lifecycle.b0(this.f326481d);
    }
}
