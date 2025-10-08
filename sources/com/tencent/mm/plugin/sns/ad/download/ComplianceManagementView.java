package com.tencent.mm.plugin.sns.ad.download;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import cr3.a;
import cr3.k;
import cr3.n;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y45.m;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\b\"\u0010#B#\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010$\u001a\u00020\u0002\u00a2\u0006\u0004\b\"\u0010%J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/download/ComplianceManagementView;", "Landroid/widget/FrameLayout;", "", "width", "Loh5/f0;", "setContentWidth", "Landroid/view/View;", "e", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "contentView", "Landroid/widget/TextView;", "f", "Landroid/widget/TextView;", "getMComplianceTv", "()Landroid/widget/TextView;", "setMComplianceTv", "(Landroid/widget/TextView;)V", "mComplianceTv", "Lcr3/a;", "g", "Lcr3/a;", "getMAdCheckDownloadAppInfo", "()Lcr3/a;", "setMAdCheckDownloadAppInfo", "(Lcr3/a;)V", "mAdCheckDownloadAppInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ComplianceManagementView extends FrameLayout {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f152885h = 0;

    /* renamed from: d, reason: collision with root package name */
    public final String f152886d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public View contentView;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public TextView mComplianceTv;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public a mAdCheckDownloadAppInfo;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ComplianceManagementView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a(SpannableStringBuilder spannableStringBuilder, Drawable drawable) {
        SnsMethodCalculate.markStartTimeMs("appendDivider", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        m mVar = new m(drawable, 2);
        spannableStringBuilder.append("  ");
        spannableStringBuilder.append("@");
        spannableStringBuilder.setSpan(mVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append("  ");
        SnsMethodCalculate.markEndTimeMs("appendDivider", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
    }

    public final boolean b(String str, SpannableStringBuilder spannableStringBuilder, Drawable drawable, boolean z16, String str2) {
        SnsMethodCalculate.markStartTimeMs("appendLinkStr", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        if (!(str == null || str.length() == 0)) {
            n nVar = new n(this, str);
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) str2);
            spannableStringBuilder.setSpan(nVar, length, spannableStringBuilder.length(), 17);
            a(spannableStringBuilder, drawable);
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("appendLinkStr", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        return z16;
    }

    public final void c(a aVar) {
        boolean z16;
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("refreshUIbyInfo", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        if (!k.f205599h.c(aVar)) {
            SnsMethodCalculate.markEndTimeMs("refreshUIbyInfo", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
            return;
        }
        this.mAdCheckDownloadAppInfo = aVar;
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable drawableE = gk.e(getContext(), R.raw.ad_divider, getContext().getResources().getColor(R.color.BW_0_Alpha_0_5));
            drawableE.setBounds(0, 0, is4.a.b(getContext(), 1), is4.a.b(getContext(), 12));
            String strE = aVar != null ? aVar.e() : null;
            if (strE == null || strE.length() == 0) {
                z16 = false;
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(getContext().getString(R.string.f46566zg));
                sb6.append(aVar != null ? aVar.e() : null);
                spannableStringBuilder.append((CharSequence) sb6.toString());
                a(spannableStringBuilder, drawableE);
                z16 = true;
            }
            String strO = aVar != null ? aVar.o() : null;
            if (!(strO == null || strO.length() == 0)) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(getContext().getString(R.string.md8));
                sb7.append(aVar != null ? aVar.o() : null);
                spannableStringBuilder.append((CharSequence) sb7.toString());
                a(spannableStringBuilder, drawableE);
                z16 = true;
            }
            String strF = aVar != null ? aVar.f() : null;
            if (!(strF == null || strF.length() == 0)) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(getContext().getString(R.string.dm_));
                sb8.append(aVar != null ? aVar.f() : null);
                spannableStringBuilder.append((CharSequence) sb8.toString());
                a(spannableStringBuilder, drawableE);
                z16 = true;
            }
            String strH = aVar != null ? aVar.h() : null;
            if (!(strH == null || strH.length() == 0)) {
                if (!x8.D0(aVar != null ? aVar.h() : null, aVar != null ? aVar.f() : null)) {
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append(getContext().getString(R.string.bqi));
                    sb9.append(aVar != null ? aVar.h() : null);
                    spannableStringBuilder.append((CharSequence) sb9.toString());
                    a(spannableStringBuilder, drawableE);
                    z16 = true;
                }
            }
            String strM = aVar != null ? aVar.m() : null;
            if (strM == null || strM.length() == 0) {
                z17 = z16;
            } else {
                StringBuilder sb10 = new StringBuilder();
                sb10.append(getContext().getString(R.string.f46508q2));
                sb10.append(aVar != null ? aVar.m() : null);
                spannableStringBuilder.append((CharSequence) sb10.toString());
                a(spannableStringBuilder, drawableE);
                z17 = true;
            }
            if (b(aVar != null ? aVar.a() : null, spannableStringBuilder, drawableE, b(aVar != null ? aVar.g() : null, spannableStringBuilder, drawableE, b(aVar != null ? aVar.b() : null, spannableStringBuilder, drawableE, z17, getContext().getString(R.string.f46341t3)), getContext().getString(R.string.if_res_0x7f1001db)), getContext().getString(R.string.i_))) {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 3, spannableStringBuilder.length());
            }
            TextView textView = this.mComplianceTv;
            if (textView != null) {
                textView.setText(spannableStringBuilder);
            }
            TextView textView2 = this.mComplianceTv;
            if (textView2 != null) {
                textView2.setTextSize(1, is4.a.q(getContext()) * 10.0f);
            }
            TextView textView3 = this.mComplianceTv;
            if (textView3 != null) {
                textView3.setOnTouchListener(new w0(getContext()));
            }
        } catch (Throwable th6) {
            m2.e(this.f152886d, "refreshUI" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("refreshUIbyInfo", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
    }

    public final View getContentView() {
        SnsMethodCalculate.markStartTimeMs("getContentView", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        View view = this.contentView;
        SnsMethodCalculate.markEndTimeMs("getContentView", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        return view;
    }

    public final a getMAdCheckDownloadAppInfo() {
        SnsMethodCalculate.markStartTimeMs("getMAdCheckDownloadAppInfo", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        a aVar = this.mAdCheckDownloadAppInfo;
        SnsMethodCalculate.markEndTimeMs("getMAdCheckDownloadAppInfo", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        return aVar;
    }

    public final TextView getMComplianceTv() {
        SnsMethodCalculate.markStartTimeMs("getMComplianceTv", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        TextView textView = this.mComplianceTv;
        SnsMethodCalculate.markEndTimeMs("getMComplianceTv", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        return textView;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        SnsMethodCalculate.markStartTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        super.onFinishInflate();
        this.contentView = findViewById(R.id.g6z);
        this.mComplianceTv = (TextView) findViewById(R.id.q0m);
        SnsMethodCalculate.markEndTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
    }

    public final void setContentView(View view) {
        SnsMethodCalculate.markStartTimeMs("setContentView", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        this.contentView = view;
        SnsMethodCalculate.markEndTimeMs("setContentView", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
    }

    public final void setContentWidth(int i16) {
        SnsMethodCalculate.markStartTimeMs("setContentWidth", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        View view = this.contentView;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = i16;
        }
        View view2 = this.contentView;
        if (view2 != null) {
            view2.setLayoutParams(layoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("setContentWidth", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
    }

    public final void setMAdCheckDownloadAppInfo(a aVar) {
        SnsMethodCalculate.markStartTimeMs("setMAdCheckDownloadAppInfo", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        this.mAdCheckDownloadAppInfo = aVar;
        SnsMethodCalculate.markEndTimeMs("setMAdCheckDownloadAppInfo", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
    }

    public final void setMComplianceTv(TextView textView) {
        SnsMethodCalculate.markStartTimeMs("setMComplianceTv", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        this.mComplianceTv = textView;
        SnsMethodCalculate.markEndTimeMs("setMComplianceTv", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComplianceManagementView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f152886d = "ComplianceManagementView";
    }
}
