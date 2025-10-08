package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewParent;
import com.tencent.mm.R;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class h4 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractComposeView f6259d;

    public h4(AbstractComposeView abstractComposeView) {
        this.f6259d = abstractComposeView;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        boolean z16;
        kotlin.jvm.internal.o.g(v16, "v");
        AbstractComposeView abstractComposeView = this.f6259d;
        kotlin.jvm.internal.o.g(abstractComposeView, "<this>");
        Iterator it = vk5.v.e(abstractComposeView.getParent(), g4.z1.f235980d).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object obj = (ViewParent) it.next();
            if (obj instanceof View) {
                View view = (View) obj;
                kotlin.jvm.internal.o.g(view, "<this>");
                Object tag = view.getTag(R.id.hgw);
                Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                if (bool != null ? bool.booleanValue() : false) {
                    z16 = true;
                    break;
                }
            }
        }
        if (z16) {
            return;
        }
        abstractComposeView.d();
    }
}
