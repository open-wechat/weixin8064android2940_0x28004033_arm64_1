package sh1;

import android.animation.TimeInterpolator;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;

/* loaded from: classes7.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ SelectContactUI f356309d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(SelectContactUI selectContactUI) {
        super(1);
        this.f356309d = selectContactUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        RecyclerView.LayoutManager layoutManager;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "On expansion changed, isExpand=" + zBooleanValue, null);
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.setDuration(200L);
        autoTransition.setInterpolator((TimeInterpolator) new LinearInterpolator());
        SelectContactUI selectContactUI = this.f356309d;
        RecyclerView recyclerView = selectContactUI.f87434m;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("avatarRv");
            throw null;
        }
        ViewParent parent = recyclerView.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.beginDelayedTransition((ViewGroup) parent, autoTransition);
        RecyclerView recyclerView2 = selectContactUI.f87434m;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("avatarRv");
            throw null;
        }
        if (zBooleanValue) {
            layoutManager = selectContactUI.f87440s;
            if (layoutManager == null) {
                kotlin.jvm.internal.o.o("avatarLayoutManagerGrid");
                throw null;
            }
        } else {
            layoutManager = selectContactUI.f87439r;
            if (layoutManager == null) {
                kotlin.jvm.internal.o.o("avatarLayoutManagerLinear");
                throw null;
            }
        }
        recyclerView2.setLayoutManager(layoutManager);
        return oh5.f0.f319900a;
    }
}
