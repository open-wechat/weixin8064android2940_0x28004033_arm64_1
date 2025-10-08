package sz2;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.mvvm.list.SelectContactMvvmList;

/* loaded from: classes.dex */
public final class v1 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f359999d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f360000e;

    public v1(y1 y1Var, MvvmList mvvmList) {
        this.f359999d = y1Var;
        this.f360000e = mvvmList;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((qb3.o) obj).f335231a == qb3.p.f335235f) {
            ((hl.i1) ((oh5.n) this.f359999d.f360009d).getValue()).l().setAlphabet((String[]) ((SelectContactMvvmList) this.f360000e).A.toArray(new String[0]));
        }
    }
}
