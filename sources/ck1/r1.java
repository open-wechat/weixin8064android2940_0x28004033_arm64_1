package ck1;

import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes7.dex */
public class r1 {

    /* renamed from: a */
    public ImageView f24541a;

    /* renamed from: b */
    public TextView f24542b;

    public r1(s1 s1Var) {
    }

    public void a() {
        ImageView imageView = this.f24541a;
        if (imageView != null) {
            imageView.setImageDrawable(null);
            this.f24541a.setVisibility(8);
        }
        TextView textView = this.f24542b;
        if (textView != null) {
            textView.setText("");
            this.f24542b.setVisibility(8);
        }
    }
}
