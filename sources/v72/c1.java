package v72;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class c1 implements q5.a {

    /* renamed from: a */
    public final ConstraintLayout f379666a;

    /* renamed from: b */
    public final WeImageView f379667b;

    /* renamed from: c */
    public final TextView f379668c;

    public c1(ConstraintLayout constraintLayout, WeImageView weImageView, TextView textView) {
        this.f379666a = constraintLayout;
        this.f379667b = weImageView;
        this.f379668c = textView;
    }

    public static c1 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.dkw, viewGroup, false);
        if (z16) {
            viewGroup.addView(viewInflate);
        }
        int i16 = R.id.h5x;
        WeImageView weImageView = (WeImageView) q5.b.a(viewInflate, R.id.h5x);
        if (weImageView != null) {
            i16 = R.id.o3b;
            TextView textView = (TextView) q5.b.a(viewInflate, R.id.o3b);
            if (textView != null) {
                return new c1((ConstraintLayout) viewInflate, weImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379666a;
    }
}
