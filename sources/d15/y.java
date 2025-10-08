package d15;

import android.app.Activity;
import com.tencent.mm.ui.fluent.ViewFluentTransparentActivity;

/* loaded from: classes8.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewFluentTransparentActivity f207558d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ViewFluentTransparentActivity viewFluentTransparentActivity) {
        super(1);
        this.f207558d = viewFluentTransparentActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        Activity activity = (Activity) obj;
        kotlin.jvm.internal.o.g(activity, "activity");
        ViewFluentTransparentActivity viewFluentTransparentActivity = this.f207558d;
        if (viewFluentTransparentActivity.B6(activity)) {
            z16 = true;
            viewFluentTransparentActivity.f195512d = true;
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
