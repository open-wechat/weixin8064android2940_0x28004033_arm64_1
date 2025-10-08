package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public final class e7 {

    /* renamed from: a, reason: collision with root package name */
    public final ea.i f181150a;

    /* renamed from: b, reason: collision with root package name */
    public final int f181151b;

    /* renamed from: c, reason: collision with root package name */
    public final int f181152c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f181153d;

    public e7(Context context, ea.i tab, int i16, int i17, String titleName) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tab, "tab");
        kotlin.jvm.internal.o.g(titleName, "titleName");
        this.f181150a = tab;
        this.f181151b = i16;
        this.f181152c = i17;
        tab.f219935a = this;
        View viewInflate = ad.b(context).inflate(R.layout.aq9, (ViewGroup) null);
        tab.e(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.nuw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f181153d = textView;
        textView.setText(titleName);
        viewInflate.setContentDescription(titleName);
        oj.p0(textView.getPaint());
    }

    public final void a(boolean z16) {
        int i16 = z16 ? R.color.FG_0 : R.color.FG_1;
        TextView textView = this.f181153d;
        textView.setTextColor(is4.a.d(textView.getContext(), i16));
    }

    public String toString() {
        return "TabItem(tabType=" + this.f181152c + ", tabIndex=" + this.f181151b + ')';
    }
}
