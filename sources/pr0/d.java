package pr0;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.widgets.picker.MJCustomTimePicker;

/* loaded from: classes6.dex */
public class d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public View f330157d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f330158e;

    /* renamed from: f, reason: collision with root package name */
    public MJCustomTimePicker f330159f;

    public d(Context context) {
        this.f330158e = context;
        View viewInflate = View.inflate(context, R.layout.dfi, null);
        this.f330157d = viewInflate;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.cqo);
        this.f330159f = new MJCustomTimePicker(context);
        linearLayout.removeAllViews();
        linearLayout.setGravity(17);
        this.f330159f.getView().findViewById(R.id.o8w).setBackgroundColor(0);
        linearLayout.addView(this.f330159f.getView(), new LinearLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
    }
}
