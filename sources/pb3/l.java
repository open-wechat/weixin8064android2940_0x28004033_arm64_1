package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes4.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(MvvmList mvvmList) {
        super(0);
        this.f326446d = mvvmList;
    }

    @Override // di5.a
    public Object invoke() {
        MvvmList mvvmList = this.f326446d;
        androidx.lifecycle.n nVar = mvvmList.b().f7280c;
        androidx.lifecycle.n nVar2 = androidx.lifecycle.n.CREATED;
        if (nVar.compareTo(nVar2) < 0) {
            mvvmList.b().i(nVar2);
        }
        return oh5.f0.f319900a;
    }
}
