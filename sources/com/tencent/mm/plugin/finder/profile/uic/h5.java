package com.tencent.mm.plugin.finder.profile.uic;

import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class h5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f116856d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(1);
        this.f116856d = finderProfileFeedUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        di5.a callback = (di5.a) obj;
        kotlin.jvm.internal.o.g(callback, "callback");
        Fragment fragment = this.f116856d.getFragment();
        kotlin.jvm.internal.o.d(fragment);
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.b(fragment).a(g4.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        g4 g4Var = (g4) c1VarA;
        g4Var.f116804v = true;
        g4Var.B = callback;
        g4Var.E3(R.id.rlc);
        return oh5.f0.f319900a;
    }
}
