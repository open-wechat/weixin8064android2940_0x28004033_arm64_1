package n55;

import android.view.animation.Animation;

/* loaded from: classes10.dex */
public class b implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ int f309034a;

    /* renamed from: b */
    public final /* synthetic */ e f309035b;

    /* renamed from: c */
    public final /* synthetic */ d f309036c;

    public b(d dVar, int i16, e eVar) {
        this.f309036c = dVar;
        this.f309034a = i16;
        this.f309035b = eVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        d dVar = this.f309036c;
        dVar.a(this.f309034a).f309053a = false;
        dVar.notifyDataSetChanged();
        this.f309035b.setTag(0);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
