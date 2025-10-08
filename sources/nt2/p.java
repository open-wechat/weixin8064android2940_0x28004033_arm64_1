package nt2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public final class p {

    /* renamed from: a */
    public final ea.i f314634a;

    /* renamed from: b */
    public final int f314635b;

    /* renamed from: c */
    public final int f314636c;

    /* renamed from: d */
    public final String f314637d;

    /* renamed from: e */
    public final TextView f314638e;

    public p(Context context, ea.i tab, int i16, int i17, String titleName) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tab, "tab");
        kotlin.jvm.internal.o.g(titleName, "titleName");
        this.f314634a = tab;
        this.f314635b = i16;
        this.f314636c = i17;
        this.f314637d = titleName;
        tab.f219935a = this;
        View viewInflate = ad.b(context).inflate(R.layout.cqp, (ViewGroup) null);
        tab.e(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.n6j);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f314638e = textView;
        textView.setText(titleName);
        oj.p0(textView.getPaint());
    }

    public final void a(boolean z16) {
        int i16 = z16 ? R.color.BW_F_Alpha_0_8 : R.color.BW_100_Alpha_0_5;
        TextView textView = this.f314638e;
        textView.setTextColor(is4.a.d(textView.getContext(), i16));
    }

    public String toString() {
        return "abItem(tabType=" + this.f314635b + ", tabIndex=" + this.f314636c + ", titleName='" + this.f314637d + "')";
    }
}
