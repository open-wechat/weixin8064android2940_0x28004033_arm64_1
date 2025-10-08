package h53;

import android.app.Activity;
import android.content.Context;
import android.view.Display;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Context f259186a;

    /* renamed from: b, reason: collision with root package name */
    public final c f259187b;

    public m(Context context, c cVar, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f259186a = context;
        this.f259187b = cVar;
    }

    public final boolean a() {
        Context context = this.f259186a;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return false;
        }
        return oj.N(activity.getTaskId()) || oj.P(activity);
    }

    public final boolean b(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        return defaultDisplay.getWidth() < defaultDisplay.getHeight();
    }
}
