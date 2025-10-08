package k3;

import android.graphics.Canvas;
import androidx.compose.ui.platform.AndroidComposeView;
import q2.r1;

/* loaded from: classes12.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2.w f285874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f285875e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(q2.w wVar, o oVar) {
        super(1);
        this.f285874d = wVar;
        this.f285875e = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.i drawBehind = (c2.i) obj;
        kotlin.jvm.internal.o.g(drawBehind, "$this$drawBehind");
        a2.u uVarA = ((c2.b) drawBehind.u()).a();
        r1 r1Var = this.f285874d.f332488m;
        AndroidComposeView androidComposeView = r1Var instanceof AndroidComposeView ? (AndroidComposeView) r1Var : null;
        if (androidComposeView != null) {
            Canvas canvas = a2.c.f688a;
            kotlin.jvm.internal.o.g(uVarA, "<this>");
            Canvas canvas2 = ((a2.b) uVarA).f684a;
            o view = this.f285875e;
            kotlin.jvm.internal.o.g(view, "view");
            kotlin.jvm.internal.o.g(canvas2, "canvas");
            androidComposeView.getAndroidViewsHandler$ui_release().getClass();
            view.draw(canvas2);
        }
        return oh5.f0.f319900a;
    }
}
