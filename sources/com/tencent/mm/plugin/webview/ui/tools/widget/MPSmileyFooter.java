package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public class MPSmileyFooter extends InputPanelLinearLayout {

    /* renamed from: f, reason: collision with root package name */
    public final Context f176876f;

    /* renamed from: g, reason: collision with root package name */
    public ChatFooterPanel f176877g;

    /* renamed from: h, reason: collision with root package name */
    public MMEditText f176878h;

    /* renamed from: i, reason: collision with root package name */
    public WeImageView f176879i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f176880m;

    /* renamed from: n, reason: collision with root package name */
    public int f176881n;

    /* renamed from: o, reason: collision with root package name */
    public int f176882o;

    /* renamed from: p, reason: collision with root package name */
    public int f176883p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f176884q;

    /* renamed from: r, reason: collision with root package name */
    public MMActivity f176885r;

    public MPSmileyFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f176878h = null;
        this.f176881n = -1;
        this.f176882o = 0;
        this.f176883p = 0;
        this.f176884q = false;
        this.f176876f = context;
    }

    public static void b(MPSmileyFooter mPSmileyFooter) {
        if (mPSmileyFooter.f176877g.getVisibility() != 8) {
            mPSmileyFooter.f176878h.requestFocus();
            mPSmileyFooter.f176877g.h();
            mPSmileyFooter.f176877g.setVisibility(8);
            mPSmileyFooter.getActivity().showVKB();
            mPSmileyFooter.f176879i.setImageResource(mPSmileyFooter.c(R.attr.f35037d7));
            return;
        }
        mPSmileyFooter.getActivity().hideVKB();
        mPSmileyFooter.f176877g.i();
        if (com.tencent.mm.sdk.platformtools.d2.e(mPSmileyFooter.f176876f) != 2 || !mPSmileyFooter.f176884q) {
            mPSmileyFooter.e();
        }
        mPSmileyFooter.f176877g.setVisibility(0);
        mPSmileyFooter.f176878h.requestFocus();
        mPSmileyFooter.f176879i.setImageResource(mPSmileyFooter.c(R.attr.f35036d6));
    }

    private MMActivity getActivity() {
        if (this.f176885r == null) {
            Context baseContext = this.f176876f;
            if (baseContext instanceof MMActivity) {
                this.f176885r = (MMActivity) baseContext;
            } else {
                while (!(baseContext instanceof MMActivity) && (baseContext instanceof ContextWrapper)) {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
                this.f176885r = (MMActivity) baseContext;
            }
        }
        return this.f176885r;
    }

    @Override // com.tencent.mm.ui.widget.InputPanelLinearLayout, y45.v
    public void C2(boolean z16, int i16) {
        super.C2(z16, i16);
        if (this.f176882o == i16 || i16 == 0) {
            return;
        }
        this.f176882o = i16;
        eo.w.m(getContext(), i16);
        e();
    }

    public final int c(int i16) {
        TypedValue typedValue = new TypedValue();
        this.f176876f.getTheme().resolveAttribute(i16, typedValue, true);
        return typedValue.resourceId;
    }

    public boolean d() {
        return this.f176877g.getVisibility() == 0;
    }

    public final void e() {
        ViewGroup.LayoutParams layoutParams = this.f176880m.getLayoutParams();
        layoutParams.height = this.f176882o + this.f176883p;
        this.f176880m.setLayoutParams(layoutParams);
        int iG = com.tencent.mm.sdk.platformtools.d2.g(getContext());
        this.f176877g.setPortHeightPx(iG);
        this.f176877g.b();
        ViewGroup.LayoutParams layoutParams2 = this.f176877g.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = iG;
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f176877g != null) {
            e();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = this.f176881n;
        if (i26 >= i19) {
            i19 = i26;
        }
        this.f176881n = i19;
    }

    public void setExtraAddHeight(int i16) {
        this.f176883p = i16;
    }

    public void setFobbidenWhenLandscape(boolean z16) {
        this.f176884q = z16;
    }

    public void setMMEditText(MMEditText mMEditText) {
        this.f176878h = mMEditText;
        mMEditText.setOnClickListener(new p4(this));
        mMEditText.setOnEditorActionListener(new q4(this));
    }

    public void setSmileHeight(int i16) {
        ViewGroup.LayoutParams layoutParams = this.f176880m.getLayoutParams();
        layoutParams.height = i16;
        this.f176880m.setLayoutParams(layoutParams);
        int iG = com.tencent.mm.sdk.platformtools.d2.g(getContext());
        this.f176877g.setPortHeightPx(iG);
        this.f176877g.getClass();
        ViewGroup.LayoutParams layoutParams2 = this.f176877g.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = iG;
        }
    }
}
