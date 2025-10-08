package m83;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import k83.n3;
import k83.o3;

/* loaded from: classes13.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f303418a;

    /* renamed from: b, reason: collision with root package name */
    public final b f303419b;

    /* renamed from: c, reason: collision with root package name */
    public View f303420c;

    /* renamed from: d, reason: collision with root package name */
    public View f303421d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f303422e;

    public f1(Context context, b statusManager) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(statusManager, "statusManager");
        this.f303418a = context;
        this.f303419b = statusManager;
    }

    public final void a() {
        View view = this.f303420c;
        this.f303421d = view != null ? view.findViewById(R.id.kq9) : null;
        View view2 = this.f303420c;
        this.f303422e = view2 != null ? (TextView) view2.findViewById(R.id.kq_) : null;
        View view3 = this.f303421d;
        Context context = this.f303418a;
        if (view3 != null) {
            view3.setBackground(gk.e(context, R.drawable.aft, Color.parseColor("#FA5151")));
        }
        n3 n3Var = o3.f287539e;
        if (n3Var.a(context) == 90 || n3Var.a(context) == 270) {
            TextView textView = this.f303422e;
            if (textView != null) {
                textView.setText(R.string.ibs);
            }
        } else {
            TextView textView2 = this.f303422e;
            if (textView2 != null) {
                textView2.setText(R.string.ibl);
            }
        }
        View view4 = this.f303421d;
        if (view4 != null) {
            view4.requestLayout();
        }
        View view5 = this.f303421d;
        if (view5 != null) {
            view5.setOnClickListener(new e1(this));
        }
    }
}
