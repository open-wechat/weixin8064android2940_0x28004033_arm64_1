package hl;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final View f262758a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f262759b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f262760c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f262761d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f262762e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f262763f;

    public l(View view) {
        this.f262758a = view;
    }

    public ImageView a() {
        if (this.f262761d == null) {
            this.f262761d = (ImageView) this.f262758a.findViewById(R.id.ei8);
        }
        return this.f262761d;
    }

    public TextView b() {
        if (this.f262762e == null) {
            this.f262762e = (TextView) this.f262758a.findViewById(R.id.ei9);
        }
        return this.f262762e;
    }
}
