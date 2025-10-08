package com.tencent.mm.plugin.brandservice.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.neattextview.textview.layout.NeatLayout;
import el1.e;
import el1.f;
import el1.g;
import el1.h;
import el1.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rb5.a;
import rb5.c;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB\u001b\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cB#\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u00a2\u0006\u0004\b\u001b\u0010\u001eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\n\u001a\u0004\u0018\u00010\tJ\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/plugin/brandservice/ui/widget/MPCollapseTextLayout;", "Landroid/widget/RelativeLayout;", "", "maxLines", "Loh5/f0;", "setMaxLines", "", "hide", "setCollapseButtonHideWhenExpanded", "Lcom/tencent/mm/ui/widget/MMNeat7extView;", "getContextTextView", "Landroid/widget/TextView;", "getCollapseButton", "", "collapseText", "setCollapseText", "expandText", "setExpandText", "enableExpand", "setEnableExpand", "", "content", "setContent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "el1/e", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MPCollapseTextLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public String f89215d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f89216e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f89217f;

    /* renamed from: g, reason: collision with root package name */
    public int f89218g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f89219h;

    /* renamed from: i, reason: collision with root package name */
    public MMNeat7extView f89220i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f89221m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f89222n;

    /* renamed from: o, reason: collision with root package name */
    public int f89223o;

    /* renamed from: p, reason: collision with root package name */
    public int f89224p;

    /* renamed from: q, reason: collision with root package name */
    public int f89225q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f89226r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f89227s;

    /* renamed from: t, reason: collision with root package name */
    public int f89228t;

    /* renamed from: u, reason: collision with root package name */
    public String f89229u;

    /* renamed from: v, reason: collision with root package name */
    public String f89230v;

    /* renamed from: w, reason: collision with root package name */
    public int f89231w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f89232x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPCollapseTextLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        o.g(context, "context");
        this.f89215d = "";
        this.f89218g = 5;
        this.f89229u = "";
        this.f89230v = "";
        this.f89219h = context;
        e(attributeSet);
    }

    public final void a(int i16) {
        if (this.f89227s) {
            TextView textView = this.f89221m;
            if (textView == null) {
                return;
            }
            textView.setMaxLines(i16);
            return;
        }
        MMNeat7extView mMNeat7extView = this.f89220i;
        if (mMNeat7extView != null) {
            mMNeat7extView.setMaxLines(i16);
        }
    }

    public final void b(int i16) {
        if (this.f89220i == null) {
            return;
        }
        this.f89216e = false;
        TextView textView = this.f89222n;
        if (textView != null) {
            textView.setText(this.f89230v);
        }
        boolean z16 = this.f89227s;
        MMNeat7extView mMNeat7extView = this.f89220i;
        a aVarI = mMNeat7extView != null ? mMNeat7extView.i(i16, Integer.MAX_VALUE) : null;
        float fI = aVarI != null ? ((c) aVarI).i(this.f89218g - 1) : 0.0f;
        if (c(fI, i16)) {
            if (z16) {
                post(new f(this));
            } else {
                MMNeat7extView mMNeat7extView2 = this.f89220i;
                if (mMNeat7extView2 != null) {
                    mMNeat7extView2.j(TextUtils.TruncateAt.END, 0.0f);
                }
            }
        } else {
            if (z16) {
                post(new h(this));
                return;
            }
            float fMax = (this.f89223o + this.f89225q) - Math.max(i16 - fI, 0.0f);
            MMNeat7extView mMNeat7extView3 = this.f89220i;
            if (mMNeat7extView3 != null) {
                mMNeat7extView3.j(TextUtils.TruncateAt.END, fMax);
            }
            post(new g(this));
        }
        TextView textView2 = this.f89222n;
        ViewGroup.LayoutParams layoutParams = textView2 != null ? textView2.getLayoutParams() : null;
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.removeRule(3);
            layoutParams2.addRule(12);
        }
    }

    public final boolean c(float f16, int i16) {
        TextView textView = this.f89222n;
        int measuredWidth = textView != null ? textView.getMeasuredWidth() : this.f89224p;
        this.f89223o = measuredWidth;
        float f17 = i16 - measuredWidth;
        if (this.f89227s) {
            f17 = (i16 * 3.0f) / 4.0f;
        }
        return f16 < f17;
    }

    public final void d(a aVar, int i16, int i17) {
        if (this.f89226r) {
            TextView textView = this.f89222n;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (aVar == null) {
            return;
        }
        this.f89216e = true;
        TextView textView2 = this.f89222n;
        if (textView2 != null) {
            textView2.setText(this.f89229u);
        }
        TextView textView3 = this.f89222n;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        float fI = aVar.i(i17 - 1);
        TextView textView4 = this.f89222n;
        ViewGroup.LayoutParams layoutParams = textView4 != null ? textView4.getLayoutParams() : null;
        boolean z16 = layoutParams instanceof RelativeLayout.LayoutParams;
        if (z16 && !c(fI, i16)) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.removeRule(12);
            layoutParams2.removeRule(3);
            layoutParams2.addRule(3, this.f89227s ? R.id.f40570ci3 : R.id.f40569ci2);
            return;
        }
        if (z16) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams3.removeRule(3);
            layoutParams3.addRule(12);
        }
    }

    public final void e(AttributeSet attributeSet) throws Resources.NotFoundException {
        setClipChildren(false);
        setClipToPadding(false);
        Context context = this.f89219h;
        View viewInflate = ad.b(context).inflate(R.layout.bob, this);
        this.f89220i = (MMNeat7extView) viewInflate.findViewById(R.id.f40569ci2);
        this.f89222n = (TextView) viewInflate.findViewById(R.id.c19);
        this.f89221m = (TextView) viewInflate.findViewById(R.id.f40570ci3);
        TextView textView = this.f89222n;
        if (textView != null) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        int iB = is4.a.b(context, 30);
        this.f89224p = iB;
        TextView textView2 = this.f89222n;
        if (textView2 != null) {
            iB = textView2.getMeasuredWidth();
        }
        this.f89223o = iB;
        this.f89228t = (int) (is4.a.g(context) * 2.5f);
        this.f89225q = getResources().getDimensionPixelSize(R.dimen.j_);
        String string = context.getResources().getString(R.string.al8);
        o.f(string, "getString(...)");
        this.f89229u = string;
        String string2 = context.getResources().getString(R.string.al_);
        o.f(string2, "getString(...)");
        this.f89230v = string2;
    }

    public final void f(CharSequence charSequence, boolean z16, boolean z17, e eVar) {
        TextView textView;
        MMNeat7extView mMNeat7extView = this.f89220i;
        a aVarI = mMNeat7extView != null ? mMNeat7extView.i(this.f89231w, Integer.MAX_VALUE) : null;
        if (eVar != null) {
            eVar.a(aVarI);
        }
        int i16 = aVarI != null ? ((NeatLayout) aVarI).L : 0;
        if (this.f89227s) {
            MMNeat7extView mMNeat7extView2 = this.f89220i;
            if (mMNeat7extView2 != null) {
                mMNeat7extView2.setVisibility(8);
            }
            TextView textView2 = this.f89221m;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.f89222n;
            if (textView3 != null) {
                textView3.setPadding(0, 0, 0, 0);
            }
        } else {
            MMNeat7extView mMNeat7extView3 = this.f89220i;
            if (mMNeat7extView3 != null) {
                mMNeat7extView3.setVisibility(0);
            }
            TextView textView4 = this.f89221m;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.f89222n;
            if (textView5 != null) {
                textView5.setPadding(0, 0, 0, this.f89228t);
            }
        }
        int i17 = this.f89218g;
        if (i16 <= i17) {
            a(Integer.MAX_VALUE);
            TextView textView6 = this.f89222n;
            if (textView6 == null) {
                return;
            }
            textView6.setVisibility(8);
            return;
        }
        if (!z16) {
            a(i17);
        }
        TextView textView7 = this.f89222n;
        if (textView7 != null) {
            textView7.setVisibility(0);
        }
        if (z16) {
            d(aVarI, this.f89231w, i16);
        } else {
            b(this.f89231w);
        }
        if (!z17 || (textView = this.f89222n) == null) {
            return;
        }
        textView.setOnClickListener(new i(this, i16, eVar));
    }

    /* renamed from: getCollapseButton, reason: from getter */
    public final TextView getF89222n() {
        return this.f89222n;
    }

    /* renamed from: getContextTextView, reason: from getter */
    public final MMNeat7extView getF89220i() {
        return this.f89220i;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        getMeasuredWidth();
        if (this.f89231w != getMeasuredWidth()) {
            this.f89231w = getMeasuredWidth();
            if (this.f89232x) {
                this.f89232x = false;
                f(this.f89215d, this.f89216e, this.f89217f, null);
            }
        }
    }

    public final void setCollapseButtonHideWhenExpanded(boolean z16) {
        this.f89226r = z16;
    }

    public final void setCollapseText(String collapseText) {
        o.g(collapseText, "collapseText");
        this.f89229u = collapseText;
    }

    public final void setContent(CharSequence content) throws Exception {
        o.g(content, "content");
        if (!this.f89215d.equals(content) || this.f89216e || this.f89217f) {
            this.f89215d = content.toString();
            MMNeat7extView mMNeat7extView = this.f89220i;
            if (mMNeat7extView != null) {
                mMNeat7extView.setMaxLines(this.f89218g);
            }
            MMNeat7extView mMNeat7extView2 = this.f89220i;
            if (mMNeat7extView2 != null) {
                mMNeat7extView2.b(content);
            }
            TextView textView = this.f89221m;
            if (textView != null) {
                textView.setMaxLines(this.f89218g);
            }
            TextView textView2 = this.f89221m;
            if (textView2 != null) {
                textView2.setText(content);
            }
            MMNeat7extView mMNeat7extView3 = this.f89220i;
            this.f89227s = mMNeat7extView3 != null ? mMNeat7extView3.f201801e : false;
            this.f89216e = false;
            this.f89217f = false;
            if (this.f89231w == 0) {
                this.f89232x = true;
            } else {
                this.f89232x = false;
                f(content, false, false, null);
            }
        }
    }

    public final void setEnableExpand(boolean z16) {
        this.f89217f = z16;
    }

    public final void setExpandText(String expandText) {
        o.g(expandText, "expandText");
        this.f89230v = expandText;
    }

    public final void setMaxLines(int i16) {
        this.f89218g = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPCollapseTextLayout(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f89215d = "";
        this.f89218g = 5;
        this.f89229u = "";
        this.f89230v = "";
        this.f89219h = context;
        e(attributeSet);
    }
}
