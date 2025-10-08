package ou3;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import pw3.l0;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f322523a;

    /* renamed from: b, reason: collision with root package name */
    public final mu3.h f322524b;

    /* renamed from: c, reason: collision with root package name */
    public final mu3.i f322525c;

    /* renamed from: d, reason: collision with root package name */
    public View f322526d;

    /* renamed from: e, reason: collision with root package name */
    public j f322527e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f322528f;

    /* renamed from: g, reason: collision with root package name */
    public final e f322529g;

    /* renamed from: h, reason: collision with root package name */
    public final d f322530h;

    /* renamed from: i, reason: collision with root package name */
    public final f f322531i;

    public h(Context mContext, mu3.h hVar, mu3.i iVar) {
        o.g(mContext, "mContext");
        this.f322523a = mContext;
        this.f322524b = hVar;
        this.f322525c = iVar;
        this.f322529g = new e(this);
        this.f322530h = new d(this);
        this.f322531i = new f(this);
    }

    public static final /* synthetic */ j a(h hVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMViewHolder$p", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        j jVar = hVar.f322527e;
        SnsMethodCalculate.markEndTimeMs("access$getMViewHolder$p", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        return jVar;
    }

    public final List b() {
        SnsMethodCalculate.markStartTimeMs("getNotInterestReason", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        mu3.h hVar = this.f322524b;
        Map mapH = hVar != null ? ((mu3.a) hVar).h("reason_list") : null;
        Object obj = mapH != null ? ((ArrayMap) mapH).get("reason_list") : null;
        List list = obj instanceof List ? (List) obj : null;
        SnsMethodCalculate.markEndTimeMs("getNotInterestReason", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        return list;
    }

    public final boolean c() {
        FeedbackItemContainer feedbackItemContainerB;
        SnsMethodCalculate.markStartTimeMs("hasSelectedItem", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        j jVar = this.f322527e;
        boolean z16 = false;
        if (jVar != null && (feedbackItemContainerB = jVar.b()) != null) {
            SnsMethodCalculate.markStartTimeMs("hasSelectedItem", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
            Iterator it = ((ArrayList) feedbackItemContainerB.f153473h).iterator();
            while (true) {
                if (!it.hasNext()) {
                    SnsMethodCalculate.markEndTimeMs("hasSelectedItem", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
                    break;
                }
                if (((TextView) it.next()).isSelected()) {
                    SnsMethodCalculate.markEndTimeMs("hasSelectedItem", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
                    z16 = true;
                    break;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("hasSelectedItem", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        return z16;
    }

    public final void d(boolean z16) {
        TextView textViewA;
        TextView textViewA2;
        TextView textViewA3;
        TextView textViewA4;
        SnsMethodCalculate.markStartTimeMs("updateSubmitBtnStyle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        Context context = this.f322523a;
        if (z16) {
            j jVar = this.f322527e;
            if (jVar != null && (textViewA4 = jVar.a()) != null) {
                textViewA4.setTextColor(context.getColor(R.color.aby));
            }
            j jVar2 = this.f322527e;
            if (jVar2 != null && (textViewA3 = jVar2.a()) != null) {
                textViewA3.setBackgroundResource(R.drawable.f38859co4);
            }
            j jVar3 = this.f322527e;
            TextView textViewA5 = jVar3 != null ? jVar3.a() : null;
            if (textViewA5 != null) {
                String string = a3.f181960a.getString(R.string.ls6);
                o.f(string, "getString(...)");
                textViewA5.setText(string);
            }
        } else {
            j jVar4 = this.f322527e;
            if (jVar4 != null && (textViewA2 = jVar4.a()) != null) {
                textViewA2.setTextColor(context.getColor(R.color.abu));
            }
            j jVar5 = this.f322527e;
            if (jVar5 != null && (textViewA = jVar5.a()) != null) {
                textViewA.setBackgroundResource(R.drawable.f38860co5);
            }
            j jVar6 = this.f322527e;
            TextView textViewA6 = jVar6 != null ? jVar6.a() : null;
            if (textViewA6 != null) {
                String string2 = a3.f181960a.getString(R.string.f48955ls3);
                o.f(string2, "getString(...)");
                textViewA6.setText(string2);
            }
        }
        if (this.f322528f ^ z16) {
            int i16 = uk.b.f373543a;
            m2.j("FeedbackNewStyleDisplayer", "hasSelectItem state changed", null);
            mu3.i iVar = this.f322525c;
            if (iVar instanceof i) {
                i iVar2 = (i) iVar;
                iVar2.getClass();
                SnsMethodCalculate.markStartTimeMs("updatePosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
                try {
                    if (iVar2.f322533e != null && iVar2.f322534f != null) {
                        Rect rect = new Rect();
                        iVar2.f322534f.getWindowVisibleDisplayFrame(rect);
                        int iC = iVar2.c(iVar2.f(iVar2.f322534f), rect, iVar2.f322533e.getContentView());
                        iVar2.j(iC);
                        iVar2.f322533e.update(iVar2.f322534f, 0, iC, -1, -1);
                    }
                } catch (Exception e16) {
                    m2.e("FeedbackNewStylePromptManager", "updatePosition, exp=" + e16, null);
                }
                SnsMethodCalculate.markEndTimeMs("updatePosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager");
            }
        }
        this.f322528f = z16;
        SnsMethodCalculate.markEndTimeMs("updateSubmitBtnStyle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
    }

    public final void e(View contentView) {
        Object obj;
        TextView textView;
        FeedbackItemContainer feedbackItemContainerB;
        View viewC;
        TextView textViewA;
        SnsMethodCalculate.markStartTimeMs("updateView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        o.g(contentView, "contentView");
        mu3.i iVar = this.f322525c;
        if (iVar != null) {
            iVar.a();
        }
        this.f322526d = contentView;
        Object tag = contentView.getTag(R.id.qae);
        j jVar = tag instanceof j ? (j) tag : null;
        this.f322527e = jVar;
        if (jVar == null) {
            SnsMethodCalculate.markEndTimeMs("updateView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
            return;
        }
        if (jVar != null) {
            SnsMethodCalculate.markStartTimeMs("getMPanelContentView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
            View view = jVar.f322547h;
            SnsMethodCalculate.markEndTimeMs("getMPanelContentView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
            if (view != null) {
                view.addOnLayoutChangeListener(new g(this));
            }
        }
        SnsMethodCalculate.markStartTimeMs("getComplaintContent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        mu3.h hVar = this.f322524b;
        Map mapH = hVar != null ? ((mu3.a) hVar).h("complaint_content") : null;
        if (mapH == null || (obj = ((ArrayMap) mapH).get("complaint_content")) == null) {
            obj = "";
        }
        String str = obj instanceof String ? (String) obj : null;
        String string = str != null ? str : "";
        SnsMethodCalculate.markEndTimeMs("getComplaintContent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
        boolean z16 = true;
        boolean z17 = false;
        if (string.length() == 0) {
            string = a3.f181960a.getString(R.string.f48950j81);
            o.f(string, "getString(...)");
        }
        j jVar2 = this.f322527e;
        if (jVar2 != null) {
            SnsMethodCalculate.markStartTimeMs("getMComplaintTextView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
            textView = jVar2.f322546g;
            SnsMethodCalculate.markEndTimeMs("getMComplaintTextView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
        } else {
            textView = null;
        }
        if (textView != null) {
            textView.setText(string);
        }
        j jVar3 = this.f322527e;
        if (jVar3 != null) {
            SnsMethodCalculate.markStartTimeMs("getMComplaintLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
            View view2 = jVar3.f322545f;
            SnsMethodCalculate.markEndTimeMs("getMComplaintLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
            if (view2 != null) {
                view2.setOnClickListener(this.f322530h);
            }
        }
        j jVar4 = this.f322527e;
        if (jVar4 != null && (textViewA = jVar4.a()) != null) {
            textViewA.setOnClickListener(this.f322531i);
        }
        this.f322528f = false;
        d(false);
        List<nu3.c> listB = b();
        if (listB != null && listB.isEmpty()) {
            j jVar5 = this.f322527e;
            FeedbackItemContainer feedbackItemContainerB2 = jVar5 != null ? jVar5.b() : null;
            if (feedbackItemContainerB2 != null) {
                feedbackItemContainerB2.setVisibility(8);
            }
            j jVar6 = this.f322527e;
            ViewGroup.LayoutParams layoutParams = (jVar6 == null || (viewC = jVar6.c()) == null) ? null : viewC.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
            }
            j jVar7 = this.f322527e;
            View viewC2 = jVar7 != null ? jVar7.c() : null;
            if (viewC2 != null) {
                viewC2.setLayoutParams(layoutParams);
            }
        } else {
            j jVar8 = this.f322527e;
            if (jVar8 != null && (feedbackItemContainerB = jVar8.b()) != null) {
                SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
                e listener = this.f322529g;
                o.g(listener, "listener");
                feedbackItemContainerB.removeAllViews();
                ArrayList arrayList = (ArrayList) feedbackItemContainerB.f153473h;
                arrayList.clear();
                feedbackItemContainerB.f153475m = listener;
                if (listB != null) {
                    SnsMethodCalculate.markStartTimeMs("initViews", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
                    for (nu3.c cVar : listB) {
                        String str2 = cVar.f314772b;
                        if (!((str2 == null || str2.length() == 0) ? z16 : z17)) {
                            String mReason = cVar.f314772b;
                            o.f(mReason, "mReason");
                            SnsMethodCalculate.markStartTimeMs("createReasonItemView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
                            TextView textView2 = new TextView(feedbackItemContainerB.getContext());
                            er3.a.l();
                            if (textView2.getLayoutParams() == null) {
                                er3.a.l();
                                textView2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                            } else {
                                ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                                layoutParams2.width = -2;
                                textView2.setLayoutParams(layoutParams2);
                            }
                            er3.a.l();
                            if (textView2.getLayoutParams() == null) {
                                er3.a.l();
                                textView2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                            } else {
                                ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
                                layoutParams3.height = -2;
                                textView2.setLayoutParams(layoutParams3);
                            }
                            textView2.setPadding(er3.b.a(12), textView2.getPaddingTop(), textView2.getPaddingRight(), textView2.getPaddingBottom());
                            textView2.setPadding(textView2.getPaddingLeft(), er3.b.a(8), textView2.getPaddingRight(), textView2.getPaddingBottom());
                            textView2.setPadding(textView2.getPaddingLeft(), textView2.getPaddingTop(), er3.b.a(12), textView2.getPaddingBottom());
                            textView2.setPadding(textView2.getPaddingLeft(), textView2.getPaddingTop(), textView2.getPaddingRight(), er3.b.a(8));
                            textView2.setIncludeFontPadding(false);
                            textView2.setSingleLine(true);
                            textView2.setEllipsize(TextUtils.TruncateAt.END);
                            textView2.setTextColor(textView2.getResources().getColorStateList(R.color.a4v));
                            z17 = false;
                            textView2.setTextSize(0, (int) l0.D(R.dimen.a_h));
                            textView2.setBackgroundResource(R.drawable.b0u);
                            textView2.setText(mReason);
                            textView2.setOnClickListener(feedbackItemContainerB.f153480r);
                            SnsMethodCalculate.markEndTimeMs("createReasonItemView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
                            textView2.setTag(R.id.n2f, cVar);
                            arrayList.add(textView2);
                            feedbackItemContainerB.addView(textView2);
                            z16 = true;
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("initViews", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
                }
                SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer");
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer");
    }
}
