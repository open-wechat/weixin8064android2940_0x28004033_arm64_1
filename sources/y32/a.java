package y32;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.UnchangeTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class a implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f429071a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f429072b;

    public a(ConstraintLayout constraintLayout, TextView textView, UnchangeTextView unchangeTextView, WeImageView weImageView, TextView textView2) {
        this.f429071a = constraintLayout;
        this.f429072b = textView;
    }

    public static a a(View view) {
        int i16 = R.id.e7u;
        TextView textView = (TextView) q5.b.a(view, R.id.e7u);
        if (textView != null) {
            i16 = R.id.fzb;
            UnchangeTextView unchangeTextView = (UnchangeTextView) q5.b.a(view, R.id.fzb);
            if (unchangeTextView != null) {
                i16 = R.id.h5n;
                WeImageView weImageView = (WeImageView) q5.b.a(view, R.id.h5n);
                if (weImageView != null) {
                    i16 = R.id.o3b;
                    TextView textView2 = (TextView) q5.b.a(view, R.id.o3b);
                    if (textView2 != null) {
                        return new a((ConstraintLayout) view, textView, unchangeTextView, weImageView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f429071a;
    }
}
