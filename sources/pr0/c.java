package pr0;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.widgets.picker.MJCustomDatePicker;

/* loaded from: classes6.dex */
public class c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public View f330154d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f330155e;

    /* renamed from: f, reason: collision with root package name */
    public MJCustomDatePicker f330156f;

    public c(Context context) {
        this.f330155e = context;
        View viewInflate = View.inflate(context, R.layout.dfi, null);
        this.f330154d = viewInflate;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.cqo);
        this.f330156f = new MJCustomDatePicker(context);
        linearLayout.removeAllViews();
        linearLayout.setGravity(17);
        this.f330156f.getView().findViewById(R.id.o8w).setBackgroundColor(0);
        linearLayout.addView(this.f330156f.getView(), new LinearLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
    }
}
