package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.ViewGroup;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class nm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107587d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kn f107588e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ld2.g1 f107589f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm(ViewGroup viewGroup, kn knVar, ld2.g1 g1Var) {
        super(0);
        this.f107587d = viewGroup;
        this.f107588e = knVar;
        this.f107589f = g1Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ViewGroup viewGroup;
        if (kn.V && (viewGroup = this.f107587d) != null) {
            viewGroup.setVisibility(0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "launchBulletInAnimation, BulletShowingInfo=" + this.f107588e.A.get(this.f107587d) + ", giftShowInfo=" + this.f107589f, null);
        kn knVar = this.f107588e;
        kn.S1(knVar, (dm) knVar.A.get(this.f107587d), this.f107589f, false, 4, null);
        ValueAnimator valueAnimator = (ValueAnimator) ((ConcurrentHashMap) this.f107588e.B).get(this.f107587d);
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        dm dmVar = (dm) this.f107588e.A.get(this.f107587d);
        if (dmVar != null) {
            dmVar.f106416r = nt0.kc.c();
        }
        this.f107588e.v1(null);
        return oh5.f0.f319900a;
    }
}
