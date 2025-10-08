package com.tencent.mm.plugin.webview.ui.tools.widget.input;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.smiley.d1;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMDotView;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import uk4.b0;
import uk4.c0;
import uk4.d0;
import uk4.v;
import uk4.w;

/* loaded from: classes13.dex */
public class WebViewSmileyPanel extends LinearLayout implements ViewPager.OnPageChangeListener, d0 {

    /* renamed from: d */
    public b0 f177162d;

    /* renamed from: e */
    public boolean f177163e;

    /* renamed from: f */
    public c0 f177164f;

    /* renamed from: g */
    public MMActivity f177165g;

    /* renamed from: h */
    public View f177166h;

    /* renamed from: i */
    public WebViewSmileyViewPager f177167i;

    /* renamed from: m */
    public MMDotView f177168m;

    /* renamed from: n */
    public boolean f177169n;

    public WebViewSmileyPanel(Context context) {
        super(context, null);
        this.f177163e = false;
        this.f177166h = null;
        this.f177167i = null;
        this.f177169n = true;
        this.f177165g = (MMActivity) getContext();
        c0 c0Var = new c0();
        this.f177164f = c0Var;
        c0Var.f373917b = getContext();
        this.f177164f.f373918c = this.f177162d;
    }

    public final void a() {
        boolean zJ;
        if (this.f177168m == null || (zJ = d2.j(getContext())) == this.f177169n) {
            return;
        }
        if (zJ) {
            this.f177168m.setPadding(0, 0, 0, getContext().getResources().getDimensionPixelSize(R.dimen.hx));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f177168m.getLayoutParams();
            layoutParams.bottomMargin = getContext().getResources().getDimensionPixelSize(R.dimen.w9);
            this.f177168m.setLayoutParams(layoutParams);
        } else {
            this.f177168m.setPadding(0, 0, 0, getContext().getResources().getDimensionPixelSize(R.dimen.hq));
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f177168m.getLayoutParams();
            layoutParams2.bottomMargin = 0;
            this.f177168m.setLayoutParams(layoutParams2);
        }
        this.f177169n = zJ;
    }

    public final c0 getManager() {
        return this.f177164f;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (this.f177163e) {
            super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(0, Integer.MIN_VALUE));
        } else if (d2.j(getContext())) {
            super.onMeasure(i16, i17);
        } else {
            super.onMeasure(i16, i17);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        int iCeil;
        v vVarB = this.f177164f.b(i16);
        w wVar = (w) vVarB;
        if (wVar.a() * wVar.b() < 1) {
            iCeil = 0;
        } else {
            iCeil = (int) Math.ceil((((d1) wVar.f373938b.a()).f182752c == null ? 0 : r2.size()) / (wVar.a() * wVar.b()));
        }
        int i17 = i16 - vVarB.f373939c;
        if (iCeil <= 1) {
            this.f177168m.setVisibility(4);
            return;
        }
        this.f177168m.setVisibility(0);
        this.f177168m.setDotCount(iCeil);
        this.f177168m.setSelectedDot(i17);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        a();
    }

    public void setOnTextOperationListener(b0 b0Var) {
        this.f177162d = b0Var;
        this.f177164f.f373918c = b0Var;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        if (i16 == 0) {
            this.f177163e = false;
        } else {
            this.f177163e = true;
        }
        super.setVisibility(i16);
        if (this.f177163e) {
            return;
        }
        this.f177165g.hideVKB();
        if (this.f177166h != null && getChildCount() > 0) {
            View view = this.f177166h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewSmileyPanel", "initShowState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewSmileyPanel", "initShowState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f177166h;
        if (view2 == null) {
            this.f177166h = View.inflate(a3.f181960a, R.layout.d_2, null);
        } else if (view2.getParent() != null) {
            ((ViewGroup) this.f177166h.getParent()).removeView(this.f177166h);
        }
        WebViewSmileyViewPager webViewSmileyViewPager = (WebViewSmileyViewPager) this.f177166h.findViewById(R.id.n10);
        this.f177167i = webViewSmileyViewPager;
        webViewSmileyViewPager.setOnPageChangeListener(this);
        this.f177167i.setPanelManager(this.f177164f);
        this.f177167i.setOnSizeChangedListener(this);
        MMDotView mMDotView = (MMDotView) this.f177166h.findViewById(R.id.n0x);
        this.f177168m = mMDotView;
        mMDotView.setDotCount(1);
        a();
        addView(this.f177166h, new LinearLayout.LayoutParams(-1, -1));
    }

    public WebViewSmileyPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f177163e = false;
        this.f177166h = null;
        this.f177167i = null;
        this.f177169n = true;
        this.f177165g = (MMActivity) getContext();
        c0 c0Var = new c0();
        this.f177164f = c0Var;
        c0Var.f373917b = getContext();
        this.f177164f.f373918c = this.f177162d;
    }
}
