package we2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class a1 {

    /* renamed from: a */
    public final oh5.g f391278a = oh5.h.a(y0.f391460d);

    public final LinkedList a() {
        return (LinkedList) ((oh5.n) this.f391278a).getValue();
    }

    public final boolean b() {
        bv4.m mVarC = bv4.n0.c(n00.m.class);
        m53.q qVar = mVarC instanceof m53.q ? (m53.q) mVarC : null;
        if (qVar == null || !qVar.aa()) {
            return false;
        }
        m2.j("Finder.TopStoryMegaVideoPreload", "LongVideo-Trace, optimize wait, locLoading", null);
        return true;
    }

    public final void c(com.tencent.mm.plugin.finder.megavideo.topstory.flow.h hVar) {
        ah0.v.H(a(), new z0(hVar, this));
    }
}
