package com.tencent.mm.ui.chatting.component;

import android.view.animation.Animation;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ad implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bd f186984a;

    public ad(bd bdVar) {
        this.f186984a = bdVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        bd bdVar = this.f186984a;
        if (bdVar.f187046d) {
            return;
        }
        com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(bdVar.f187048f.f186947d.v(), bdVar.f187047e);
        if (i8VarCh.v2(nt0.w1.s())) {
            cd cdVar = bdVar.f187048f;
            cdVar.f187175f.setText(cdVar.f186947d.q().getString(R.string.n6o));
        } else if (i8VarCh.u2()) {
            cd cdVar2 = bdVar.f187048f;
            cdVar2.f187175f.setText(cdVar2.f186947d.q().getString(R.string.n6n));
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
