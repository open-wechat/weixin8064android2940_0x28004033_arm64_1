package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes4.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326492d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(MvvmList mvvmList) {
        super(0);
        this.f326492d = mvvmList;
    }

    @Override // di5.a
    public Object invoke() {
        this.f326492d.b().i(androidx.lifecycle.n.DESTROYED);
        return oh5.f0.f319900a;
    }
}
