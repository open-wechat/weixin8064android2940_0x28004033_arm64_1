package hl;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262768a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f262769b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f262770c;

    /* renamed from: d, reason: collision with root package name */
    public WeImageView f262771d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f262772e;

    /* renamed from: f, reason: collision with root package name */
    public FrameLayout f262773f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f262774g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f262775h;

    public l1(View view) {
        this.f262768a = view;
    }

    public ImageView a() {
        if (this.f262769b == null) {
            this.f262769b = (ImageView) this.f262768a.findViewById(R.id.a_4);
        }
        return this.f262769b;
    }

    public TextView b() {
        if (this.f262775h == null) {
            this.f262775h = (TextView) this.f262768a.findViewById(R.id.f40304sj3);
        }
        return this.f262775h;
    }
}
