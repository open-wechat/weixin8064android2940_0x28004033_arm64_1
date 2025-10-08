package f62;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import ea.i;
import ea.k;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final i f226086a;

    /* renamed from: b, reason: collision with root package name */
    public int f226087b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f226088c;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f226089d;

    public e(i tab, int i16, di5.a aVar) {
        View view;
        o.g(tab, "tab");
        this.f226086a = tab;
        tab.f219935a = this;
        tab.d(R.layout.apf);
        View view2 = tab.f219940f;
        TextView textView = view2 != null ? (TextView) view2.findViewById(R.id.nuw) : null;
        this.f226088c = textView;
        if (js4.e.f284028g > 1.0f && textView != null) {
            textView.setTextSize(15.0f);
        }
        View view3 = tab.f219940f;
        this.f226089d = view3 != null ? (ImageView) view3.findViewById(R.id.nut) : null;
        if (aVar != null && (view = tab.f219940f) != null) {
            view.setOnClickListener(new c(aVar));
        }
        k kVar = tab.f219942h;
        k kVar2 = kVar instanceof View ? kVar : null;
        if (kVar2 != null) {
            kVar2.setOnTouchListener(d.f226085d);
        }
        b(R.color.BW_100_Alpha_0_5);
        a(false);
    }

    public final void a(boolean z16) {
        TextView textView = this.f226088c;
        if (textView != null) {
            if (z16) {
                oj.o0(textView.getPaint(), 0.8f);
            } else {
                textView.getPaint().setFakeBoldText(false);
                textView.getPaint().setStrokeWidth(0.0f);
            }
        }
    }

    public final void b(int i16) {
        TextView textView = this.f226088c;
        if (textView != null) {
            View view = this.f226086a.f219940f;
            o.d(view);
            textView.setTextColor(view.getContext().getResources().getColor(i16));
        }
    }

    public final void c(boolean z16) {
        ImageView imageView = this.f226089d;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(z16 ? 0 : 8);
    }
}
