package k3;

import android.content.Context;
import android.view.View;
import androidx.compose.ui.platform.AbstractComposeView;
import j1.g1;

/* loaded from: classes12.dex */
public final class h0 extends o {
    public di5.l A;
    public di5.l B;

    /* renamed from: z, reason: collision with root package name */
    public View f285879z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Context context, g1 g1Var, k2.e dispatcher) {
        super(context, g1Var, dispatcher);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        int i16 = f0.f285873a;
        this.B = e0.f285870d;
    }

    public final di5.l getFactory() {
        return this.A;
    }

    public AbstractComposeView getSubCompositionView() {
        return null;
    }

    public final View getTypedView$ui_release() {
        return this.f285879z;
    }

    public final di5.l getUpdateBlock() {
        return this.B;
    }

    public View getViewRoot() {
        return this;
    }

    public final void setFactory(di5.l lVar) {
        this.A = lVar;
        if (lVar != null) {
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "context");
            View view = (View) lVar.invoke(context);
            this.f285879z = view;
            setView$ui_release(view);
        }
    }

    public final void setTypedView$ui_release(View view) {
        this.f285879z = view;
    }

    public final void setUpdateBlock(di5.l value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.B = value;
        setUpdate(new g0(this));
    }
}
