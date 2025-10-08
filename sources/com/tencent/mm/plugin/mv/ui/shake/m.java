package com.tencent.mm.plugin.mv.ui.shake;

import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMainUINew f142138d;

    public m(MusicMainUINew musicMainUINew) {
        this.f142138d = musicMainUINew;
    }

    @Override // java.lang.Runnable
    public void run() {
        MusicMainUINew musicMainUINew = this.f142138d;
        musicMainUINew.f142094p.startAnimation(AnimationUtils.loadAnimation(musicMainUINew.getContext(), R.anim.f34756ex));
    }
}
