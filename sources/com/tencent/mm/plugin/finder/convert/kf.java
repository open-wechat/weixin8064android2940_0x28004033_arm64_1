package com.tencent.mm.plugin.finder.convert;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.view.FinderHomeTabRedDotTipsBubbleView;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class kf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeTabRedDotTipsBubbleView f98190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y1 f98191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pf f98192f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf(FinderHomeTabRedDotTipsBubbleView finderHomeTabRedDotTipsBubbleView, sf2.y1 y1Var, pf pfVar) {
        super(0);
        this.f98190d = finderHomeTabRedDotTipsBubbleView;
        this.f98191e = y1Var;
        this.f98192f = pfVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        sf2.y1 y1Var = this.f98191e;
        this.f98190d.d(y1Var.f355682g.f355375c);
        pf pfVar = this.f98192f;
        Runnable runnable = pfVar.f98562n;
        com.tencent.mm.sdk.platformtools.q3 q3Var = pfVar.f98563o;
        if (runnable != null) {
            q3Var.removeCallbacks(runnable);
        }
        pfVar.f98562n = new jf(y1Var, pfVar);
        long integer = (y1Var.f355682g.f355375c != null ? r0.getInteger(2) : 0L) * 1000;
        if (integer <= 0) {
            integer = 5000;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullMergedHeaderConvert", "[handleTabTipsBubble] delayMs=" + integer, null);
        q3Var.postDelayed(pfVar.f98562n, integer);
        return oh5.f0.f319900a;
    }
}
