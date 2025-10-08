package pg2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final ea.i f327049a;

    /* renamed from: b, reason: collision with root package name */
    public int f327050b;

    /* renamed from: c, reason: collision with root package name */
    public int f327051c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f327052d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f327053e;

    public i(ea.i tab, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(tab, "tab");
        this.f327049a = tab;
        oh5.g gVarA = oh5.h.a(new h(this));
        tab.f219935a = this;
        tab.d(R.layout.f45355c75);
        TextView textView = ((zf2.d) ((oh5.n) gVarA).getValue()).f444604c;
        this.f327052d = textView;
        if (textView != null) {
            View view = tab.f219940f;
            kotlin.jvm.internal.o.d(view);
            textView.setTextColor(view.getContext().getResources().getColor(z16 ? R.color.BW_0_Alpha_0_5_Night_Mode : R.color.f35705jj));
        }
        ImageView imageView = ((zf2.d) ((oh5.n) gVarA).getValue()).f444603b;
        this.f327053e = imageView;
        if (imageView != null) {
            imageView.setImageResource(R.raw.finder_live_icon);
        }
    }

    public final void a(boolean z16) {
        TextView textView = this.f327052d;
        if (textView != null) {
            if (z16) {
                oj.o0(textView.getPaint(), 0.8f);
            } else {
                textView.getPaint().setFakeBoldText(false);
                textView.getPaint().setStrokeWidth(0.0f);
            }
        }
    }
}
