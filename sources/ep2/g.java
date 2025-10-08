package ep2;

import android.content.Context;
import com.tencent.mm.plugin.finder.webview.ad.CenterScrollFrameLayout;
import com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout;

/* loaded from: classes6.dex */
public final class g extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(context, 1);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // ep2.i
    public void d() {
        CenterScrollFrameLayout centerScrollFrameLayout = (CenterScrollFrameLayout) e();
        ScrollFrameLayout.d(centerScrollFrameLayout, centerScrollFrameLayout.peekHeight, false, 0, new a(centerScrollFrameLayout), 4, null);
    }
}
