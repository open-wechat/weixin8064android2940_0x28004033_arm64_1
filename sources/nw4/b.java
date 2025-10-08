package nw4;

import android.app.Activity;
import android.transition.Transition;
import com.tencent.mm.sdk.platformtools.x3;
import mw4.f;

/* loaded from: classes3.dex */
public final class b extends qb.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f314916a;

    public b(f fVar, Activity activity) {
        this.f314916a = activity;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
        Activity activity = this.f314916a;
        activity.getWindow().getSharedElementEnterTransition().removeListener(this);
        mw4.d.f307406a.a(activity).f307405f = true;
        x3.h(new a(activity));
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
    }
}
