package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.mw;

/* loaded from: classes2.dex */
public final class p8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f98545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98546e;

    public p8(od odVar, c75.s0 s0Var) {
        this.f98545d = odVar;
        this.f98546e = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseFinderFeed baseFinderFeed;
        FinderHomeTabFragment finderHomeTabFragment;
        od odVar = this.f98545d;
        c75.s0 holder = this.f98546e;
        odVar.r0(holder);
        com.tencent.mm.plugin.finder.feed.j8 j8Var = odVar.f98484f;
        oh5.f0 f0Var = null;
        yx yxVar = j8Var instanceof yx ? (yx) j8Var : null;
        if (yxVar != null && (finderHomeTabFragment = yxVar.f105315h) != null) {
            mw mwVar = (mw) d05.z.f207384a.b(finderHomeTabFragment).e(mw.class);
            if (mwVar != null) {
                kotlin.jvm.internal.o.g(holder, "holder");
                BaseFinderFeed baseFinderFeed2 = (BaseFinderFeed) holder.f20435i;
                if (baseFinderFeed2 != null) {
                    mwVar.D3(baseFinderFeed2);
                }
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var != null) {
                return;
            }
        }
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        mw mwVar2 = (mw) zVar.a((AppCompatActivity) context).e(mw.class);
        if (mwVar2 == null || (baseFinderFeed = (BaseFinderFeed) holder.f20435i) == null) {
            return;
        }
        mwVar2.D3(baseFinderFeed);
    }
}
