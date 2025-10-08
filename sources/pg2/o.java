package pg2;

import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;

/* loaded from: classes9.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f327059d;

    public o(y yVar) {
        this.f327059d = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbsNearByFragment absNearByFragmentC3 = this.f327059d.C3();
        if (absNearByFragmentC3 != null) {
            absNearByFragmentC3.d0();
        }
    }
}
