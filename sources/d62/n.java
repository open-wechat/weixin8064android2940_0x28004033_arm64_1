package d62;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class n implements ea.c {
    @Override // ea.c
    public void W1(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        m2.j("FinderLiveViewPagerComm", "onTabReselected: ", null);
    }

    @Override // ea.c
    public void j1(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        Object obj = t16.f219935a;
        if (obj instanceof f62.e) {
            f62.e eVar = (f62.e) obj;
            eVar.b(R.color.aaz);
            eVar.a(true);
            m2.j("FinderLiveViewPagerComm", "onTabSelected: " + eVar.f226087b, null);
        }
    }

    @Override // ea.c
    public void m2(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        Object obj = t16.f219935a;
        if (obj instanceof f62.e) {
            f62.e eVar = (f62.e) obj;
            eVar.b(R.color.BW_100_Alpha_0_5);
            eVar.a(false);
        }
        m2.j("FinderLiveViewPagerComm", "onTabUnselected: ", null);
    }
}
