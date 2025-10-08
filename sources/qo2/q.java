package qo2;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class q extends Dialog {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f338409d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f338410e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f338411f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f338412g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f338413h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f338414i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Activity activity) {
        super(activity, R.style.f50316wf);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f338409d = activity;
        this.f338410e = oh5.h.a(new m(this));
        this.f338411f = oh5.h.a(new p(this));
        this.f338412g = oh5.h.a(new l(this));
        this.f338413h = oh5.h.a(new o(this));
        this.f338414i = oh5.h.a(new n(this));
    }

    public final View b() {
        Object value = ((oh5.n) this.f338410e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setWindowAnimations(R.style.f49726gv);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.height = -2;
                window.setAttributes(attributes);
            }
        }
        setContentView(b());
        setCanceledOnTouchOutside(true);
        TextView textView = (TextView) ((oh5.n) this.f338411f).getValue();
        Activity activity = this.f338409d;
        if (textView != null) {
            a20 a20Var = a20.f118939a;
            textView.setText(activity.getString(R.string.o_o, String.valueOf(((Number) ((o32.g) ((oh5.n) a20.Z4).getValue()).p()).intValue() / 3600)));
        }
        TextView textView2 = (TextView) ((oh5.n) this.f338412g).getValue();
        if (textView2 != null) {
            a20 a20Var2 = a20.f118939a;
            textView2.setText(activity.getString(R.string.o_n, String.valueOf(((Number) ((o32.g) ((oh5.n) a20.f118945a5).getValue()).p()).intValue() / 3600)));
        }
        Button button = (Button) ((oh5.n) this.f338413h).getValue();
        if (button != null) {
            button.setOnClickListener(new j(this));
        }
        WeImageView weImageView = (WeImageView) ((oh5.n) this.f338414i).getValue();
        if (weImageView != null) {
            weImageView.setOnClickListener(new k(this));
        }
    }
}
