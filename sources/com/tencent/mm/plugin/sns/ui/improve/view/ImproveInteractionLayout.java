package com.tencent.mm.plugin.sns.ui.improve.view;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SnsCommentUpdateEvent;
import com.tencent.mm.plugin.sns.model.j4;
import com.tencent.mm.plugin.sns.model.r6;
import com.tencent.mm.plugin.sns.model.s6;
import com.tencent.mm.plugin.sns.ui.SnsLikesTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.q1;
import com.tencent.mm.plugin.sns.ui.widget.n2;
import com.tencent.mm.plugin.sns.ui.widget.q2;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import d04.f;
import di5.p;
import dl.kv;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import qy1.d;
import rz3.s;
import rz3.t;
import rz3.u;
import rz3.v;
import rz3.w;
import rz3.x;
import rz3.y;
import rz3.z;
import wq4.mv5;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\b\u0016\u0012\b\u00104\u001a\u0004\u0018\u000103\u00a2\u0006\u0004\b5\u00106B\u001d\b\u0016\u0012\b\u00104\u001a\u0004\u0018\u000103\u0012\b\u00108\u001a\u0004\u0018\u000107\u00a2\u0006\u0004\b5\u00109B%\b\u0016\u0012\b\u00104\u001a\u0004\u0018\u000103\u0012\b\u00108\u001a\u0004\u0018\u000107\u0012\u0006\u0010;\u001a\u00020:\u00a2\u0006\u0004\b5\u0010<J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003R\u001b\u0010\u000f\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00108FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u001c\u0010\u001dR6\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R6\u0010+\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R$\u00102\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101\u00a8\u0006="}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveInteractionLayout;", "Lcom/tencent/mm/view/x2c/X2CLinearLayout;", "Ld04/f;", "Lnz3/p;", "info", "Loh5/f0;", "setupLikeLayout", "setupDivider", "setupCommentLayout", "setupLayout", "Lcom/tencent/mm/plugin/sns/ui/q1;", "d", "Loh5/g;", "getCallback", "()Lcom/tencent/mm/plugin/sns/ui/q1;", "callback", "Lcom/tencent/mm/plugin/sns/ui/SnsLikesTextView;", "e", "getLikeLayout", "()Lcom/tencent/mm/plugin/sns/ui/SnsLikesTextView;", "likeLayout", "Landroid/view/View;", "f", "getDivider", "()Landroid/view/View;", "divider", "Landroid/widget/LinearLayout;", "g", "getCommentLayout", "()Landroid/widget/LinearLayout;", "commentLayout", "Lkotlin/Function2;", "Lwq4/mv5;", "h", "Ldi5/p;", "getCommentClickListener", "()Ldi5/p;", "setCommentClickListener", "(Ldi5/p;)V", "commentClickListener", "i", "getCommentLongClickListener", "setCommentLongClickListener", "commentLongClickListener", "m", "Lnz3/p;", "getSnsInfo", "()Lnz3/p;", "setSnsInfo", "(Lnz3/p;)V", "snsInfo", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveInteractionLayout extends X2CLinearLayout implements f {

    /* renamed from: o */
    public static final int f159230o;

    /* renamed from: p */
    public static final boolean f159231p;

    /* renamed from: q */
    public static final String f159232q;

    /* renamed from: d, reason: from kotlin metadata */
    public final g callback;

    /* renamed from: e, reason: from kotlin metadata */
    public final g likeLayout;

    /* renamed from: f, reason: from kotlin metadata */
    public final g divider;

    /* renamed from: g, reason: from kotlin metadata */
    public final g commentLayout;

    /* renamed from: h, reason: from kotlin metadata */
    public p commentClickListener;

    /* renamed from: i, reason: from kotlin metadata */
    public p commentLongClickListener;

    /* renamed from: m, reason: from kotlin metadata */
    public nz3.p snsInfo;

    /* renamed from: n */
    public final ImproveInteractionLayout$commentUpdateListener$1 f159240n;

    static {
        SnsMethodCalculate.markStartTimeMs("getLikeCollapseLines", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        int iD1 = x8.D1(d.g().j("clicfg_sns_like_collapse_lines", "0", false, true), 0);
        SnsMethodCalculate.markEndTimeMs("getLikeCollapseLines", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        f159230o = iD1;
        SnsMethodCalculate.markStartTimeMs("enableLikeCollapse", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        boolean z16 = x8.D1(d.g().j("clicfg_sns_like_collapse_enable", "0", false, true), 0) == 1;
        SnsMethodCalculate.markEndTimeMs("enableLikeCollapse", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        f159231p = z16;
        f159232q = "MicroMsg.Improve.InteractionLayout";
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1] */
    public ImproveInteractionLayout(Context context) {
        super(context);
        this.callback = h.a(new s(this));
        this.likeLayout = h.a(new v(this));
        this.divider = h.a(new u(this));
        this.commentLayout = h.a(new t(this));
        final b0 b0Var = b0.f50648d;
        this.f159240n = new IListener<SnsCommentUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1
            {
                this.__eventId = -1499688230;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                Object next;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                SnsCommentUpdateEvent event = (SnsCommentUpdateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                o.g(event, "event");
                ImproveInteractionLayout improveInteractionLayout = this.f159241d;
                nz3.p snsInfo = improveInteractionLayout.getSnsInfo();
                boolean z16 = false;
                if (snsInfo == null) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                } else {
                    kv kvVar = event.f52144g;
                    String str = kvVar.f213448a;
                    if (str == null) {
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                        z16 = true;
                    } else {
                        nz3.p snsInfo2 = improveInteractionLayout.getSnsInfo();
                        if (o.b(str, snsInfo2 != null ? snsInfo2.f1() : null)) {
                            String str2 = kvVar.f213449b;
                            Iterator it = snsInfo.getCommentList().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (o.b(n2.f161365d.j((mv5) next), str2)) {
                                    break;
                                }
                            }
                            int iIndexOf = snsInfo.getCommentList().indexOf((mv5) next);
                            int childCount = ImproveInteractionLayout.d(improveInteractionLayout).getChildCount();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= childCount) {
                                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                                    break;
                                }
                                View childAt = ImproveInteractionLayout.d(improveInteractionLayout).getChildAt(i16);
                                o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
                                ImproveCommentView improveCommentView = (ImproveCommentView) childAt;
                                if (o.b(improveCommentView.getTag(R.id.twx), kvVar.f213449b)) {
                                    SnsMethodCalculate.markStartTimeMs("access$setupSingleCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
                                    improveInteractionLayout.k(snsInfo, improveCommentView, iIndexOf);
                                    SnsMethodCalculate.markEndTimeMs("access$setupSingleCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
                                    SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
                                    SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
                                    m2.j(ImproveInteractionLayout.f159232q, "update comment key:" + str2, null);
                                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                                    break;
                                }
                                i16++;
                            }
                        } else {
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                return z16;
            }
        };
        ad.b(getContext()).inflate(R.layout.bko, (ViewGroup) this, true);
    }

    public static final /* synthetic */ LinearLayout d(ImproveInteractionLayout improveInteractionLayout) {
        SnsMethodCalculate.markStartTimeMs("access$getCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        LinearLayout commentLayout = improveInteractionLayout.getCommentLayout();
        SnsMethodCalculate.markEndTimeMs("access$getCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        return commentLayout;
    }

    private final LinearLayout getCommentLayout() {
        SnsMethodCalculate.markStartTimeMs("getCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        Object value = this.commentLayout.getValue();
        o.f(value, "getValue(...)");
        LinearLayout linearLayout = (LinearLayout) value;
        SnsMethodCalculate.markEndTimeMs("getCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        return linearLayout;
    }

    private final View getDivider() {
        SnsMethodCalculate.markStartTimeMs("getDivider", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        Object value = this.divider.getValue();
        o.f(value, "getValue(...)");
        View view = (View) value;
        SnsMethodCalculate.markEndTimeMs("getDivider", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        return view;
    }

    private final void setupCommentLayout(nz3.p pVar) {
        SnsMethodCalculate.markStartTimeMs("setupCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        while (getCommentLayout().getChildCount() < pVar.getCommentList().size()) {
            d04.g gVar = d04.g.f207349a;
            Context context = getContext();
            o.f(context, "getContext(...)");
            getCommentLayout().addView((ImproveCommentView) gVar.a(ImproveCommentView.class, context));
        }
        while (getCommentLayout().getChildCount() > pVar.getCommentList().size()) {
            d04.g.f207349a.b(getCommentLayout().getChildAt(getCommentLayout().getChildCount() - 1));
        }
        int size = pVar.getCommentList().size();
        for (int i16 = 0; i16 < size; i16++) {
            View childAt = getCommentLayout().getChildAt(i16);
            o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
            k(pVar, (ImproveCommentView) childAt, i16);
        }
        SnsMethodCalculate.markEndTimeMs("setupCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
    }

    private final void setupDivider(nz3.p pVar) {
        SnsMethodCalculate.markStartTimeMs("setupDivider", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        if (pVar.Y0().b() <= 0 || pVar.getCommentList().size() <= 0) {
            View divider = getDivider();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(divider, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/ImproveInteractionLayout", "setupDivider", "(Lcom/tencent/mm/plugin/sns/ui/improve/model/ImproveSnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            divider.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(divider, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveInteractionLayout", "setupDivider", "(Lcom/tencent/mm/plugin/sns/ui/improve/model/ImproveSnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View divider2 = getDivider();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(divider2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/ImproveInteractionLayout", "setupDivider", "(Lcom/tencent/mm/plugin/sns/ui/improve/model/ImproveSnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            divider2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(divider2, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveInteractionLayout", "setupDivider", "(Lcom/tencent/mm/plugin/sns/ui/improve/model/ImproveSnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("setupDivider", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
    }

    private final void setupLikeLayout(nz3.p pVar) {
        SnsMethodCalculate.markStartTimeMs("setupLikeLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        if (pVar.Y0().b() <= 0) {
            getLikeLayout().setVisibility(8);
        } else {
            if (my3.a.f307780a.a()) {
                int iB = is4.a.b(getContext(), 6);
                getLikeLayout().setPadding(getLikeLayout().getPaddingLeft(), iB, getLikeLayout().getPaddingRight(), iB);
            }
            getLikeLayout().setVisibility(0);
            getLikeLayout().c(pVar.Y0(), pp.p(pVar.g1()), pVar.c1(), f159230o, f159231p, null, kx3.g.f294502d.y(pVar.m1()));
        }
        SnsMethodCalculate.markEndTimeMs("setupLikeLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
    }

    public final void e(int i16, r6 r6Var, int i17, String str, String str2, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("finishTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        if (i16 < 0) {
            SnsMethodCalculate.markEndTimeMs("finishTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
            return;
        }
        View childAt = getCommentLayout().getChildAt(i16);
        o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        ((ImproveCommentView) childAt).e(r6Var, i17, str, str2, z16);
        SnsMethodCalculate.markEndTimeMs("finishTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
    }

    public final q1 getCallback() {
        SnsMethodCalculate.markStartTimeMs("getCallback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        q1 q1Var = (q1) this.callback.getValue();
        SnsMethodCalculate.markEndTimeMs("getCallback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        return q1Var;
    }

    public final p getCommentClickListener() {
        SnsMethodCalculate.markStartTimeMs("getCommentClickListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        p pVar = this.commentClickListener;
        SnsMethodCalculate.markEndTimeMs("getCommentClickListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        return pVar;
    }

    public final p getCommentLongClickListener() {
        SnsMethodCalculate.markStartTimeMs("getCommentLongClickListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        p pVar = this.commentLongClickListener;
        SnsMethodCalculate.markEndTimeMs("getCommentLongClickListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        return pVar;
    }

    public final SnsLikesTextView getLikeLayout() {
        SnsMethodCalculate.markStartTimeMs("getLikeLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        Object value = this.likeLayout.getValue();
        o.f(value, "getValue(...)");
        SnsLikesTextView snsLikesTextView = (SnsLikesTextView) value;
        SnsMethodCalculate.markEndTimeMs("getLikeLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        return snsLikesTextView;
    }

    public final nz3.p getSnsInfo() {
        SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        nz3.p pVar = this.snsInfo;
        SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        return pVar;
    }

    public final void i(int i16) {
        SnsMethodCalculate.markStartTimeMs("hideTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        if (i16 < 0) {
            SnsMethodCalculate.markEndTimeMs("hideTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
            return;
        }
        View childAt = getCommentLayout().getChildAt(i16);
        o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        ((ImproveCommentView) childAt).i();
        SnsMethodCalculate.markEndTimeMs("hideTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
    }

    public final CharSequence j(nz3.p info, boolean z16, int i16) {
        SnsMethodCalculate.markStartTimeMs("makeCommentSpan", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        o.g(info, "info");
        Context context = getContext();
        o.f(context, "getContext(...)");
        Object obj = info.getCommentList().get(i16);
        o.f(obj, "get(...)");
        mv5 mv5Var = (mv5) obj;
        SnsMethodCalculate.markStartTimeMs("packageCommentContent", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        qz3.t tVar = new qz3.t(mv5Var, context);
        int type = info.getType();
        String userName = info.getUserName();
        SnsMethodCalculate.markStartTimeMs("enableCommentStory", "com.tencent.mm.plugin.sns.model.SnsConfig");
        j4.g();
        boolean z17 = j4.f154560b;
        SnsMethodCalculate.markEndTimeMs("enableCommentStory", "com.tencent.mm.plugin.sns.model.SnsConfig");
        SnsMethodCalculate.markStartTimeMs("enableLikeStory", "com.tencent.mm.plugin.sns.model.SnsConfig");
        j4.g();
        boolean z18 = j4.f154561c;
        SnsMethodCalculate.markEndTimeMs("enableLikeStory", "com.tencent.mm.plugin.sns.model.SnsConfig");
        CharSequence charSequenceE = q2.e(context, mv5Var, tVar, type, userName, 1, z17, z18, info.g1());
        SnsMethodCalculate.markEndTimeMs("packageCommentContent", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        if (z16) {
            charSequenceE = q2.b((SpannableStringBuilder) charSequenceE);
        }
        SnsMethodCalculate.markEndTimeMs("makeCommentSpan", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        return charSequenceE;
    }

    public final void k(nz3.p pVar, ImproveCommentView improveCommentView, int i16) {
        int i17;
        String str;
        SnsMethodCalculate.markStartTimeMs("setupSingleCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        if (pVar == null) {
            SnsMethodCalculate.markEndTimeMs("setupSingleCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
            return;
        }
        Context context = getContext();
        TimeLineObject timeLineObjectM1 = pVar.m1();
        SnsMethodCalculate.markStartTimeMs("getCommentCollapseTextColorColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (kx3.g.f294502d.y(timeLineObjectM1)) {
            kx3.g.t();
            SnsMethodCalculate.markEndTimeMs("getCommentCollapseTextColorColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            i17 = R.color.af9;
        } else {
            SnsMethodCalculate.markStartTimeMs("getNormalLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            SnsMethodCalculate.markEndTimeMs("getNormalLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            SnsMethodCalculate.markEndTimeMs("getCommentCollapseTextColorColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            i17 = R.color.Link_100;
        }
        int iD = is4.a.d(context, i17);
        boolean z16 = j4.f() > 0;
        CharSequence charSequenceJ = j(pVar, z16, i16);
        improveCommentView.setOnClickListener(new w(this, pVar, i16));
        improveCommentView.setOnLongClickListener(new x(this, pVar, i16));
        Object obj = pVar.getCommentList().get(i16);
        o.f(obj, "get(...)");
        mv5 mv5Var = (mv5) obj;
        int i18 = mv5Var.f405210m;
        String strE = s6.e(pVar.f1(), i18 != 0 ? String.valueOf(i18) : String.valueOf(mv5Var.f405215r));
        y yVar = new y(pVar);
        z zVar = new z(this, pVar, z16, i16);
        String strC1 = pVar.c1();
        o.d(strE);
        SnsMethodCalculate.markStartTimeMs("updateContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        improveCommentView.f159208o = mv5Var;
        improveCommentView.f159209p = charSequenceJ;
        improveCommentView.f159210q = strC1;
        improveCommentView.f159213t = yVar;
        improveCommentView.f159214u = zVar;
        SnsMethodCalculate.markStartTimeMs("updateUIStyle", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        int i19 = i16 == 0 ? 6 : 4;
        improveCommentView.setBackgroundResource(i16 == 0 ? R.drawable.b2v : R.drawable.b1h);
        improveCommentView.setPadding(is4.a.b(improveCommentView.getContext(), 8), is4.a.b(improveCommentView.getContext(), i19), improveCommentView.getPaddingRight(), is4.a.b(improveCommentView.getContext(), 3));
        SnsMethodCalculate.markEndTimeMs("updateUIStyle", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        improveCommentView.m();
        SnsMethodCalculate.markStartTimeMs("updateTranslateLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        if (s6.h(strE, 2)) {
            r6 r6VarF = s6.f(strE);
            str = "updateContent";
            improveCommentView.e(r6VarF, 1, r6VarF.f154887b, r6VarF.f154888c, r6VarF.f154892g);
        } else {
            str = "updateContent";
            improveCommentView.i();
        }
        SnsMethodCalculate.markEndTimeMs("updateTranslateLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        improveCommentView.n(iD);
        improveCommentView.requestLayout();
        n2 n2Var = n2.f161365d;
        improveCommentView.setTag(R.id.twx, n2Var.j(mv5Var));
        if (my3.a.f307780a.a()) {
            int iB = i16 == 0 ? is4.a.b(getContext(), 5) : 0;
            int iB2 = i16 == pVar.getCommentList().size() - 1 ? is4.a.b(getContext(), 5) : 0;
            improveCommentView.getContentTv().setLineSpacing(is4.a.b(getContext(), 6), 1.0f);
            if ((n2Var.n(mv5Var) || n2Var.m(mv5Var)) && !improveCommentView.l()) {
                int iA = is4.a.a(getContext(), 1.0f);
                improveCommentView.setPadding(improveCommentView.getPaddingLeft(), iB + iA, improveCommentView.getPaddingRight(), iA + iB2);
            } else {
                int iA2 = is4.a.a(getContext(), 3.75f);
                improveCommentView.setPadding(improveCommentView.getPaddingLeft(), iB + iA2, improveCommentView.getPaddingRight(), iA2 + iB2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setupSingleCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
    }

    public final void l(int i16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("startTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        if (i16 < 0) {
            SnsMethodCalculate.markEndTimeMs("startTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
            return;
        }
        View childAt = getCommentLayout().getChildAt(i16);
        o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        ((ImproveCommentView) childAt).k();
        SnsMethodCalculate.markEndTimeMs("startTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
    }

    @Override // d04.f
    public void reset() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        this.snsInfo = null;
        dead();
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
    }

    public final void setCommentClickListener(p pVar) {
        SnsMethodCalculate.markStartTimeMs("setCommentClickListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        this.commentClickListener = pVar;
        SnsMethodCalculate.markEndTimeMs("setCommentClickListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
    }

    public final void setCommentLongClickListener(p pVar) {
        SnsMethodCalculate.markStartTimeMs("setCommentLongClickListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        this.commentLongClickListener = pVar;
        SnsMethodCalculate.markEndTimeMs("setCommentLongClickListener", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
    }

    public final void setSnsInfo(nz3.p pVar) {
        SnsMethodCalculate.markStartTimeMs("setSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        this.snsInfo = pVar;
        SnsMethodCalculate.markEndTimeMs("setSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
    }

    public final void setupLayout(nz3.p info) {
        SnsMethodCalculate.markStartTimeMs("setupLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        o.g(info, "info");
        this.snsInfo = info;
        alive();
        setupLikeLayout(info);
        setupDivider(info);
        setupCommentLayout(info);
        getCallback().f160313d = info.g1();
        SnsMethodCalculate.markEndTimeMs("setupLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1] */
    public ImproveInteractionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.callback = h.a(new s(this));
        this.likeLayout = h.a(new v(this));
        this.divider = h.a(new u(this));
        this.commentLayout = h.a(new t(this));
        final b0 b0Var = b0.f50648d;
        this.f159240n = new IListener<SnsCommentUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1
            {
                this.__eventId = -1499688230;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                Object next;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                SnsCommentUpdateEvent event = (SnsCommentUpdateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                o.g(event, "event");
                ImproveInteractionLayout improveInteractionLayout = this.f159241d;
                nz3.p snsInfo = improveInteractionLayout.getSnsInfo();
                boolean z16 = false;
                if (snsInfo == null) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                } else {
                    kv kvVar = event.f52144g;
                    String str = kvVar.f213448a;
                    if (str == null) {
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                        z16 = true;
                    } else {
                        nz3.p snsInfo2 = improveInteractionLayout.getSnsInfo();
                        if (o.b(str, snsInfo2 != null ? snsInfo2.f1() : null)) {
                            String str2 = kvVar.f213449b;
                            Iterator it = snsInfo.getCommentList().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (o.b(n2.f161365d.j((mv5) next), str2)) {
                                    break;
                                }
                            }
                            int iIndexOf = snsInfo.getCommentList().indexOf((mv5) next);
                            int childCount = ImproveInteractionLayout.d(improveInteractionLayout).getChildCount();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= childCount) {
                                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                                    break;
                                }
                                View childAt = ImproveInteractionLayout.d(improveInteractionLayout).getChildAt(i16);
                                o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
                                ImproveCommentView improveCommentView = (ImproveCommentView) childAt;
                                if (o.b(improveCommentView.getTag(R.id.twx), kvVar.f213449b)) {
                                    SnsMethodCalculate.markStartTimeMs("access$setupSingleCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
                                    improveInteractionLayout.k(snsInfo, improveCommentView, iIndexOf);
                                    SnsMethodCalculate.markEndTimeMs("access$setupSingleCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
                                    SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
                                    SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
                                    m2.j(ImproveInteractionLayout.f159232q, "update comment key:" + str2, null);
                                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                                    break;
                                }
                                i16++;
                            }
                        } else {
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                return z16;
            }
        };
        ad.b(getContext()).inflate(R.layout.bko, (ViewGroup) this, true);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1] */
    public ImproveInteractionLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.callback = h.a(new s(this));
        this.likeLayout = h.a(new v(this));
        this.divider = h.a(new u(this));
        this.commentLayout = h.a(new t(this));
        final b0 b0Var = b0.f50648d;
        this.f159240n = new IListener<SnsCommentUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1
            {
                this.__eventId = -1499688230;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                Object next;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                SnsCommentUpdateEvent event = (SnsCommentUpdateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                o.g(event, "event");
                ImproveInteractionLayout improveInteractionLayout = this.f159241d;
                nz3.p snsInfo = improveInteractionLayout.getSnsInfo();
                boolean z16 = false;
                if (snsInfo == null) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                } else {
                    kv kvVar = event.f52144g;
                    String str = kvVar.f213448a;
                    if (str == null) {
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                        z16 = true;
                    } else {
                        nz3.p snsInfo2 = improveInteractionLayout.getSnsInfo();
                        if (o.b(str, snsInfo2 != null ? snsInfo2.f1() : null)) {
                            String str2 = kvVar.f213449b;
                            Iterator it = snsInfo.getCommentList().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (o.b(n2.f161365d.j((mv5) next), str2)) {
                                    break;
                                }
                            }
                            int iIndexOf = snsInfo.getCommentList().indexOf((mv5) next);
                            int childCount = ImproveInteractionLayout.d(improveInteractionLayout).getChildCount();
                            int i162 = 0;
                            while (true) {
                                if (i162 >= childCount) {
                                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                                    break;
                                }
                                View childAt = ImproveInteractionLayout.d(improveInteractionLayout).getChildAt(i162);
                                o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
                                ImproveCommentView improveCommentView = (ImproveCommentView) childAt;
                                if (o.b(improveCommentView.getTag(R.id.twx), kvVar.f213449b)) {
                                    SnsMethodCalculate.markStartTimeMs("access$setupSingleCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
                                    improveInteractionLayout.k(snsInfo, improveCommentView, iIndexOf);
                                    SnsMethodCalculate.markEndTimeMs("access$setupSingleCommentLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
                                    SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
                                    SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
                                    m2.j(ImproveInteractionLayout.f159232q, "update comment key:" + str2, null);
                                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                                    break;
                                }
                                i162++;
                            }
                        } else {
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$commentUpdateListener$1");
                return z16;
            }
        };
        ad.b(getContext()).inflate(R.layout.bko, (ViewGroup) this, true);
    }
}
