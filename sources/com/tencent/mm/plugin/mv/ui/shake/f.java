package com.tencent.mm.plugin.mv.ui.shake;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMainUINew f142128d;

    public f(MusicMainUINew musicMainUINew) {
        this.f142128d = musicMainUINew;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/shake/MusicMainUINew$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicMainUINew musicMainUINew = this.f142128d;
        if (!musicMainUINew.E && !musicMainUINew.f142098t) {
            musicMainUINew.setResult(-1);
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(musicMainUINew.getContext(), R.anim.f34761f2);
        animationLoadAnimation.setAnimationListener(new g(musicMainUINew));
        musicMainUINew.f142094p.startAnimation(animationLoadAnimation);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/shake/MusicMainUINew$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
