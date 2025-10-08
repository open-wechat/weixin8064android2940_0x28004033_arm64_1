package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class CollapsibleTextView extends X2CLinearLayout {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f156521y = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f156522d;

    /* renamed from: e, reason: collision with root package name */
    public Context f156523e;

    /* renamed from: f, reason: collision with root package name */
    public SnsPostDescPreloadTextView f156524f;

    /* renamed from: g, reason: collision with root package name */
    public SnsTextView f156525g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f156526h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f156527i;

    /* renamed from: m, reason: collision with root package name */
    public String f156528m;

    /* renamed from: n, reason: collision with root package name */
    public String f156529n;

    /* renamed from: o, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f156530o;

    /* renamed from: p, reason: collision with root package name */
    public HashMap f156531p;

    /* renamed from: q, reason: collision with root package name */
    public String f156532q;

    /* renamed from: r, reason: collision with root package name */
    public String f156533r;

    /* renamed from: s, reason: collision with root package name */
    public int f156534s;

    /* renamed from: t, reason: collision with root package name */
    public vs f156535t;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.ui.span.a f156536u;

    /* renamed from: v, reason: collision with root package name */
    public int f156537v;

    /* renamed from: w, reason: collision with root package name */
    public View.OnClickListener f156538w;

    /* renamed from: x, reason: collision with root package name */
    public final Runnable f156539x;

    public CollapsibleTextView(Context context) {
        super(context);
        this.f156522d = false;
        this.f156527i = true;
        this.f156530o = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f156534s = 0;
        this.f156539x = new s1(this);
        this.f156523e = context;
        d();
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        this.f156528m = this.f156523e.getString(R.string.j_3);
        this.f156529n = this.f156523e.getString(R.string.j_2);
        if (b04.a.f10577a.a()) {
            SnsMethodCalculate.markStartTimeMs("inflateXml", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
            setPadding(0, -3, 0, 0);
            setOrientation(1);
            SnsTextView snsTextView = new SnsTextView(this.f156523e);
            this.f156525g = snsTextView;
            snsTextView.setId(R.id.cuu);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            int iB = is4.a.b(this.f156523e, 1);
            layoutParams.topMargin = iB;
            layoutParams.gravity = 16;
            int i16 = iB * 2;
            int i17 = iB * 3;
            this.f156525g.setPadding(i16, i17, i16, i17);
            this.f156525g.setMaxLines(1);
            this.f156525g.setTextColor(is4.a.d(this.f156523e, R.color.a0c));
            this.f156525g.setTextSize(0, is4.a.p(this.f156523e, R.dimen.f36708ia));
            this.f156525g.setBackground(is4.a.i(this.f156523e, R.drawable.b26));
            addView(this.f156525g, layoutParams);
            SnsPostDescPreloadTextView snsPostDescPreloadTextView = new SnsPostDescPreloadTextView(this.f156523e);
            this.f156524f = snsPostDescPreloadTextView;
            snsPostDescPreloadTextView.setId(R.id.cut);
            this.f156524f.setBackground(is4.a.i(this.f156523e, R.drawable.b2i));
            this.f156524f.setTextColor(is4.a.d(this.f156523e, R.color.a0c));
            this.f156524f.f64482d.k(0, is4.a.p(this.f156523e, R.dimen.f36708ia));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.topMargin = iB;
            layoutParams2.gravity = 16;
            addView(this.f156524f, layoutParams2);
            TextView textView = new TextView(this.f156523e);
            this.f156526h = textView;
            textView.setId(R.id.cup);
            this.f156526h.setBackground(is4.a.i(this.f156523e, R.drawable.b1h));
            this.f156526h.setGravity(17);
            this.f156526h.setMaxLines(1);
            this.f156526h.setTextColor(is4.a.d(this.f156523e, R.color.f36137vo));
            this.f156526h.setTextSize(0, is4.a.p(this.f156523e, R.dimen.f36708ia));
            this.f156525g.setTextSize(0, is4.a.p(this.f156523e, R.dimen.f36708ia));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.topMargin = iB * 4;
            addView(this.f156526h, layoutParams3);
            this.f156526h.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("inflateXml", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        } else {
            View viewInflate = com.tencent.mm.ui.ad.b(this.f156523e).inflate(R.layout.f44738yx, this);
            viewInflate.setPadding(0, -3, 0, 0);
            this.f156524f = (SnsPostDescPreloadTextView) viewInflate.findViewById(R.id.cut);
            this.f156526h = (TextView) viewInflate.findViewById(R.id.cup);
            this.f156525g = (SnsTextView) viewInflate.findViewById(R.id.cuu);
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
    }

    public void e(int i16, CharSequence charSequence, TextView.BufferType bufferType, HashMap map, String str, String str2, pp ppVar, String str3, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setText", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        this.f156523e = ppVar.f160251i;
        this.f156531p = map;
        this.f156522d = z16;
        this.f156532q = str;
        this.f156533r = str2;
        this.f156534s = i16;
        this.f156524f.setCollapseibleMap(map);
        this.f156524f.setIsAd(z16);
        this.f156528m = this.f156523e.getString(R.string.j_3);
        this.f156529n = this.f156523e.getString(R.string.j_2);
        this.f156525g.setOriginText(str3);
        fm fmVar = new fm(this.f156533r, this.f156532q, false, false, 1);
        fmVar.f158581f = this.f156535t.f160870x;
        if (i16 == 0) {
            this.f156524f.setText(charSequence);
            this.f156525g.setVisibility(8);
            this.f156526h.setVisibility(0);
            this.f156524f.setVisibility(0);
            com.tencent.mm.pluginsdk.ui.span.w0 w0Var = new com.tencent.mm.pluginsdk.ui.span.w0(this.f156523e);
            w0Var.f180838q = new View.OnLongClickListener() { // from class: com.tencent.mm.plugin.sns.ui.CollapsibleTextView$$a
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i17 = CollapsibleTextView.f156521y;
                    CollapsibleTextView collapsibleTextView = this.f156540d;
                    collapsibleTextView.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/sns/ui/CollapsibleTextView", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", collapsibleTextView, array);
                    SnsMethodCalculate.markStartTimeMs("lambda$setText$0", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view);
                    Object[] array2 = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/sns/ui/CollapsibleTextView", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", collapsibleTextView, array2);
                    collapsibleTextView.f156524f.performLongClick();
                    ie0.a.i(false, collapsibleTextView, "com/tencent/mm/plugin/sns/ui/CollapsibleTextView", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                    SnsMethodCalculate.markEndTimeMs("lambda$setText$0", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
                    ie0.a.i(false, collapsibleTextView, "com/tencent/mm/plugin/sns/ui/CollapsibleTextView", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                    return false;
                }
            };
            com.tencent.mm.pluginsdk.ui.span.a aVar = this.f156536u;
            int i17 = this.f156537v;
            w0Var.f180835n = aVar;
            w0Var.f180836o = i17;
            w0Var.f180837p = 30;
            w0Var.f180840s = new r1(this);
            this.f156524f.setOnTouchListener(w0Var);
            this.f156524f.setTag(fmVar);
            if (map.get(str) == null) {
                this.f156527i = false;
                this.f156526h.setVisibility(8);
                this.f156524f.setMaxLines(8);
                SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
                return;
            }
            this.f156527i = true;
            int iIntValue = ((Integer) map.get(str)).intValue();
            if (iIntValue == 0) {
                this.f156526h.setVisibility(8);
                SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
                return;
            } else {
                if (iIntValue == 1) {
                    this.f156524f.setMaxLines(6);
                    this.f156526h.setVisibility(0);
                    this.f156526h.setText(this.f156528m);
                    SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
                    return;
                }
                if (iIntValue == 2) {
                    this.f156524f.setMaxLines(Integer.MAX_VALUE);
                    this.f156526h.setVisibility(0);
                    this.f156526h.setText(this.f156529n);
                }
            }
        } else {
            this.f156525g.setText(charSequence, bufferType);
            this.f156525g.setTag(fmVar);
            this.f156525g.setVisibility(0);
            this.f156526h.setVisibility(8);
            this.f156524f.setVisibility(8);
            this.f156525g.setOnClickListener(ppVar.f160248f.G);
        }
        SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
    }

    public int getSpreadHeight() {
        SnsMethodCalculate.markStartTimeMs("getSpreadHeight", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollapsibleTextView", "count:" + this.f156524f.getLineCount() + "  height:" + this.f156524f.getLineHeight(), null);
        int lineCount = (this.f156524f.getLineCount() + (-7)) * this.f156524f.getLineHeight();
        SnsMethodCalculate.markEndTimeMs("getSpreadHeight", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        return lineCount;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        super.onLayout(z16, i16, i17, i18, i19);
        if (this.f156534s == 0 && !this.f156522d) {
            if (this.f156527i) {
                SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
                return;
            }
            this.f156527i = true;
            if (this.f156524f.getLineCount() <= 7) {
                this.f156531p.put(this.f156532q, 0);
            } else {
                this.f156531p.put(this.f156532q, 1);
                this.f156530o.post(this.f156539x);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
    }

    @Override // android.view.View
    public void setClickable(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setClickable", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        this.f156526h.setClickable(z16);
        this.f156525g.setClickable(z16);
        this.f156524f.setClickable(z16);
        super.setClickable(z16);
        SnsMethodCalculate.markEndTimeMs("setClickable", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
    }

    public void setContentTextColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setContentTextColor", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        this.f156524f.setTextColor(i16);
        SnsMethodCalculate.markEndTimeMs("setContentTextColor", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
    }

    @Override // android.view.View
    public void setLongClickable(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setLongClickable", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        this.f156526h.setLongClickable(z16);
        this.f156525g.setLongClickable(z16);
        this.f156524f.setLongClickable(z16);
        super.setLongClickable(z16);
        SnsMethodCalculate.markEndTimeMs("setLongClickable", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
    }

    public void setOnNormalClickListener(View.OnClickListener onClickListener) {
        SnsMethodCalculate.markStartTimeMs("setOnNormalClickListener", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        this.f156538w = onClickListener;
        SnsMethodCalculate.markEndTimeMs("setOnNormalClickListener", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
    }

    public void setOpClickListener(View.OnClickListener onClickListener) {
        SnsMethodCalculate.markStartTimeMs("setOpClickListener", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        TextView textView = this.f156526h;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        }
        setOnClickListener(onClickListener);
        SnsMethodCalculate.markEndTimeMs("setOpClickListener", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
    }

    public void setShrinkOrSpreadListener(com.tencent.mm.plugin.sns.ui.widget.b3 b3Var) {
        SnsMethodCalculate.markStartTimeMs("setShrinkOrSpreadListener", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
        SnsPostDescPreloadTextView snsPostDescPreloadTextView = this.f156524f;
        if (snsPostDescPreloadTextView != null) {
            snsPostDescPreloadTextView.setShrinkOrSpreadListener(b3Var);
        }
        SnsMethodCalculate.markEndTimeMs("setShrinkOrSpreadListener", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
    }

    public CollapsibleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156522d = false;
        this.f156527i = true;
        this.f156530o = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f156534s = 0;
        this.f156539x = new s1(this);
        this.f156523e = context;
        d();
    }
}
