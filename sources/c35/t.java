package c35;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.mvvm.list.SelectContactMvvmList;
import hl.i1;

/* loaded from: classes.dex */
public final class t implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f19441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f19442e;

    public t(z zVar, MvvmList mvvmList) {
        this.f19441d = zVar;
        this.f19442e = mvvmList;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((qb3.o) obj).f335231a == qb3.p.f335235f) {
            ((i1) ((oh5.n) this.f19441d.f19458e).getValue()).l().setAlphabet((String[]) ((SelectContactMvvmList) this.f19442e).A.toArray(new String[0]));
        }
    }
}
