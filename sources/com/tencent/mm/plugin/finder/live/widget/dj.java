package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;
import java.util.Map;

/* loaded from: classes3.dex */
public final class dj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ej f111591d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f111592e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f111593f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f111594g;

    public dj(ej ejVar, String str, Map map, kotlinx.coroutines.q qVar) {
        this.f111591d = ejVar;
        this.f111592e = str;
        this.f111593f = map;
        this.f111594g = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MagicRewardView magicRewardView = this.f111591d.f111703b;
        if (magicRewardView != null) {
            magicRewardView.setRepeatCount(0);
        }
        MagicRewardView magicRewardView2 = this.f111591d.f111703b;
        if (magicRewardView2 != null) {
            magicRewardView2.setGiftName(this.f111592e);
        }
        ej ejVar = this.f111591d;
        MagicRewardView magicRewardView3 = ejVar.f111703b;
        if (magicRewardView3 != null) {
            cj cjVar = new cj(ejVar, this.f111594g);
            synchronized (magicRewardView3.f118047m) {
                magicRewardView3.f118047m.add(cjVar);
            }
        }
        MagicRewardView magicRewardView4 = this.f111591d.f111703b;
        if (magicRewardView4 != null) {
            magicRewardView4.setVisibility(0);
        }
        StringBuilder sb6 = new StringBuilder("playGiftAnim magicRewardView isShow:");
        MagicRewardView magicRewardView5 = this.f111591d.f111703b;
        sb6.append(magicRewardView5 != null ? Boolean.valueOf(magicRewardView5.isShown()) : null);
        sb6.append(" play params:");
        sb6.append(this.f111593f);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayMagicRewardWidget", sb6.toString(), null);
        MagicRewardView magicRewardView6 = this.f111591d.f111703b;
        if (magicRewardView6 != null) {
            magicRewardView6.f(this.f111593f);
        }
        this.f111591d.f111702a.t1();
    }
}
