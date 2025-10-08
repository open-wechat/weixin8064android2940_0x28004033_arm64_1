package androidx.fragment.app;

import android.transition.Transition;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class u2 implements Transition.TransitionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f7160a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7161b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7162c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7163d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7164e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7165f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x2 f7166g;

    public u2(x2 x2Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.f7166g = x2Var;
        this.f7160a = obj;
        this.f7161b = arrayList;
        this.f7162c = obj2;
        this.f7163d = arrayList2;
        this.f7164e = obj3;
        this.f7165f = arrayList3;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
        x2 x2Var = this.f7166g;
        Object obj = this.f7160a;
        if (obj != null) {
            x2Var.o(obj, this.f7161b, null);
        }
        Object obj2 = this.f7162c;
        if (obj2 != null) {
            x2Var.o(obj2, this.f7163d, null);
        }
        Object obj3 = this.f7164e;
        if (obj3 != null) {
            x2Var.o(obj3, this.f7165f, null);
        }
    }
}
