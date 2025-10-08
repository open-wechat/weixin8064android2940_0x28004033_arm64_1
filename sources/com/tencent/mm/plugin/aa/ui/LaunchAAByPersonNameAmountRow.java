package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class LaunchAAByPersonNameAmountRow extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f68316d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f68317e;

    /* renamed from: f, reason: collision with root package name */
    public View f68318f;

    public LaunchAAByPersonNameAmountRow(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        ad.b(context).inflate(R.layout.bnj, (ViewGroup) this, true);
        this.f68316d = (TextView) findViewById(R.id.ove);
        this.f68317e = (TextView) findViewById(R.id.f39693sp);
        this.f68318f = findViewById(R.id.d0v);
    }

    public void b(String str, String str2, double d16) {
        TextView textView = this.f68316d;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getContext();
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strD = nt0.x1.d(str, str2);
        float textSize = this.f68316d.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strD, textSize));
        this.f68317e.setText(getContext().getString(R.string.f45690q, Double.valueOf(d16)));
    }

    public void setDividerVisible(boolean z16) {
        View view = this.f68318f;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/LaunchAAByPersonNameAmountRow", "setDividerVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/aa/ui/LaunchAAByPersonNameAmountRow", "setDividerVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public LaunchAAByPersonNameAmountRow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public LaunchAAByPersonNameAmountRow(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context);
    }
}
