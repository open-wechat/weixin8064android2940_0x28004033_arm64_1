package km3;

import androidx.lifecycle.k0;
import com.tencent.mm.ui.base.AlphabetScrollBar;

/* loaded from: classes.dex */
public final class h implements k0 {

    /* renamed from: d */
    public final /* synthetic */ n f291494d;

    public h(n nVar) {
        this.f291494d = nVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        n nVar;
        AlphabetScrollBar alphabetScrollBar;
        if (((qb3.o) obj).f335231a != qb3.p.f335235f || (alphabetScrollBar = (nVar = this.f291494d).f291503u) == null) {
            return;
        }
        alphabetScrollBar.setAlphabet((String[]) nVar.C().C.toArray(new String[0]));
    }
}
