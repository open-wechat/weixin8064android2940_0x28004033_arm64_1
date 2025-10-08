package ou3;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import pw3.l0;
import pw3.x0;
import rg0.j1;
import tw4.u7;
import vr.v1;

/* loaded from: classes4.dex */
public class i implements mu3.i, PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final Context f322532d;

    /* renamed from: e */
    public pu3.b f322533e;

    /* renamed from: f */
    public View f322534f;

    /* renamed from: g */
    public final h f322535g;

    /* renamed from: h */
    public final mu3.a f322536h;

    /* renamed from: i */
    public com.tencent.mm.plugin.sns.ui.listener.i f322537i;

    /* renamed from: m */
    public final Set f322538m = new HashSet();

    /* renamed from: n */
    public int f322539n;

    public i(Context context) {
        this.f322532d = context;
        mu3.a aVar = new mu3.a();
        this.f322536h = aVar;
        this.f322535g = new h(context, aVar, this);
        this.f322539n = context.getResources().getDimensionPixelOffset(R.dimen.a_c);
        if (context instanceof SnsCommentDetailUI) {
            SnsMethodCalculate.markStartTimeMs("setSource", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            aVar.f307126c = 1;
            SnsMethodCalculate.markEndTimeMs("setSource", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        }
    }

    @Override // mu3.i
    public void a() {
        SnsMethodCalculate.markStartTimeMs("cleanReasonIds", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        m2.j("FeedbackNewStylePromptManager", "cleanReasonIds", null);
        Set set = this.f322538m;
        if (set != null) {
            ((HashSet) set).clear();
        }
        SnsMethodCalculate.markEndTimeMs("cleanReasonIds", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
    }

    @Override // mu3.i
    public void b(View view, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onAction", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        try {
            if (i16 == 5) {
                h(view, obj);
            } else {
                if (i16 == 3) {
                    g();
                } else if (i16 == 4) {
                    i(view, obj);
                }
                g0.INSTANCE.y(1962, i16 + 10);
            }
        } catch (Throwable unused) {
            m2.e("FeedbackNewStylePromptManager", "onAction failed : actionId = " + i16, null);
        }
        SnsMethodCalculate.markEndTimeMs("onAction", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
    }

    public final int c(Rect rect, Rect rect2, View view) {
        SnsMethodCalculate.markStartTimeMs("adjustWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        m2.j("FeedbackNewStylePromptManager", "adjustWindowPosition, anchorRect=" + rect + ", windowsRect=" + rect2, null);
        view.measure(View.MeasureSpec.makeMeasureSpec(this.f322539n, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = view.getMeasuredHeight();
        if (rect.bottom + measuredHeight <= rect2.height()) {
            SnsMethodCalculate.markEndTimeMs("adjustWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
            return 0;
        }
        int i16 = -(measuredHeight + rect.height());
        SnsMethodCalculate.markEndTimeMs("adjustWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        return i16;
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("dismissWindow", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        m2.j("FeedbackNewStylePromptManager", "dismissWindow", null);
        pu3.b bVar = this.f322533e;
        if (bVar != null) {
            bVar.dismiss();
        }
        SnsMethodCalculate.markEndTimeMs("dismissWindow", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
    }

    @Override // mu3.i
    public void dismiss() {
        SnsMethodCalculate.markStartTimeMs("dismiss", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        d();
        SnsMethodCalculate.markEndTimeMs("dismiss", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
    }

    public final void e() {
        String str;
        int i16;
        String str2;
        String str3;
        int i17;
        int i18;
        int i19;
        int i26;
        int i27;
        int i28;
        FrameLayout frameLayout;
        String str4 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager";
        SnsMethodCalculate.markStartTimeMs("ensurePopupWindow", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        if (this.f322533e == null) {
            SnsMethodCalculate.markStartTimeMs("buildLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder");
            Context context = this.f322532d;
            if (context == null) {
                SnsMethodCalculate.markEndTimeMs("buildLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder");
                str2 = "ensurePopupWindow";
                str3 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager";
                frameLayout = null;
            } else {
                j jVar = new j();
                FrameLayout frameLayout2 = new FrameLayout(context);
                er3.a.i();
                if (frameLayout2.getLayoutParams() == null) {
                    er3.a.l();
                    frameLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                    layoutParams.width = -1;
                    frameLayout2.setLayoutParams(layoutParams);
                }
                er3.a.l();
                if (frameLayout2.getLayoutParams() == null) {
                    er3.a.l();
                    frameLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                    layoutParams2.height = -2;
                    frameLayout2.setLayoutParams(layoutParams2);
                }
                SnsMethodCalculate.markStartTimeMs("setMRootView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                SnsMethodCalculate.markEndTimeMs("setMRootView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                LinearLayout linearLayout = new LinearLayout(frameLayout2.getContext());
                frameLayout2.addView(linearLayout);
                er3.a.l();
                if (linearLayout.getLayoutParams() == null) {
                    er3.a.l();
                    linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
                    layoutParams3.width = -2;
                    linearLayout.setLayoutParams(layoutParams3);
                }
                er3.a.l();
                if (linearLayout.getLayoutParams() == null) {
                    er3.a.l();
                    linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams4 = linearLayout.getLayoutParams();
                    layoutParams4.height = -2;
                    linearLayout.setLayoutParams(layoutParams4);
                }
                er3.a.j();
                linearLayout.setOrientation(1);
                int iG = er3.a.g();
                ViewGroup.LayoutParams layoutParams5 = linearLayout.getLayoutParams();
                LinearLayout.LayoutParams layoutParams6 = layoutParams5 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams5 : null;
                if (layoutParams6 != null) {
                    layoutParams6.gravity = iG;
                } else {
                    ViewGroup.LayoutParams layoutParams7 = linearLayout.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams8 = layoutParams7 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams7 : null;
                    if (layoutParams8 != null) {
                        layoutParams8.gravity = iG;
                    }
                }
                WeImageView weImageView = new WeImageView(linearLayout.getContext());
                linearLayout.addView(weImageView);
                int iA = er3.b.a(15);
                if (weImageView.getLayoutParams() == null) {
                    er3.a.l();
                    weImageView.setLayoutParams(new ViewGroup.MarginLayoutParams(iA, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams9 = weImageView.getLayoutParams();
                    layoutParams9.width = iA;
                    weImageView.setLayoutParams(layoutParams9);
                }
                int iA2 = er3.b.a(6);
                if (weImageView.getLayoutParams() == null) {
                    er3.a.l();
                    weImageView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, iA2));
                } else {
                    ViewGroup.LayoutParams layoutParams10 = weImageView.getLayoutParams();
                    layoutParams10.height = iA2;
                    weImageView.setLayoutParams(layoutParams10);
                }
                int iG2 = er3.a.g();
                ViewGroup.LayoutParams layoutParams11 = weImageView.getLayoutParams();
                LinearLayout.LayoutParams layoutParams12 = layoutParams11 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams11 : null;
                if (layoutParams12 != null) {
                    layoutParams12.gravity = iG2;
                } else {
                    ViewGroup.LayoutParams layoutParams13 = weImageView.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams14 = layoutParams13 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams13 : null;
                    if (layoutParams14 != null) {
                        layoutParams14.gravity = iG2;
                    }
                }
                int iA3 = er3.b.a(26);
                ViewGroup.LayoutParams layoutParams15 = weImageView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams15 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams15 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.rightMargin = iA3;
                }
                SnsMethodCalculate.markStartTimeMs("getFitXY", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                SnsMethodCalculate.markEndTimeMs("getFitXY", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                ImageView.ScaleType scaleType = er3.a.f223278a;
                weImageView.setScaleType(scaleType);
                weImageView.setImageResource(R.raw.sns_ad_feedback_trangle);
                weImageView.setIconColor(is4.a.d(weImageView.getContext(), R.color.f));
                SnsMethodCalculate.markStartTimeMs("setMTopArrowIconView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                jVar.f322542c = weImageView;
                SnsMethodCalculate.markEndTimeMs("setMTopArrowIconView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
                linearLayout.addView(linearLayout2);
                er3.a.l();
                if (linearLayout2.getLayoutParams() == null) {
                    er3.a.l();
                    i16 = -2;
                    linearLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    i16 = -2;
                    ViewGroup.LayoutParams layoutParams16 = linearLayout2.getLayoutParams();
                    layoutParams16.width = -2;
                    linearLayout2.setLayoutParams(layoutParams16);
                }
                er3.a.l();
                if (linearLayout2.getLayoutParams() == null) {
                    er3.a.l();
                    linearLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(i16, i16));
                } else {
                    ViewGroup.LayoutParams layoutParams17 = linearLayout2.getLayoutParams();
                    layoutParams17.height = i16;
                    linearLayout2.setLayoutParams(layoutParams17);
                }
                er3.a.j();
                linearLayout2.setOrientation(1);
                int iG3 = er3.a.g();
                ViewGroup.LayoutParams layoutParams18 = linearLayout2.getLayoutParams();
                str2 = "ensurePopupWindow";
                LinearLayout.LayoutParams layoutParams19 = layoutParams18 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams18 : null;
                if (layoutParams19 != null) {
                    layoutParams19.gravity = iG3;
                } else {
                    ViewGroup.LayoutParams layoutParams20 = linearLayout2.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams21 = layoutParams20 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams20 : null;
                    if (layoutParams21 != null) {
                        layoutParams21.gravity = iG3;
                    }
                }
                linearLayout2.setBackgroundResource(R.drawable.co3);
                SnsMethodCalculate.markStartTimeMs("setMPanelContentView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                jVar.f322547h = linearLayout2;
                SnsMethodCalculate.markEndTimeMs("setMPanelContentView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                LinearLayout linearLayout3 = new LinearLayout(linearLayout2.getContext());
                linearLayout2.addView(linearLayout3);
                er3.a.i();
                if (linearLayout3.getLayoutParams() == null) {
                    er3.a.l();
                    str3 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager";
                    linearLayout3.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
                } else {
                    str3 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager";
                    ViewGroup.LayoutParams layoutParams22 = linearLayout3.getLayoutParams();
                    layoutParams22.width = -1;
                    linearLayout3.setLayoutParams(layoutParams22);
                }
                er3.a.l();
                if (linearLayout3.getLayoutParams() == null) {
                    er3.a.l();
                    linearLayout3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams23 = linearLayout3.getLayoutParams();
                    layoutParams23.height = -2;
                    linearLayout3.setLayoutParams(layoutParams23);
                }
                linearLayout3.setPadding(er3.b.a(16), linearLayout3.getPaddingTop(), linearLayout3.getPaddingRight(), linearLayout3.getPaddingBottom());
                linearLayout3.setPadding(linearLayout3.getPaddingLeft(), linearLayout3.getPaddingTop(), er3.b.a(16), linearLayout3.getPaddingBottom());
                int iA4 = er3.b.a(16);
                ViewGroup.LayoutParams layoutParams24 = linearLayout3.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams24 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams24 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.topMargin = iA4;
                }
                int iA5 = er3.b.a(12);
                ViewGroup.LayoutParams layoutParams25 = linearLayout3.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams25 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams25 : null;
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.bottomMargin = iA5;
                }
                er3.a.h();
                linearLayout3.setOrientation(0);
                SnsMethodCalculate.markStartTimeMs("setMTopLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                jVar.f322541b = linearLayout3;
                SnsMethodCalculate.markEndTimeMs("setMTopLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                LinearLayout linearLayout4 = new LinearLayout(linearLayout3.getContext());
                linearLayout3.addView(linearLayout4);
                if (linearLayout4.getLayoutParams() == null) {
                    er3.a.l();
                    linearLayout4.setLayoutParams(new ViewGroup.MarginLayoutParams(0, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams26 = linearLayout4.getLayoutParams();
                    layoutParams26.width = 0;
                    linearLayout4.setLayoutParams(layoutParams26);
                }
                er3.a.l();
                if (linearLayout4.getLayoutParams() == null) {
                    er3.a.l();
                    linearLayout4.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams27 = linearLayout4.getLayoutParams();
                    layoutParams27.height = -2;
                    linearLayout4.setLayoutParams(layoutParams27);
                }
                SnsMethodCalculate.markStartTimeMs("getGravity_left", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                SnsMethodCalculate.markEndTimeMs("getGravity_left", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                int i29 = er3.a.f223282e;
                SnsMethodCalculate.markStartTimeMs("getGravity_top", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                SnsMethodCalculate.markEndTimeMs("getGravity_top", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                int i36 = er3.a.f223285h;
                int i37 = i29 | i36;
                ViewGroup.LayoutParams layoutParams28 = linearLayout4.getLayoutParams();
                LinearLayout.LayoutParams layoutParams29 = layoutParams28 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams28 : null;
                if (layoutParams29 != null) {
                    layoutParams29.gravity = i37;
                } else {
                    ViewGroup.LayoutParams layoutParams30 = linearLayout4.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams31 = layoutParams30 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams30 : null;
                    if (layoutParams31 != null) {
                        layoutParams31.gravity = i37;
                    }
                }
                er3.a.j();
                linearLayout4.setOrientation(1);
                ViewGroup.LayoutParams layoutParams32 = linearLayout4.getLayoutParams();
                LinearLayout.LayoutParams layoutParams33 = layoutParams32 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams32 : null;
                if (layoutParams33 != null) {
                    layoutParams33.weight = 3;
                }
                int iA6 = er3.b.a(16);
                ViewGroup.LayoutParams layoutParams34 = linearLayout4.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams34 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams34 : null;
                if (marginLayoutParams4 != null) {
                    marginLayoutParams4.rightMargin = iA6;
                }
                SnsMethodCalculate.markStartTimeMs("setMFeedbackTextContainer", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                SnsMethodCalculate.markEndTimeMs("setMFeedbackTextContainer", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                TextView textView = new TextView(linearLayout4.getContext());
                linearLayout4.addView(textView);
                er3.a.l();
                if (textView.getLayoutParams() == null) {
                    er3.a.l();
                    i17 = -2;
                    textView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    i17 = -2;
                    ViewGroup.LayoutParams layoutParams35 = textView.getLayoutParams();
                    layoutParams35.width = -2;
                    textView.setLayoutParams(layoutParams35);
                }
                er3.a.l();
                if (textView.getLayoutParams() == null) {
                    er3.a.l();
                    textView.setLayoutParams(new ViewGroup.MarginLayoutParams(i17, i17));
                } else {
                    ViewGroup.LayoutParams layoutParams36 = textView.getLayoutParams();
                    layoutParams36.height = i17;
                    textView.setLayoutParams(layoutParams36);
                }
                textView.setIncludeFontPadding(false);
                int iA7 = er3.b.a(4);
                ViewGroup.LayoutParams layoutParams37 = textView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams37 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams37 : null;
                if (marginLayoutParams5 != null) {
                    marginLayoutParams5.bottomMargin = iA7;
                }
                textView.setTextSize(0, (int) l0.D(R.dimen.a_i));
                textView.setTextColor(is4.a.d(textView.getContext(), R.color.abw));
                String string = textView.getContext().getString(R.string.ls8);
                o.f(string, "getString(...)");
                textView.setText(string);
                SnsMethodCalculate.markStartTimeMs("setMFeedbackTitleView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                SnsMethodCalculate.markEndTimeMs("setMFeedbackTitleView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                TextView textView2 = new TextView(linearLayout4.getContext());
                linearLayout4.addView(textView2);
                er3.a.l();
                if (textView2.getLayoutParams() == null) {
                    er3.a.l();
                    i18 = -2;
                    textView2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    i18 = -2;
                    ViewGroup.LayoutParams layoutParams38 = textView2.getLayoutParams();
                    layoutParams38.width = -2;
                    textView2.setLayoutParams(layoutParams38);
                }
                er3.a.l();
                if (textView2.getLayoutParams() == null) {
                    er3.a.l();
                    textView2.setLayoutParams(new ViewGroup.MarginLayoutParams(i18, i18));
                } else {
                    ViewGroup.LayoutParams layoutParams39 = textView2.getLayoutParams();
                    layoutParams39.height = i18;
                    textView2.setLayoutParams(layoutParams39);
                }
                textView2.setTextSize(0, (int) l0.D(R.dimen.a_h));
                textView2.setTextColor(is4.a.d(textView2.getContext(), R.color.FG_1));
                String string2 = textView2.getContext().getString(R.string.ls5);
                o.f(string2, "getString(...)");
                textView2.setText(string2);
                SnsMethodCalculate.markStartTimeMs("setMFeedbackDescView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                SnsMethodCalculate.markEndTimeMs("setMFeedbackDescView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                FrameLayout frameLayout3 = new FrameLayout(linearLayout3.getContext());
                linearLayout3.addView(frameLayout3);
                if (frameLayout3.getLayoutParams() == null) {
                    er3.a.l();
                    frameLayout3.setLayoutParams(new ViewGroup.MarginLayoutParams(0, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams40 = frameLayout3.getLayoutParams();
                    layoutParams40.width = 0;
                    frameLayout3.setLayoutParams(layoutParams40);
                }
                er3.a.l();
                if (frameLayout3.getLayoutParams() == null) {
                    er3.a.l();
                    frameLayout3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams41 = frameLayout3.getLayoutParams();
                    layoutParams41.height = -2;
                    frameLayout3.setLayoutParams(layoutParams41);
                }
                ViewGroup.LayoutParams layoutParams42 = frameLayout3.getLayoutParams();
                LinearLayout.LayoutParams layoutParams43 = layoutParams42 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams42 : null;
                if (layoutParams43 != null) {
                    layoutParams43.weight = 2;
                }
                TextView textView3 = new TextView(frameLayout3.getContext());
                frameLayout3.addView(textView3);
                er3.a.l();
                if (textView3.getLayoutParams() == null) {
                    er3.a.l();
                    i19 = -2;
                    textView3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    i19 = -2;
                    ViewGroup.LayoutParams layoutParams44 = textView3.getLayoutParams();
                    layoutParams44.width = -2;
                    textView3.setLayoutParams(layoutParams44);
                }
                er3.a.l();
                if (textView3.getLayoutParams() == null) {
                    er3.a.l();
                    textView3.setLayoutParams(new ViewGroup.MarginLayoutParams(i19, i19));
                } else {
                    ViewGroup.LayoutParams layoutParams45 = textView3.getLayoutParams();
                    layoutParams45.height = i19;
                    textView3.setLayoutParams(layoutParams45);
                }
                int iG4 = er3.a.g();
                SnsMethodCalculate.markStartTimeMs("getGravity_top", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                SnsMethodCalculate.markEndTimeMs("getGravity_top", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                int i38 = iG4 | i36;
                ViewGroup.LayoutParams layoutParams46 = textView3.getLayoutParams();
                LinearLayout.LayoutParams layoutParams47 = layoutParams46 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams46 : null;
                if (layoutParams47 != null) {
                    layoutParams47.gravity = i38;
                } else {
                    ViewGroup.LayoutParams layoutParams48 = textView3.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams49 = layoutParams48 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams48 : null;
                    if (layoutParams49 != null) {
                        layoutParams49.gravity = i38;
                    }
                }
                textView3.setGravity(er3.a.d());
                textView3.setIncludeFontPadding(false);
                textView3.setPadding(er3.b.a(12), textView3.getPaddingTop(), textView3.getPaddingRight(), textView3.getPaddingBottom());
                textView3.setPadding(textView3.getPaddingLeft(), er3.b.a(8), textView3.getPaddingRight(), textView3.getPaddingBottom());
                textView3.setPadding(textView3.getPaddingLeft(), textView3.getPaddingTop(), er3.b.a(12), textView3.getPaddingBottom());
                textView3.setPadding(textView3.getPaddingLeft(), textView3.getPaddingTop(), textView3.getPaddingRight(), er3.b.a(8));
                textView3.setTextSize(0, (int) l0.D(R.dimen.a_h));
                String string3 = textView3.getContext().getString(R.string.ls3);
                o.f(string3, "getString(...)");
                textView3.setText(string3);
                SnsMethodCalculate.markStartTimeMs("setMFeedbackSubmitBtn", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                jVar.f322540a = textView3;
                SnsMethodCalculate.markEndTimeMs("setMFeedbackSubmitBtn", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                FeedbackItemContainer feedbackItemContainer = new FeedbackItemContainer(context, null);
                er3.a.l();
                if (feedbackItemContainer.getLayoutParams() == null) {
                    er3.a.l();
                    i26 = -2;
                    feedbackItemContainer.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    i26 = -2;
                    ViewGroup.LayoutParams layoutParams50 = feedbackItemContainer.getLayoutParams();
                    layoutParams50.width = -2;
                    feedbackItemContainer.setLayoutParams(layoutParams50);
                }
                er3.a.l();
                if (feedbackItemContainer.getLayoutParams() == null) {
                    er3.a.l();
                    feedbackItemContainer.setLayoutParams(new ViewGroup.MarginLayoutParams(i26, i26));
                } else {
                    ViewGroup.LayoutParams layoutParams51 = feedbackItemContainer.getLayoutParams();
                    layoutParams51.height = i26;
                    feedbackItemContainer.setLayoutParams(layoutParams51);
                }
                SnsMethodCalculate.markStartTimeMs("setMSelectItemContainer", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                jVar.f322544e = feedbackItemContainer;
                SnsMethodCalculate.markEndTimeMs("setMSelectItemContainer", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                linearLayout2.addView(jVar.b());
                View view = new View(linearLayout2.getContext());
                linearLayout2.addView(view);
                er3.a.i();
                if (view.getLayoutParams() == null) {
                    er3.a.l();
                    i27 = -2;
                    view.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
                } else {
                    i27 = -2;
                    ViewGroup.LayoutParams layoutParams52 = view.getLayoutParams();
                    layoutParams52.width = -1;
                    view.setLayoutParams(layoutParams52);
                }
                if (view.getLayoutParams() == null) {
                    er3.a.l();
                    view.setLayoutParams(new ViewGroup.MarginLayoutParams(i27, 1));
                } else {
                    ViewGroup.LayoutParams layoutParams53 = view.getLayoutParams();
                    layoutParams53.height = 1;
                    view.setLayoutParams(layoutParams53);
                }
                int iA8 = er3.b.a(16);
                ViewGroup.LayoutParams layoutParams54 = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams54 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams54 : null;
                if (marginLayoutParams6 != null) {
                    marginLayoutParams6.topMargin = iA8;
                }
                view.setBackgroundColor(is4.a.d(view.getContext(), R.color.FG_3));
                FrameLayout frameLayout4 = new FrameLayout(linearLayout2.getContext());
                linearLayout2.addView(frameLayout4);
                er3.a.i();
                if (frameLayout4.getLayoutParams() == null) {
                    er3.a.l();
                    frameLayout4.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams55 = frameLayout4.getLayoutParams();
                    layoutParams55.width = -1;
                    frameLayout4.setLayoutParams(layoutParams55);
                }
                er3.a.l();
                if (frameLayout4.getLayoutParams() == null) {
                    er3.a.l();
                    frameLayout4.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams56 = frameLayout4.getLayoutParams();
                    layoutParams56.height = -2;
                    frameLayout4.setLayoutParams(layoutParams56);
                }
                int iA9 = er3.b.a(16);
                frameLayout4.setPadding(iA9, iA9, iA9, iA9);
                SnsMethodCalculate.markStartTimeMs("setMComplaintLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                jVar.f322545f = frameLayout4;
                SnsMethodCalculate.markEndTimeMs("setMComplaintLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                TextView textView4 = new TextView(frameLayout4.getContext());
                frameLayout4.addView(textView4);
                er3.a.l();
                if (textView4.getLayoutParams() == null) {
                    er3.a.l();
                    i28 = -2;
                    textView4.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    i28 = -2;
                    ViewGroup.LayoutParams layoutParams57 = textView4.getLayoutParams();
                    layoutParams57.width = -2;
                    textView4.setLayoutParams(layoutParams57);
                }
                er3.a.l();
                if (textView4.getLayoutParams() == null) {
                    er3.a.l();
                    textView4.setLayoutParams(new ViewGroup.MarginLayoutParams(i28, i28));
                } else {
                    ViewGroup.LayoutParams layoutParams58 = textView4.getLayoutParams();
                    layoutParams58.height = i28;
                    textView4.setLayoutParams(layoutParams58);
                }
                SnsMethodCalculate.markStartTimeMs("getGravity_left", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                SnsMethodCalculate.markEndTimeMs("getGravity_left", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                int iF = er3.a.f() | i29;
                ViewGroup.LayoutParams layoutParams59 = textView4.getLayoutParams();
                LinearLayout.LayoutParams layoutParams60 = layoutParams59 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams59 : null;
                if (layoutParams60 != null) {
                    layoutParams60.gravity = iF;
                } else {
                    ViewGroup.LayoutParams layoutParams61 = textView4.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams62 = layoutParams61 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams61 : null;
                    if (layoutParams62 != null) {
                        layoutParams62.gravity = iF;
                    }
                }
                int iA10 = er3.b.a(48);
                ViewGroup.LayoutParams layoutParams63 = textView4.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams63 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams63 : null;
                if (marginLayoutParams7 != null) {
                    marginLayoutParams7.rightMargin = iA10;
                }
                textView4.setIncludeFontPadding(false);
                textView4.setSingleLine(true);
                textView4.setEllipsize(TextUtils.TruncateAt.END);
                textView4.setTextColor(is4.a.d(textView4.getContext(), R.color.FG_1));
                textView4.setTextSize(0, (int) l0.D(R.dimen.a_h));
                SnsMethodCalculate.markStartTimeMs("setMComplaintTextView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                jVar.f322546g = textView4;
                SnsMethodCalculate.markEndTimeMs("setMComplaintTextView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                WeImageView weImageView2 = new WeImageView(frameLayout4.getContext());
                frameLayout4.addView(weImageView2);
                int iA11 = er3.b.a(6);
                if (weImageView2.getLayoutParams() == null) {
                    er3.a.l();
                    weImageView2.setLayoutParams(new ViewGroup.MarginLayoutParams(iA11, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams64 = weImageView2.getLayoutParams();
                    layoutParams64.width = iA11;
                    weImageView2.setLayoutParams(layoutParams64);
                }
                int iA12 = er3.b.a(12);
                if (weImageView2.getLayoutParams() == null) {
                    er3.a.l();
                    weImageView2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, iA12));
                } else {
                    ViewGroup.LayoutParams layoutParams65 = weImageView2.getLayoutParams();
                    layoutParams65.height = iA12;
                    weImageView2.setLayoutParams(layoutParams65);
                }
                SnsMethodCalculate.markStartTimeMs("getFitXY", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                SnsMethodCalculate.markEndTimeMs("getFitXY", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                weImageView2.setScaleType(scaleType);
                int iG5 = er3.a.g() | er3.a.f();
                ViewGroup.LayoutParams layoutParams66 = weImageView2.getLayoutParams();
                LinearLayout.LayoutParams layoutParams67 = layoutParams66 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams66 : null;
                if (layoutParams67 != null) {
                    layoutParams67.gravity = iG5;
                } else {
                    ViewGroup.LayoutParams layoutParams68 = weImageView2.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams69 = layoutParams68 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams68 : null;
                    if (layoutParams69 != null) {
                        layoutParams69.gravity = iG5;
                    }
                }
                weImageView2.setImageResource(R.raw.sns_ad_feedback_right_arrow);
                weImageView2.setIconColor(is4.a.d(weImageView2.getContext(), R.color.FG_2));
                WeImageView weImageView3 = new WeImageView(linearLayout.getContext());
                linearLayout.addView(weImageView3);
                int iA13 = er3.b.a(15);
                if (weImageView3.getLayoutParams() == null) {
                    er3.a.l();
                    weImageView3.setLayoutParams(new ViewGroup.MarginLayoutParams(iA13, -2));
                } else {
                    ViewGroup.LayoutParams layoutParams70 = weImageView3.getLayoutParams();
                    layoutParams70.width = iA13;
                    weImageView3.setLayoutParams(layoutParams70);
                }
                int iA14 = er3.b.a(6);
                if (weImageView3.getLayoutParams() == null) {
                    er3.a.l();
                    weImageView3.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, iA14));
                } else {
                    ViewGroup.LayoutParams layoutParams71 = weImageView3.getLayoutParams();
                    layoutParams71.height = iA14;
                    weImageView3.setLayoutParams(layoutParams71);
                }
                int iG6 = er3.a.g();
                ViewGroup.LayoutParams layoutParams72 = weImageView3.getLayoutParams();
                LinearLayout.LayoutParams layoutParams73 = layoutParams72 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams72 : null;
                if (layoutParams73 != null) {
                    layoutParams73.gravity = iG6;
                } else {
                    ViewGroup.LayoutParams layoutParams74 = weImageView3.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams75 = layoutParams74 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams74 : null;
                    if (layoutParams75 != null) {
                        layoutParams75.gravity = iG6;
                    }
                }
                int iA15 = er3.b.a(26);
                ViewGroup.LayoutParams layoutParams76 = weImageView3.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams76 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams76 : null;
                if (marginLayoutParams8 != null) {
                    marginLayoutParams8.rightMargin = iA15;
                }
                SnsMethodCalculate.markStartTimeMs("getFitXY", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                SnsMethodCalculate.markEndTimeMs("getFitXY", "com.tencent.mm.plugin.sns.ad.dsl.DSLConstantsKt");
                weImageView3.setScaleType(scaleType);
                weImageView3.setImageResource(R.raw.sns_ad_feedback_trangle);
                weImageView3.setIconColor(is4.a.d(weImageView3.getContext(), R.color.f));
                weImageView3.setRotation(180.0f);
                er3.a.c();
                weImageView3.setVisibility(8);
                SnsMethodCalculate.markStartTimeMs("setMBottomArrowIconView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                jVar.f322543d = weImageView3;
                SnsMethodCalculate.markEndTimeMs("setMBottomArrowIconView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                frameLayout2.setTag(R.id.qae, jVar);
                SnsMethodCalculate.markEndTimeMs("buildLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder");
                frameLayout = frameLayout2;
            }
            pu3.b bVar = new pu3.b(context);
            this.f322533e = bVar;
            bVar.setContentView(frameLayout);
            this.f322533e.setWidth(this.f322539n);
            this.f322533e.setHeight(-2);
            this.f322533e.setFocusable(true);
            this.f322533e.setBackgroundDrawable(new ColorDrawable(0));
            this.f322533e.setOnDismissListener(this);
            str = str2;
            str4 = str3;
        } else {
            str = "ensurePopupWindow";
        }
        SnsMethodCalculate.markEndTimeMs(str, str4);
    }

    public final Rect f(View view) {
        SnsMethodCalculate.markStartTimeMs("getAnchorViewRect", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        int i16 = iArr[0];
        rect.left = i16;
        rect.top = iArr[1];
        rect.right = i16 + view.getWidth();
        rect.bottom = rect.top + view.getHeight();
        SnsMethodCalculate.markEndTimeMs("getAnchorViewRect", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        return rect;
    }

    public final void g() {
        SnsMethodCalculate.markStartTimeMs("onComplaint", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        d();
        SnsMethodCalculate.markStartTimeMs("complaint", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        try {
            Context context = this.f322532d;
            if (context != null) {
                Intent intentE = this.f322536h.e();
                boolean zC = c2.c(intentE, "complaint_weapp", false);
                m2.j("FeedbackNewStylePromptManager", "complaint, toWeApp=" + zC, null);
                if (zC) {
                    l(intentE);
                } else {
                    ((ur.d) ((v1) n0.c(v1.class))).f375172d.z(intentE, context);
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("complaint", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        SnsMethodCalculate.markEndTimeMs("onComplaint", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
    }

    public final void h(View view, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onComplaintReason", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        Set set = this.f322538m;
        if (set != null && (obj instanceof nu3.c)) {
            int i16 = ((nu3.c) obj).f314771a;
            if (view == null || !view.isSelected()) {
                ((HashSet) set).remove(Integer.valueOf(i16));
                m2.j("FeedbackNewStylePromptManager", "onComplaintReason, remove id=" + i16, null);
            } else {
                ((HashSet) set).add(Integer.valueOf(i16));
                m2.j("FeedbackNewStylePromptManager", "onComplaintReason, add id=" + i16, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onComplaintReason", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
    }

    public final void i(View view, Object obj) {
        q2 q2VarK;
        SnsMethodCalculate.markStartTimeMs("onConfirm", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        boolean zBooleanValue = obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false;
        Set set = this.f322538m;
        m2.j("FeedbackNewStylePromptManager", "onConfirm, isFeedback=" + zBooleanValue + ", selectCount=" + (set != null ? ((HashSet) set).size() : 0), null);
        SnsMethodCalculate.markStartTimeMs("thanks", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        try {
            m2.j("FeedbackNewStylePromptManager", "thanks, isFeedback=" + zBooleanValue, null);
            Context context = this.f322532d;
            u7.h(context, zBooleanValue ? context.getString(R.string.ls7) : context.getString(R.string.ls4));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("thanks", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        d();
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f322537i;
        if (iVar != null) {
            iVar.H(view);
        }
        mu3.a aVar = this.f322536h;
        if (aVar != null && (q2VarK = aVar.k(set)) != null) {
            j1.i();
            j1.n().f345592b.g(q2VarK);
        }
        SnsMethodCalculate.markEndTimeMs("onConfirm", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
    }

    public final void j(int i16) {
        View view;
        View view2;
        SnsMethodCalculate.markStartTimeMs("showArrowByWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        h hVar = this.f322535g;
        if (hVar != null) {
            SnsMethodCalculate.markStartTimeMs("showArrowByWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
            View view3 = null;
            if (i16 >= 0) {
                j jVar = hVar.f322527e;
                if (jVar != null) {
                    SnsMethodCalculate.markStartTimeMs("getMTopArrowIconView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                    view2 = jVar.f322542c;
                    SnsMethodCalculate.markEndTimeMs("getMTopArrowIconView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                } else {
                    view2 = null;
                }
                if (view2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    View view4 = view2;
                    ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackNewStyleDisplayer", "showArrowByWindowPosition", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackNewStyleDisplayer", "showArrowByWindowPosition", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                j jVar2 = hVar.f322527e;
                if (jVar2 != null) {
                    SnsMethodCalculate.markStartTimeMs("getMBottomArrowIconView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                    view3 = jVar2.f322543d;
                    SnsMethodCalculate.markEndTimeMs("getMBottomArrowIconView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                }
                if (view3 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    View view5 = view3;
                    ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackNewStyleDisplayer", "showArrowByWindowPosition", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackNewStyleDisplayer", "showArrowByWindowPosition", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                j jVar3 = hVar.f322527e;
                if (jVar3 != null) {
                    SnsMethodCalculate.markStartTimeMs("getMTopArrowIconView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                    view = jVar3.f322542c;
                    SnsMethodCalculate.markEndTimeMs("getMTopArrowIconView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                } else {
                    view = null;
                }
                if (view != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    View view6 = view;
                    ie0.a.d(view6, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackNewStyleDisplayer", "showArrowByWindowPosition", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackNewStyleDisplayer", "showArrowByWindowPosition", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                j jVar4 = hVar.f322527e;
                if (jVar4 != null) {
                    SnsMethodCalculate.markStartTimeMs("getMBottomArrowIconView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                    view3 = jVar4.f322543d;
                    SnsMethodCalculate.markEndTimeMs("getMBottomArrowIconView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
                }
                if (view3 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    View view7 = view3;
                    ie0.a.d(view7, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackNewStyleDisplayer", "showArrowByWindowPosition", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view7, "com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackNewStyleDisplayer", "showArrowByWindowPosition", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            SnsMethodCalculate.markEndTimeMs("showArrowByWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        }
        SnsMethodCalculate.markEndTimeMs("showArrowByWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
    }

    public boolean k(View view, SnsInfo snsInfo) {
        pw3.i iVar;
        boolean z16;
        Object parent;
        int i16;
        float f16;
        ADXml aDXmlD;
        View view2 = view;
        h hVar = this.f322535g;
        Context context = this.f322532d;
        mu3.a aVar = this.f322536h;
        SnsMethodCalculate.markStartTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        if (view2 == null) {
            SnsMethodCalculate.markEndTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
            return false;
        }
        try {
            SnsMethodCalculate.markStartTimeMs("obtainAdUnlikeTag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
            Object tag = view.getTag();
            if (tag instanceof pw3.i) {
                iVar = (pw3.i) tag;
                SnsMethodCalculate.markEndTimeMs("obtainAdUnlikeTag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
            } else {
                m2.s("FeedbackNewStylePromptManager", "the tag is not AdUnlikeTag", null);
                SnsMethodCalculate.markEndTimeMs("obtainAdUnlikeTag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
                iVar = null;
            }
            if (iVar == null) {
                m2.e("FeedbackNewStylePromptManager", "the unlike tag is null. there is no data for showing window!", null);
                SnsMethodCalculate.markEndTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
                return false;
            }
            aVar.o(iVar, snsInfo);
            SnsMethodCalculate.markStartTimeMs("shouldUseNewFeedbackPanel", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            try {
                aDXmlD = aVar.d();
            } catch (Throwable unused) {
            }
            if (aDXmlD != null) {
                z16 = aDXmlD.newFeedbackPanel > 0;
                SnsMethodCalculate.markEndTimeMs("shouldUseNewFeedbackPanel", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            } else {
                SnsMethodCalculate.markEndTimeMs("shouldUseNewFeedbackPanel", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                z16 = false;
            }
            if (!z16) {
                SnsMethodCalculate.markEndTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
                return false;
            }
            this.f322539n = context.getResources().getDimensionPixelOffset(R.dimen.a_c);
            SnsMethodCalculate.markStartTimeMs("obtainRealAnchor", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
            if ((view2 instanceof ViewGroup) || (parent = view.getParent()) == null) {
                SnsMethodCalculate.markEndTimeMs("obtainRealAnchor", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
            } else {
                view2 = (View) parent;
                SnsMethodCalculate.markEndTimeMs("obtainRealAnchor", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
            }
            this.f322534f = view2;
            Rect rect = new Rect();
            this.f322534f.getWindowVisibleDisplayFrame(rect);
            Rect rectF = f(this.f322534f);
            List listB = hVar.b();
            if (listB != null && listB.size() > 0) {
                int iWidth = rect.width();
                int i17 = rectF.right;
                int i18 = iWidth - i17;
                if (i18 > 0) {
                    this.f322539n = i17;
                    m2.j("FeedbackNewStylePromptManager", "use anchor.right=" + i18, null);
                } else {
                    this.f322539n = rect.width() - is4.a.b(context, 16);
                    m2.j("FeedbackNewStylePromptManager", "use default right space", null);
                }
                m2.j("FeedbackNewStylePromptManager", "update windowWidth=" + this.f322539n, null);
            }
            e();
            m2.j("FeedbackNewStylePromptManager", "showFeedback, windows.hash=" + this.f322533e.hashCode(), null);
            if (this.f322533e.isShowing()) {
                SnsMethodCalculate.markEndTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
                return true;
            }
            hVar.e(this.f322533e.getContentView());
            int iC = c(rectF, rect, this.f322533e.getContentView());
            j(iC);
            pu3.b bVar = this.f322533e;
            SnsMethodCalculate.markStartTimeMs("getAnimationStyle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
            if (iC < 0) {
                SnsMethodCalculate.markEndTimeMs("getAnimationStyle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
                i16 = R.style.pp;
            } else {
                SnsMethodCalculate.markEndTimeMs("getAnimationStyle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
                i16 = R.style.pq;
            }
            bVar.setAnimationStyle(i16);
            this.f322533e.showAsDropDown(this.f322534f, 0, iC, 8388613);
            pu3.b bVar2 = this.f322533e;
            SnsMethodCalculate.markStartTimeMs("getDimAccount", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
            if (oj.C()) {
                SnsMethodCalculate.markEndTimeMs("getDimAccount", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
                f16 = 0.1f;
            } else {
                SnsMethodCalculate.markEndTimeMs("getDimAccount", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
                f16 = 0.5f;
            }
            bVar2.a(f16);
            SnsMethodCalculate.markEndTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
            return true;
        } catch (Throwable th6) {
            m2.e("FeedbackNewStylePromptManager", "show feedback window has something wrong!" + Log.getStackTraceString(th6), null);
            SnsMethodCalculate.markEndTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
            return false;
        }
    }

    public final void l(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("toWeApp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        String strL = c2.l(intent, "appUserName");
        String strL2 = c2.l(intent, "appPagePath");
        String strL3 = c2.l(intent, "appVersion");
        String strL4 = c2.l(intent, "aId");
        String strL5 = c2.l(intent, "traceId");
        String strL6 = c2.l(intent, "sceneNote");
        String strL7 = c2.l(intent, "uxInfo");
        int iG = c2.g(intent, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1045);
        SnsMethodCalculate.markStartTimeMs("toWeApp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        if (TextUtils.isEmpty(strL)) {
            m2.s("FeedbackNewStylePromptManager", "the app user name is empty", null);
            SnsMethodCalculate.markEndTimeMs("toWeApp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        } else {
            x0.r0(strL, strL2, strL3, strL4, strL5, strL6, strL7, iG);
            SnsMethodCalculate.markEndTimeMs("toWeApp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        }
        SnsMethodCalculate.markEndTimeMs("toWeApp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
        pu3.b bVar = this.f322533e;
        m2.j("FeedbackNewStylePromptManager", "onDismiss, windows.hash=" + (bVar == null ? 0 : bVar.hashCode()), null);
        this.f322533e = null;
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
    }
}
