package n55;

import android.view.animation.Animation;
import android.widget.ExpandableListView;

/* loaded from: classes10.dex */
public class c implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ int f309037a;

    /* renamed from: b */
    public final /* synthetic */ ExpandableListView f309038b;

    /* renamed from: c */
    public final /* synthetic */ g f309039c;

    /* renamed from: d */
    public final /* synthetic */ e f309040d;

    /* renamed from: e */
    public final /* synthetic */ d f309041e;

    public c(d dVar, int i16, ExpandableListView expandableListView, g gVar, e eVar) {
        this.f309041e = dVar;
        this.f309037a = i16;
        this.f309038b = expandableListView;
        this.f309039c = gVar;
        this.f309040d = eVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        d dVar = this.f309041e;
        int i16 = this.f309037a;
        dVar.a(i16).f309053a = false;
        this.f309038b.collapseGroup(i16);
        dVar.notifyDataSetChanged();
        this.f309039c.f309056d = -1;
        this.f309040d.setTag(0);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
