package hl;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.MMTextView;

/* loaded from: classes7.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    public final View f263049a;

    /* renamed from: b, reason: collision with root package name */
    public MMTextView f263050b;

    /* renamed from: c, reason: collision with root package name */
    public MMTextView f263051c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f263052d;

    /* renamed from: e, reason: collision with root package name */
    public MMTextView f263053e;

    /* renamed from: f, reason: collision with root package name */
    public MMImageView f263054f;

    public y(View view) {
        this.f263049a = view;
    }

    public MMImageView a() {
        if (this.f263054f == null) {
            this.f263054f = (MMImageView) this.f263049a.findViewById(R.id.f43475o70);
        }
        return this.f263054f;
    }
}
