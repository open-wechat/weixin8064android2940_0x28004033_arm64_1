package fk2;

import com.tencent.mm.plugin.finder.ui.FinderConversationFragment;
import java.util.Set;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f230199d;

    public a(b bVar, Set set) {
        this.f230199d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x4 x4Var = this.f230199d.f230212b;
        if (x4Var != null) {
            int i16 = FinderConversationFragment.I;
            ((com.tencent.mm.plugin.finder.ui.r2) x4Var).f122036a.r0();
        }
    }
}
