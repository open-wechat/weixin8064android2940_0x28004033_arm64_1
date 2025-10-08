package mu3;

import android.content.Context;
import android.content.Intent;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.ub;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import oq4.l;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {
    public final h A;
    public int B;
    public int C;
    public int D;
    public ViewGroup E;
    public boolean F = false;

    /* renamed from: d, reason: collision with root package name */
    public final Context f307130d;

    /* renamed from: e, reason: collision with root package name */
    public View f307131e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f307132f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f307133g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f307134h;

    /* renamed from: i, reason: collision with root package name */
    public View f307135i;

    /* renamed from: m, reason: collision with root package name */
    public View f307136m;

    /* renamed from: n, reason: collision with root package name */
    public View f307137n;

    /* renamed from: o, reason: collision with root package name */
    public WeImageView f307138o;

    /* renamed from: p, reason: collision with root package name */
    public View f307139p;

    /* renamed from: q, reason: collision with root package name */
    public WeImageView f307140q;

    /* renamed from: r, reason: collision with root package name */
    public View f307141r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f307142s;

    /* renamed from: t, reason: collision with root package name */
    public WeImageView f307143t;

    /* renamed from: u, reason: collision with root package name */
    public View f307144u;

    /* renamed from: v, reason: collision with root package name */
    public ViewGroup f307145v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f307146w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f307147x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f307148y;

    /* renamed from: z, reason: collision with root package name */
    public final i f307149z;

    public d(Context context, h hVar, i iVar) {
        this.f307130d = context;
        this.A = hVar;
        this.f307149z = iVar;
    }

    public final void a(int i16) {
        RelativeLayout.LayoutParams layoutParams;
        SnsMethodCalculate.markStartTimeMs("adjustTitleView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
        m2.j("FeedbackDisplayer", "adjustTitleView() called with: visibility = [" + i16 + "]", null);
        try {
            if (i16 == 0) {
                TextView textView = this.f307146w;
                int width = textView != null ? textView.getWidth() : 0;
                if (this.C == width) {
                    m2.j("FeedbackDisplayer", "adjustTitleView() just return", null);
                    SnsMethodCalculate.markEndTimeMs("adjustTitleView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
                    return;
                }
                if (width != 0) {
                    this.C = width;
                }
                int i17 = this.C;
                if (i17 <= 0) {
                    m2.j("FeedbackDisplayer", "adjustTitleView() not get width", null);
                    SnsMethodCalculate.markEndTimeMs("adjustTitleView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((this.B - i17) - (this.D * 2), -2);
            } else {
                layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                new RelativeLayout.LayoutParams(-1, -2);
            }
            int i18 = this.D;
            layoutParams.topMargin = i18;
            layoutParams.setMarginStart(i18);
            layoutParams.setMarginEnd(this.D);
            this.f307147x.setLayoutParams(layoutParams);
            TextView textView2 = this.f307148y;
            if (textView2 != null && (textView2.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f307148y.getLayoutParams();
                layoutParams2.width = layoutParams.width;
                layoutParams2.setMarginStart(this.D);
                layoutParams2.setMarginEnd(this.D);
                this.f307148y.setLayoutParams(layoutParams2);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("adjustTitleView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
    }

    public final pw3.i b() {
        SnsMethodCalculate.markStartTimeMs("getAdUnlikeTag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
        Object obj = ((ArrayMap) ((a) this.A).h("unlike_tag")).get("unlike_tag");
        if (!(obj instanceof pw3.i)) {
            SnsMethodCalculate.markEndTimeMs("getAdUnlikeTag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
            return null;
        }
        pw3.i iVar = (pw3.i) obj;
        SnsMethodCalculate.markEndTimeMs("getAdUnlikeTag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
        return iVar;
    }

    public final void c() {
        Context context;
        SnsMethodCalculate.markStartTimeMs("showDirectCloseBt", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
        this.F = false;
        TextView textView = this.f307146w;
        if (textView != null && (context = this.f307130d) != null) {
            textView.setVisibility(0);
            this.f307146w.setText(context.getText(R.string.j7z));
            this.f307146w.setTextColor(context.getResources().getColor(R.color.f36335a55));
            this.f307146w.setBackground(context.getResources().getDrawable(R.drawable.b0v));
        }
        SnsMethodCalculate.markEndTimeMs("showDirectCloseBt", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(android.view.View r29) {
        /*
            Method dump skipped, instructions count: 1334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mu3.d.d(android.view.View):void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Context context;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/feedback/FeedbackDisplayer", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        i iVar = this.f307149z;
        if (id6 == R.id.n2t) {
            SnsMethodCalculate.markStartTimeMs("onNoInteresting", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
            ViewGroup viewGroup = this.f307145v;
            if (viewGroup != null && viewGroup.getChildCount() > 0) {
                this.f307145v.setVisibility(0);
                View view2 = this.f307144u;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/feedback/FeedbackDisplayer", "onNoInteresting", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/sns/ad/timeline/feedback/FeedbackDisplayer", "onNoInteresting", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                TextView textView = this.f307147x;
                if (textView != null) {
                    textView.setTextColor(is4.a.d(textView.getContext(), R.color.a5a));
                    this.f307147x.setText(R.string.j88);
                }
                TextView textView2 = this.f307148y;
                if (textView2 != null) {
                    textView2.setTextColor(is4.a.d(textView2.getContext(), R.color.a59));
                    TextView textView3 = this.f307148y;
                    textView3.setText(textView3.getContext().getString(R.string.j89));
                }
            }
            if (iVar != null) {
                pw3.i iVarB = b();
                if (iVarB != null) {
                    view.setTag(iVarB);
                }
                iVar.b(view, 1, null);
            }
            c();
            a(0);
            SnsMethodCalculate.markStartTimeMs("hideComplaintLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
            View view3 = this.f307141r;
            if (view3 != null && this.f307135i != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/feedback/FeedbackDisplayer", "hideComplaintLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/sns/ad/timeline/feedback/FeedbackDisplayer", "hideComplaintLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f307135i;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/feedback/FeedbackDisplayer", "hideComplaintLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/sns/ad/timeline/feedback/FeedbackDisplayer", "hideComplaintLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            SnsMethodCalculate.markEndTimeMs("hideComplaintLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
            SnsMethodCalculate.markEndTimeMs("onNoInteresting", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
        } else if (id6 == R.id.n2i) {
            SnsMethodCalculate.markStartTimeMs("onApprove", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
            if (iVar != null) {
                iVar.b(view, 2, null);
            }
            SnsMethodCalculate.markEndTimeMs("onApprove", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
        } else if (id6 == R.id.n2k) {
            SnsMethodCalculate.markStartTimeMs("onComplaint", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
            if (iVar != null) {
                iVar.b(view, 3, null);
            }
            SnsMethodCalculate.markEndTimeMs("onComplaint", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
        } else if (id6 == R.id.n2m) {
            SnsMethodCalculate.markStartTimeMs("onConfirm", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
            if (iVar != null) {
                pw3.i iVarB2 = b();
                if (iVarB2 != null) {
                    view.setTag(iVarB2);
                }
                iVar.b(view, 4, Boolean.valueOf(this.F));
            }
            SnsMethodCalculate.markEndTimeMs("onConfirm", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
        } else if (id6 == R.id.n2v) {
            SnsMethodCalculate.markStartTimeMs("onJumpPersonalizedAdWeb", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
            h hVar = this.A;
            if (hVar != null) {
                String strA = ((a) hVar).n().f307160b;
                SnsMethodCalculate.markStartTimeMs("jumpPersonalizedAdWeb", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackHelper");
                if (strA == null || (context = this.f307130d) == null) {
                    SnsMethodCalculate.markEndTimeMs("jumpPersonalizedAdWeb", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackHelper");
                } else {
                    if (!x8.K0(strA)) {
                        strA = ub.a(strA, "lang=" + k2.f(context));
                    }
                    Intent intent = new Intent();
                    intent.putExtra("showShare", false);
                    intent.putExtra("rawUrl", strA);
                    intent.putExtra("show_feedback", false);
                    intent.putExtra("show_bottom", false);
                    intent.putExtra("needRedirect", false);
                    intent.putExtra("neverGetA8Key", false);
                    l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                    g0.INSTANCE.y(1962, 2);
                    SnsMethodCalculate.markEndTimeMs("jumpPersonalizedAdWeb", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackHelper");
                }
            }
            if (iVar != null) {
                iVar.dismiss();
            }
            SnsMethodCalculate.markEndTimeMs("onJumpPersonalizedAdWeb", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/feedback/FeedbackDisplayer", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
    }
}
