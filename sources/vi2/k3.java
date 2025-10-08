package vi2;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382296d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(PostMainUIC postMainUIC) {
        super(0);
        this.f382296d = postMainUIC;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f382296d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return Float.valueOf((displayMetrics.density * 17.0f) / context.getResources().getDisplayMetrics().density);
    }
}
