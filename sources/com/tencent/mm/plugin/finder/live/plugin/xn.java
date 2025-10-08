package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class xn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ no f109040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn(no noVar) {
        super(0);
        this.f109040d = noVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("hideGiftSendAgainLayout: curGiftId:");
        no noVar = this.f109040d;
        sb6.append(noVar.f107597r);
        sb6.append(", curComboId:");
        sb6.append(noVar.f107599t);
        sb6.append(", curSongName: ");
        sb6.append(noVar.f107598s);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", sb6.toString(), null);
        Map map = noVar.H;
        String str = noVar.f107599t;
        if (str == null) {
            str = "";
        }
        ((HashMap) map).put(str, Boolean.TRUE);
        String str2 = noVar.f107597r;
        if (str2 == null) {
            str2 = "";
        }
        no.t1(noVar, str2, noVar.f107599t, noVar.f107598s, 0);
        Bundle bundle = noVar.f107604x0;
        if (bundle != null) {
            bundle.putInt("PARAM_FINDER_LIVE_GIFT_SEND_TOTAL_CNT", noVar.X);
        }
        noVar.f107599t = "";
        noVar.f107601v = false;
        noVar.X = 0;
        noVar.f3734d.animate().alpha(0.0f).setListener(new wn(noVar)).start();
        ld2.p pVar = noVar.K;
        if (pVar != null) {
            pVar.d(no.s1(noVar));
        }
        ((h62.t) noVar.P0(h62.t.class)).f259307o.postValue(new oh5.l(Boolean.FALSE, noVar.f107604x0));
        noVar.f107604x0 = null;
        return oh5.f0.f319900a;
    }
}
