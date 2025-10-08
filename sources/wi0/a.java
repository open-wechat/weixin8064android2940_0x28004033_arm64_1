package wi0;

import android.content.Context;
import android.view.MotionEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import di5.l;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a extends RoundCornerRelativeLayout {

    /* renamed from: f, reason: collision with root package name */
    public l f392183f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        o.g(context, "context");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i16) {
        super.onWindowVisibilityChanged(i16);
        l lVar = this.f392183f;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i16));
        }
        m2.j("FluentSwitchRelativeLayout", "onWindowVisibilityChanged visibility: " + i16 + " function: " + this.f392183f, null);
    }

    public final void setNotifyVisibilityFunction(l function) {
        o.g(function, "function");
        this.f392183f = function;
    }
}
