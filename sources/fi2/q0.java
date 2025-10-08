package fi2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f229575a;

    /* renamed from: b, reason: collision with root package name */
    public final ea.i f229576b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f229577c;

    /* renamed from: d, reason: collision with root package name */
    public final View f229578d;

    /* renamed from: e, reason: collision with root package name */
    public int f229579e;

    public q0(Context context, ea.i tab) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tab, "tab");
        this.f229575a = context;
        this.f229576b = tab;
        tab.f219935a = this;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c6k, (ViewGroup) tab.f219942h, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f229578d = viewInflate;
        this.f229577c = (TextView) viewInflate.findViewById(R.id.o5c);
        tab.e(viewInflate);
    }

    public final void a(boolean z16) {
        TextView textView = this.f229577c;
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
