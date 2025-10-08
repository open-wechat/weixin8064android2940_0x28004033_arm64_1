package xq0;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.ui.nk;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public final class s9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426715d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f426716e;

    public s9(ShootComposingPluginLayout shootComposingPluginLayout, int i16) {
        this.f426715d = shootComposingPluginLayout;
        this.f426716e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426715d;
        ConstraintLayout rootView = shootComposingPluginLayout.getRootView();
        kotlin.jvm.internal.o.g(rootView, "<this>");
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.v2 v2VarA = g4.e1.a(rootView);
        x3.d dVarA = v2VarA != null ? v2VarA.a(2) : null;
        shootComposingPluginLayout.getBottomMenuBarContainer().getLayoutParams().height = this.f426716e + (dVarA != null ? dVarA.f419671d - dVarA.f419669b : nk.c(rootView.getContext()));
    }
}
