package um;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.mvvm.list.SelectContactMvvmList;

/* loaded from: classes.dex */
public final class s implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f374215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f374216e;

    public s(a0 a0Var, MvvmList mvvmList) {
        this.f374215d = a0Var;
        this.f374216e = mvvmList;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((qb3.o) obj).f335231a == qb3.p.f335235f) {
            a0.K3(this.f374215d).l().setAlphabet((String[]) ((SelectContactMvvmList) this.f374216e).A.toArray(new String[0]));
        }
    }
}
