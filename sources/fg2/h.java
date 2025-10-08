package fg2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class h implements vp2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f229065d;

    public h(i0 i0Var) {
        this.f229065d = i0Var;
    }

    @Override // vp2.b
    public void X3(boolean z16) {
        i0 i0Var = this.f229065d;
        m2.j(i0Var.t(), "onHeadsetStateChange on:" + z16, null);
        i0Var.A = z16;
        if (z16) {
            return;
        }
        String strT = i0Var.t();
        StringBuilder sb6 = new StringBuilder("muteCurrentView set:");
        HashSet hashSet = i0Var.f229096y;
        sb6.append(hashSet.size());
        m2.j(strT, sb6.toString(), null);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ah0.v.T(0L, new z((f) it.next()));
        }
    }
}
