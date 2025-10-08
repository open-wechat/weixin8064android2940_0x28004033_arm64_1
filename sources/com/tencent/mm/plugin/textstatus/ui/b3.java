package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;

/* loaded from: classes10.dex */
public final class b3 implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f163798d;

    public b3(e3 e3Var) {
        this.f163798d = e3Var;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        y64.b player;
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f163798d.M;
        if (mMTPEffectVideoLayout == null || (player = mMTPEffectVideoLayout.getPlayer()) == null) {
            return;
        }
        ((y64.v) player).C(true);
    }

    @Override // ho4.f
    public void onResume() {
        y64.b player;
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f163798d.M;
        if (mMTPEffectVideoLayout == null || (player = mMTPEffectVideoLayout.getPlayer()) == null) {
            return;
        }
        ((y64.v) player).C(false);
    }

    @Override // ho4.f
    public void onStop() {
        y64.b player;
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f163798d.M;
        if (mMTPEffectVideoLayout == null || (player = mMTPEffectVideoLayout.getPlayer()) == null) {
            return;
        }
        ((y64.v) player).C(true);
    }
}
