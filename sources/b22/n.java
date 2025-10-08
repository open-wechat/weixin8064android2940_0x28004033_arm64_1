package b22;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;

/* loaded from: classes2.dex */
public class n extends q {

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f11283g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressBar f11284h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f11285i;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f11286m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f11287n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f11283g = oh5.h.a(new m(activity));
    }

    @Override // b22.q
    public void B3(int i16, String str) {
        FrameLayout frameLayoutJ3 = J3();
        if (frameLayoutJ3 != null) {
            frameLayoutJ3.setVisibility(8);
        }
        ProgressBar progressBar = this.f11284h;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).getController().O0(oj.C());
    }

    @Override // b22.q
    public void C3(int i16, String str) {
        FrameLayout frameLayoutJ3 = J3();
        if (frameLayoutJ3 != null) {
            frameLayoutJ3.setVisibility(0);
        }
        ProgressBar progressBar = this.f11284h;
        if (progressBar == null) {
            return;
        }
        progressBar.setVisibility(8);
    }

    @Override // b22.q
    public void F3(com.tencent.mm.protobuf.f fVar) {
        super.F3(fVar);
        this.f11287n = true;
        if (!L3()) {
            FrameLayout frameLayoutJ3 = J3();
            if (frameLayoutJ3 == null) {
                return;
            }
            frameLayoutJ3.setVisibility(8);
            return;
        }
        FrameLayout frameLayoutJ32 = J3();
        if (frameLayoutJ32 != null) {
            frameLayoutJ32.setVisibility(0);
        }
        FrameLayout frameLayoutJ33 = J3();
        if (frameLayoutJ33 != null) {
            frameLayoutJ33.setBackgroundColor(0);
        }
        ProgressBar progressBar = this.f11284h;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        TextView textView = this.f11285i;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    public final FrameLayout J3() {
        return (FrameLayout) ((oh5.n) this.f11283g).getValue();
    }

    public void K3() {
        FrameLayout frameLayoutJ3;
        FrameLayout frameLayoutJ32 = J3();
        this.f11284h = frameLayoutJ32 != null ? (ProgressBar) frameLayoutJ32.findViewById(R.id.f39359ji) : null;
        FrameLayout frameLayoutJ33 = J3();
        this.f11285i = frameLayoutJ33 != null ? (TextView) frameLayoutJ33.findViewById(R.id.dft) : null;
        if (this.f11286m == null || (frameLayoutJ3 = J3()) == null) {
            return;
        }
        frameLayoutJ3.setBackground(this.f11286m);
    }

    public boolean L3() {
        return false;
    }

    @Override // b22.q, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        K3();
        if (this.f11287n) {
            return;
        }
        FrameLayout frameLayoutJ3 = J3();
        if (frameLayoutJ3 != null) {
            frameLayoutJ3.setVisibility(0);
        }
        ProgressBar progressBar = this.f11284h;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        TextView textView = this.f11285i;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }
}
