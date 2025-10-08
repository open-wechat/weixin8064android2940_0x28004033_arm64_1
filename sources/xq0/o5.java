package xq0;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class o5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426604d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426604d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426604d;
        ViewGroup sideToolbar = shootComposingPluginLayout.getSideToolbar();
        ConstraintLayout rootView = shootComposingPluginLayout.getRootView();
        View viewFindViewById = shootComposingPluginLayout.findViewById(R.id.rbs);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new hr0.s0(sideToolbar, rootView, viewFindViewById, shootComposingPluginLayout, shootComposingPluginLayout.f65472v);
    }
}
