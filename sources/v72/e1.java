package v72;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes14.dex */
public final class e1 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RoundCornerRelativeLayout f379686a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f379687b;

    public e1(RoundCornerRelativeLayout roundCornerRelativeLayout, RoundCornerRelativeLayout roundCornerRelativeLayout2, WeImageView weImageView, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.f379686a = roundCornerRelativeLayout;
        this.f379687b = textView2;
    }

    public static e1 a(View view) {
        RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) view;
        int i16 = R.id.in7;
        WeImageView weImageView = (WeImageView) q5.b.a(view, R.id.in7);
        if (weImageView != null) {
            i16 = R.id.rvx;
            LinearLayout linearLayout = (LinearLayout) q5.b.a(view, R.id.rvx);
            if (linearLayout != null) {
                i16 = R.id.rvy;
                TextView textView = (TextView) q5.b.a(view, R.id.rvy);
                if (textView != null) {
                    i16 = R.id.qx9;
                    TextView textView2 = (TextView) q5.b.a(view, R.id.qx9);
                    if (textView2 != null) {
                        return new e1(roundCornerRelativeLayout, roundCornerRelativeLayout, weImageView, linearLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379686a;
    }
}
