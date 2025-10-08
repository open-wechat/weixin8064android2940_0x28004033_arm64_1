package tm4;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f365901d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f365902e;

    /* renamed from: f */
    public final /* synthetic */ Integer f365903f;

    /* renamed from: g */
    public final /* synthetic */ String f365904g;

    public h(WeakReference weakReference, WeakReference weakReference2, Integer num, String str) {
        this.f365901d = weakReference;
        this.f365902e = weakReference2;
        this.f365903f = num;
        this.f365904g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        int iIntValue;
        try {
            Activity activity = (Activity) this.f365901d.get();
            if (activity == null) {
                return;
            }
            View viewA = (View) this.f365902e.get();
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                if (viewA == null && (num = this.f365903f) != null && (iIntValue = num.intValue()) != 0) {
                    viewA = activity.findViewById(iIntValue);
                }
                String resId = this.f365904g;
                if (viewA == null && (activity.getWindow().getDecorView() instanceof ViewGroup)) {
                    View decorView = activity.getWindow().getDecorView();
                    kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                    kotlin.jvm.internal.o.g(resId, "tag");
                    viewA = e.a((ViewGroup) decorView, R.id.pgt, resId, 0);
                }
                if (viewA == null) {
                    m2.s("MicroMsg.WcPayReport|WcPayBtnDisabledReport", "not find targetview: " + resId, null);
                } else {
                    kotlin.jvm.internal.o.g(resId, "resId");
                    ((MMFragmentActivity) activity).addDispatchedTouchListener(new g(activity.getClass().getSimpleName() + '-' + resId, viewA));
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.WcPayReport|WcPayBtnDisabledReport", th6, "", new Object[0]);
        }
    }
}
