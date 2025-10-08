package k3;

import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;
import q2.r1;

/* loaded from: classes12.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f285862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2.w f285863e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f285864f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(o oVar, q2.w wVar, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f285862d = oVar;
        this.f285863e = wVar;
        this.f285864f = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r1 owner = (r1) obj;
        kotlin.jvm.internal.o.g(owner, "owner");
        AndroidComposeView androidComposeView = owner instanceof AndroidComposeView ? (AndroidComposeView) owner : null;
        o view = this.f285862d;
        if (androidComposeView != null) {
            kotlin.jvm.internal.o.g(view, "view");
            q2.w layoutNode = this.f285863e;
            kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
            androidComposeView.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().put(view, layoutNode);
            androidComposeView.getAndroidViewsHandler$ui_release().addView(view);
            androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(layoutNode, view);
            WeakHashMap weakHashMap = o1.f235921a;
            x0.s(view, 1);
            o1.l(view, new androidx.compose.ui.platform.o(layoutNode, androidComposeView, androidComposeView));
        }
        Object obj2 = this.f285864f.f292782d;
        if (obj2 != null) {
            view.setView$ui_release((View) obj2);
        }
        return oh5.f0.f319900a;
    }
}
