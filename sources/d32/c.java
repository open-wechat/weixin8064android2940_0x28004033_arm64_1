package d32;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import pp2.qa;
import s65.n0;
import sf2.j5;
import yc2.m1;
import yc2.u1;

/* loaded from: classes2.dex */
public final class c extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j5 f207747a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f207748b;

    public c(j5 j5Var, g gVar) {
        this.f207747a = j5Var;
        this.f207748b = gVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) this.f207747a;
            u1 u1Var = u1.f434586f;
            m1 m1Var = m1.f434097d;
            qa.o1(qaVar, baseFinderFeed, u1Var, "temp_5", h.f207764a.a(this.f207748b), null, 16, null);
        }
    }
}
