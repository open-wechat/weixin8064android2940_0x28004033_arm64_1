package e35;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.mvvm.list.SelectContactMvvmList;
import hl.i1;

/* loaded from: classes.dex */
public final class v implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f218349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f218350e;

    public v(z zVar, MvvmList mvvmList) {
        this.f218349d = zVar;
        this.f218350e = mvvmList;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((qb3.o) obj).f335231a == qb3.p.f335235f) {
            ((i1) ((oh5.n) this.f218349d.f218356e).getValue()).l().setAlphabet((String[]) ((SelectContactMvvmList) this.f218350e).A.toArray(new String[0]));
        }
    }
}
