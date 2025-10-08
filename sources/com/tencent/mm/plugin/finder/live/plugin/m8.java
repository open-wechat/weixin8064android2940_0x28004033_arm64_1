package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONException;

/* loaded from: classes.dex */
public final class m8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o8 f107414d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(o8 o8Var) {
        super(0);
        this.f107414d = o8Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        o8 o8Var = this.f107414d;
        o8Var.t1(false);
        o8Var.f3734d.animate().translationY(com.tencent.mm.ui.nk.b(r2.getContext()).y).setDuration(200L).setListener(new l8(o8Var)).start();
        di5.a aVar = o8Var.f107698r;
        if (aVar != null) {
            aVar.invoke();
        }
        xc2.e eVar = xc2.e.f422337a;
        eVar.e("anchorlive.bottom.music.song", false);
        eVar.e("startlive.bottom.music.song", false);
        eVar.e("startlive.bottom.music.bgmusic", false);
        eVar.e("anchorlive.bottom.music.bgmusic", false);
        return oh5.f0.f319900a;
    }
}
