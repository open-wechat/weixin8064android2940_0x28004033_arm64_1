package ja5;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.l1;
import com.tencent.mm.wepicker.view.SmoothCalendarLayoutManager;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b extends l1 {

    /* renamed from: n */
    public final /* synthetic */ SmoothCalendarLayoutManager f279007n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(SmoothCalendarLayoutManager smoothCalendarLayoutManager, Context context) {
        super(context);
        this.f279007n = smoothCalendarLayoutManager;
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        o.g(displayMetrics, "displayMetrics");
        return this.f279007n.f200968v / displayMetrics.densityDpi;
    }
}
