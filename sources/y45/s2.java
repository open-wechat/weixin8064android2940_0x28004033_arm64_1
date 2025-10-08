package y45;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes12.dex */
public class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwipeBackLayout f429923d;

    public s2(SwipeBackLayout swipeBackLayout) {
        this.f429923d = swipeBackLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = SwipeBackLayout.I;
        SwipeBackLayout swipeBackLayout = this.f429923d;
        Context context = swipeBackLayout.getContext();
        if (!(context instanceof Activity)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SwipeBackLayout", "Reset translucent status failed", null);
        } else if (swipeBackLayout.f198042t) {
            swipeBackLayout.setNeedRequestActivityTranslucent(true);
            swipeBackLayout.d(false);
            tw4.f.b((Activity) context);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SwipeBackLayout", "Reset translucent status", null);
        }
    }
}
