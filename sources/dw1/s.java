package dw1;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedList;
import wq4.ah3;
import wq4.c06;

/* loaded from: classes7.dex */
public final class s extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public String f216829d;

    /* renamed from: e, reason: collision with root package name */
    public String f216830e;

    /* renamed from: f, reason: collision with root package name */
    public ah3 f216831f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f216832g;

    /* renamed from: h, reason: collision with root package name */
    public c06 f216833h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f216832g = new LinkedList();
    }

    public final void B3(TextView textView, float f16) {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        textView.setTextSize(1, (f16 * displayMetrics.density) / context.getResources().getDisplayMetrics().density);
    }
}
