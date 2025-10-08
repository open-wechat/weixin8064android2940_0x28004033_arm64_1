package k3;

import androidx.compose.ui.platform.AndroidComposeView;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;
import kotlin.jvm.internal.m0;
import q2.r1;

/* loaded from: classes12.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f285866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f285867e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(o oVar, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f285866d = oVar;
        this.f285867e = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r1 owner = (r1) obj;
        kotlin.jvm.internal.o.g(owner, "owner");
        AndroidComposeView androidComposeView = owner instanceof AndroidComposeView ? (AndroidComposeView) owner : null;
        o view = this.f285866d;
        if (androidComposeView != null) {
            kotlin.jvm.internal.o.g(view, "view");
            androidComposeView.getAndroidViewsHandler$ui_release().removeView(view);
            m0.c(androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder()).remove(androidComposeView.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(view));
            WeakHashMap weakHashMap = o1.f235921a;
            x0.s(view, 0);
        }
        this.f285867e.f292782d = view.getView();
        view.setView$ui_release(null);
        return oh5.f0.f319900a;
    }
}
