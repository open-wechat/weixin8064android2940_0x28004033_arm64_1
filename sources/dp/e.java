package dp;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class e implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f215244a;

    /* renamed from: b, reason: collision with root package name */
    public final Button f215245b;

    /* renamed from: c, reason: collision with root package name */
    public final MMSwitchBtn f215246c;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f215247d;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayout f215248e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f215249f;

    /* renamed from: g, reason: collision with root package name */
    public final LinearLayout f215250g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f215251h;

    public e(ConstraintLayout constraintLayout, Button button, MMSwitchBtn mMSwitchBtn, LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, ConstraintLayout constraintLayout2, TextView textView, LinearLayout linearLayout3, TextView textView2) {
        this.f215244a = constraintLayout;
        this.f215245b = button;
        this.f215246c = mMSwitchBtn;
        this.f215247d = linearLayout;
        this.f215248e = linearLayout2;
        this.f215249f = textView;
        this.f215250g = linearLayout3;
        this.f215251h = textView2;
    }

    @Override // q5.a
    public View h() {
        return this.f215244a;
    }
}
