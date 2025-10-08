package fh2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a */
    public final Context f229320a;

    /* renamed from: b */
    public final ea.i f229321b;

    /* renamed from: c */
    public int f229322c;

    /* renamed from: d */
    public final TextView f229323d;

    public a(d dVar, Context context, ea.i tab, boolean z16) {
        o.g(context, "context");
        o.g(tab, "tab");
        this.f229320a = context;
        this.f229321b = tab;
        tab.f219935a = this;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c7_, (ViewGroup) tab.f219942h, false);
        tab.e(viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R.id.nuw);
        this.f229323d = textView;
        if (textView != null) {
            View view = tab.f219940f;
            o.d(view);
            textView.setTextColor(view.getContext().getResources().getColor(z16 ? R.color.BW_0_Alpha_0_5_Night_Mode : R.color.jj));
        }
    }

    public final void a(boolean z16) {
        TextView textView = this.f229323d;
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
