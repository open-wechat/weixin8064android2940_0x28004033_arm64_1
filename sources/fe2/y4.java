package fe2;

import com.tencent.mm.plugin.finder.live.plugin.nr;

/* loaded from: classes3.dex */
public final class y4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228391d;

    public y4(l5 l5Var) {
        this.f228391d = l5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nr nrVar = this.f228391d.f228209w;
        if (nrVar != null) {
            nrVar.B1();
        }
    }
}
