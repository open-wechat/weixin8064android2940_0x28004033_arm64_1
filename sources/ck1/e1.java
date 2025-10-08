package ck1;

import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes7.dex */
public class e1 {

    /* renamed from: a */
    public ImageView f24458a;

    /* renamed from: b */
    public TextView f24459b;

    public e1(f1 f1Var) {
    }

    public void a() {
        ImageView imageView = this.f24458a;
        if (imageView != null) {
            imageView.setImageDrawable(null);
            this.f24458a.setVisibility(8);
        }
        TextView textView = this.f24459b;
        if (textView != null) {
            textView.setText("");
            this.f24459b.setVisibility(8);
        }
    }
}
