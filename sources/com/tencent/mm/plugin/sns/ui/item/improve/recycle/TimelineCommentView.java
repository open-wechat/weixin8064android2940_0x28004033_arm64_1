package com.tencent.mm.plugin.sns.ui.item.improve.recycle;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.r6;
import com.tencent.mm.plugin.sns.model.s6;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsLikesTextView;
import com.tencent.mm.plugin.sns.ui.SnsTranslateResultView;
import com.tencent.mm.plugin.sns.ui.TranslateCommentTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.u1;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout;
import com.tencent.mm.plugin.sns.ui.widget.q2;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import d04.a;
import d04.b;
import d04.c;
import d04.e;
import d04.f;
import di5.q;
import di5.r;
import h65.j;
import ia0.f1;
import ja0.k0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import qu3.o0;
import qy1.d;
import wq4.mv5;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\b\u0016\u0012\b\u00100\u001a\u0004\u0018\u00010/\u00a2\u0006\u0004\b1\u00102B\u001d\b\u0016\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\b\u00104\u001a\u0004\u0018\u000103\u00a2\u0006\u0004\b1\u00105B%\b\u0016\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\b\u00104\u001a\u0004\u0018\u000103\u0012\u0006\u00106\u001a\u00020\u001f\u00a2\u0006\u0004\b1\u00107R\u001b\u0010\b\u001a\u00020\u00038FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0011\u001a\u00020\u00018FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u0005\u001a\u0004\b\u000f\u0010\u0010RB\u0010\u001d\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR<\u0010&\u001a\u001c\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-\u00a8\u00068"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/recycle/TimelineCommentView;", "Landroid/widget/LinearLayout;", "Ld04/f;", "Lcom/tencent/mm/plugin/sns/ui/SnsLikesTextView;", "d", "Loh5/g;", "getLikeLayout", "()Lcom/tencent/mm/plugin/sns/ui/SnsLikesTextView;", "likeLayout", "Landroid/view/View;", "e", "getDivider", "()Landroid/view/View;", "divider", "f", "getCommentLayout", "()Landroid/widget/LinearLayout;", "commentLayout", "Lkotlin/Function4;", "Lwq4/mv5;", "", "", "Loh5/f0;", "i", "Ldi5/r;", "getCommentClickListener", "()Ldi5/r;", "setCommentClickListener", "(Ldi5/r;)V", "commentClickListener", "Lkotlin/Function3;", "", "m", "Ldi5/q;", "getCommentLongClickListener", "()Ldi5/q;", "setCommentLongClickListener", "(Ldi5/q;)V", "commentLongClickListener", "Landroid/view/View$OnClickListener;", "n", "Landroid/view/View$OnClickListener;", "getSingleCommentCollapseClickListener", "()Landroid/view/View$OnClickListener;", "setSingleCommentCollapseClickListener", "(Landroid/view/View$OnClickListener;)V", "singleCommentCollapseClickListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class TimelineCommentView extends LinearLayout implements f {

    /* renamed from: d, reason: from kotlin metadata */
    public final g likeLayout;

    /* renamed from: e, reason: from kotlin metadata */
    public final g divider;

    /* renamed from: f, reason: from kotlin metadata */
    public final g commentLayout;

    /* renamed from: g */
    public final int f159442g;

    /* renamed from: h */
    public final boolean f159443h;

    /* renamed from: i, reason: from kotlin metadata */
    public r commentClickListener;

    /* renamed from: m, reason: from kotlin metadata */
    public q commentLongClickListener;

    /* renamed from: n, reason: from kotlin metadata */
    public View.OnClickListener singleCommentCollapseClickListener;

    public TimelineCommentView(Context context) {
        super(context);
        this.likeLayout = h.a(new c(this));
        this.divider = h.a(new b(this));
        this.commentLayout = h.a(new a(this));
        SnsMethodCalculate.markStartTimeMs("getLikeCollapseLines", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        int iD1 = x8.D1(d.g().j("clicfg_sns_like_collapse_lines", "0", false, true), 0);
        SnsMethodCalculate.markEndTimeMs("getLikeCollapseLines", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        this.f159442g = iD1;
        SnsMethodCalculate.markStartTimeMs("enableLikeCollapse", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        boolean z16 = x8.D1(d.g().j("clicfg_sns_like_collapse_enable", "0", false, true), 0) == 1;
        SnsMethodCalculate.markEndTimeMs("enableLikeCollapse", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        this.f159443h = z16;
        setBackgroundResource(R.drawable.adw);
        setOrientation(1);
    }

    private final View getDivider() {
        SnsMethodCalculate.markStartTimeMs("getDivider", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        View view = (View) this.divider.getValue();
        SnsMethodCalculate.markEndTimeMs("getDivider", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        return view;
    }

    public final void a(vs vsVar, int i16) {
        SnsLikesTextView snsLikesTextView;
        int i17;
        String str;
        String str2;
        LinearLayout linearLayout;
        int i18;
        r6 r6Var;
        boolean z16;
        View view;
        int i19;
        String str3;
        int i26;
        String str4;
        int i27;
        String str5;
        vs vsVar2;
        int i28;
        vs vsVar3;
        mv5 mv5Var;
        String str6;
        int i29;
        View view2;
        String str7;
        int i36;
        int i37;
        View view3;
        View view4;
        vs struct = vsVar;
        String str8 = "loadCommentData";
        String str9 = "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView";
        SnsMethodCalculate.markStartTimeMs("loadCommentData", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        o.g(struct, "struct");
        b65.c cVar = struct.V;
        boolean z17 = (cVar != null ? cVar.b() : 0) > 0;
        b65.c cVar2 = struct.W;
        boolean z18 = (cVar2 != null ? cVar2.b() : 0) > 0;
        SnsLikesTextView likeLayout = getLikeLayout();
        if (z17) {
            SnsMethodCalculate.markStartTimeMs("loadLikeLayout", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
            b65.c cVar3 = struct.V;
            if (cVar3 != null) {
                cVar3.b();
            }
            snsLikesTextView = likeLayout;
            getLikeLayout().c(struct.V, i16, struct.f160854h, this.f159442g, this.f159443h, vsVar, false);
            SnsMethodCalculate.markEndTimeMs("loadLikeLayout", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
            i17 = 0;
        } else {
            snsLikesTextView = likeLayout;
            i17 = 8;
        }
        snsLikesTextView.setVisibility(i17);
        View divider = getDivider();
        int i38 = (z17 && z18) ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i38));
        Collections.reverse(arrayList);
        ie0.a.d(divider, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/improve/recycle/TimelineCommentView", "loadCommentData", "(Lcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        divider.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(divider, "com/tencent/mm/plugin/sns/ui/item/improve/recycle/TimelineCommentView", "loadCommentData", "(Lcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinearLayout commentLayout = getCommentLayout();
        if (z18) {
            String str10 = "loadCommentLayout";
            SnsMethodCalculate.markStartTimeMs("loadCommentLayout", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
            struct.f160846c.CommentUserList.size();
            LinkedList<mv5> linkedList = struct.f160846c.CommentUserList;
            SnsInfo mSnsInfo = struct.f160842a;
            o.f(mSnsInfo, "mSnsInfo");
            b65.c cVar4 = struct.W;
            LinearLayout commentLayout2 = getCommentLayout();
            int childCount = commentLayout2.getChildCount();
            int iB = cVar4.b();
            if (childCount > iB) {
                for (int i39 = iB; i39 < childCount; i39++) {
                    View childAt = commentLayout2.getChildAt(iB);
                    commentLayout2.removeViewAt(iB);
                    if (childAt instanceof SnsCommentCollapseLayout) {
                        d04.g.f207349a.b(childAt);
                    }
                }
            }
            int iB2 = cVar4.b();
            int i46 = 0;
            int i47 = 0;
            while (i47 < iB2) {
                j jVar = (j) cVar4.a(i47);
                Long l16 = (Long) jVar.a(0);
                String str11 = (String) jVar.a(1);
                String str12 = (String) jVar.a(2);
                int i48 = iB2;
                String str13 = (String) jVar.a(3);
                LinearLayout linearLayout2 = commentLayout;
                CharSequence charSequence = (CharSequence) jVar.a(4);
                String str14 = (String) jVar.a(5);
                String str15 = str10;
                CharSequence charSequence2 = (CharSequence) jVar.a(6);
                if (!x8.K0(str14)) {
                    o.d(l16);
                    l16.longValue();
                }
                o.d(l16);
                l16.longValue();
                mv5 mv5Var2 = linkedList.get(i47);
                int i49 = mv5Var2.f405217t;
                int i56 = mv5Var2.f405216s;
                ArrayList commentTranslateInfo = struct.f160851e0;
                mv5 mv5Var3 = mv5Var2;
                o.f(commentTranslateInfo, "commentTranslateInfo");
                String mSnsId = struct.f160855i;
                int i57 = i47;
                o.f(mSnsId, "mSnsId");
                String str16 = str8;
                long jLongValue = l16.longValue();
                SnsMethodCalculate.markStartTimeMs("getCommentTranslateInfo", str9);
                LinkedList<mv5> linkedList2 = linkedList;
                if (commentTranslateInfo.size() <= 0) {
                    SnsMethodCalculate.markEndTimeMs("getCommentTranslateInfo", str9);
                } else {
                    Iterator it = commentTranslateInfo.iterator();
                    while (it.hasNext()) {
                        r6 r6Var2 = (r6) it.next();
                        Iterator it5 = it;
                        String str17 = r6Var2.f154886a;
                        if (str17 != null) {
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(jLongValue);
                            long j16 = jLongValue;
                            sb6.append("");
                            if (o.b(str17, s6.e(mSnsId, sb6.toString()))) {
                                SnsMethodCalculate.markEndTimeMs("getCommentTranslateInfo", str9);
                                r6Var = r6Var2;
                                break;
                            } else {
                                it = it5;
                                jLongValue = j16;
                            }
                        } else {
                            it = it5;
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("getCommentTranslateInfo", str9);
                }
                r6Var = null;
                if (r6Var != null && r6Var.f154890e) {
                    s6.k(r6Var.f154886a, 2);
                }
                if (i46 >= childCount) {
                    if (r6Var == null || r6Var.f154890e) {
                        d04.g gVar = d04.g.f207349a;
                        Context context = getContext();
                        o.f(context, "getContext(...)");
                        View viewA = gVar.a(SnsCommentCollapseLayout.class, context);
                        SnsCommentCollapseLayout snsCommentCollapseLayout = (SnsCommentCollapseLayout) viewA;
                        snsCommentCollapseLayout.e(1, 15 * is4.a.q(getContext()));
                        snsCommentCollapseLayout.setTextColor(getContext().getResources().getColor(R.color.FG_0_5));
                        snsCommentCollapseLayout.setGravity(16);
                        view4 = viewA;
                    } else {
                        TranslateCommentTextView translateCommentTextView = new TranslateCommentTextView(getContext());
                        float f16 = 15;
                        translateCommentTextView.getTranslateResultView().i(1, is4.a.q(getContext()) * f16);
                        translateCommentTextView.getOriginCommentTextView().setTextSize(1, f16 * is4.a.q(getContext()));
                        view4 = translateCommentTextView;
                    }
                    z16 = true;
                    view = view4;
                } else {
                    View childAt2 = commentLayout2.getChildAt(i46);
                    o.f(childAt2, "getChildAt(...)");
                    z16 = false;
                    view = childAt2;
                }
                if (r6Var != null) {
                    if (view instanceof TranslateCommentTextView) {
                        i36 = i46;
                        i37 = 1;
                        view3 = view;
                    } else {
                        commentLayout2.removeView(view);
                        TranslateCommentTextView translateCommentTextView2 = new TranslateCommentTextView(getContext());
                        commentLayout2.addView(translateCommentTextView2, i46);
                        SnsTranslateResultView translateResultView = translateCommentTextView2.getTranslateResultView();
                        translateResultView.getClass();
                        SnsMethodCalculate.markStartTimeMs("initWhenUse", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
                        SnsMethodCalculate.markStartTimeMs("hasInit", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
                        i36 = i46;
                        boolean z19 = translateResultView.f157747d != null;
                        SnsMethodCalculate.markEndTimeMs("hasInit", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
                        if (z19) {
                            SnsMethodCalculate.markEndTimeMs("initWhenUse", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
                        } else {
                            translateResultView.e();
                            SnsMethodCalculate.markEndTimeMs("initWhenUse", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
                        }
                        float f17 = 15;
                        i37 = 1;
                        translateCommentTextView2.getTranslateResultView().i(1, is4.a.q(translateCommentTextView2.getContext()) * f17);
                        translateCommentTextView2.getOriginCommentTextView().setTextSize(1, f17 * is4.a.q(translateCommentTextView2.getContext()));
                        view3 = translateCommentTextView2;
                    }
                    View view5 = view3;
                    view5.setOnTouchListener(null);
                    TranslateCommentTextView translateCommentTextView3 = (TranslateCommentTextView) view5;
                    TextView originCommentTextView = translateCommentTextView3.getOriginCommentTextView();
                    o.f(originCommentTextView, "getOriginCommentTextView(...)");
                    o.d(charSequence2);
                    o.d(charSequence);
                    i19 = childCount;
                    str5 = str13;
                    i27 = i36;
                    int i58 = i37;
                    i26 = i57;
                    String str18 = str9;
                    str3 = str12;
                    str4 = str16;
                    b(originCommentTextView, charSequence2, charSequence, i49, i56, mv5Var3);
                    if (!r6Var.f154889d) {
                        translateCommentTextView3.c();
                    } else if (r6Var.f154890e) {
                        translateCommentTextView3.getTranslateResultView().setVisibility(8);
                        vsVar3 = vsVar;
                        view2 = view5;
                        i29 = i58;
                        i28 = 0;
                        str6 = str18;
                        mv5Var = mv5Var3;
                    } else {
                        translateCommentTextView3.a(r6Var, r6Var.f154887b, r6Var.f154888c);
                    }
                    vsVar3 = vsVar;
                    view2 = view5;
                    i29 = i58;
                    i28 = 0;
                    str6 = str18;
                    mv5Var = mv5Var3;
                } else {
                    String str19 = str9;
                    i19 = childCount;
                    str3 = str12;
                    i26 = i57;
                    str4 = str16;
                    i27 = i46;
                    str5 = str13;
                    View view6 = view;
                    if (!z16) {
                        boolean z26 = view instanceof TranslateCommentTextView;
                        view6 = view;
                        if (z26) {
                            commentLayout2.removeView(view);
                            SnsCommentCollapseLayout snsCommentCollapseLayout2 = new SnsCommentCollapseLayout(getContext());
                            commentLayout2.addView(snsCommentCollapseLayout2, i27);
                            snsCommentCollapseLayout2.e(1, 15 * is4.a.q(snsCommentCollapseLayout2.getContext()));
                            view6 = snsCommentCollapseLayout2;
                        }
                    }
                    View view7 = view6;
                    if (view7 instanceof SnsCommentCollapseLayout) {
                        ((SnsCommentCollapseLayout) view7).e(1, 15 * is4.a.q(view7.getContext()));
                        SnsCommentCollapseLayout snsCommentCollapseLayout3 = (SnsCommentCollapseLayout) view7;
                        snsCommentCollapseLayout3.setOpClickListener(this.singleCommentCollapseClickListener);
                        w0 w0Var = new w0(getContext());
                        w0Var.f180835n = null;
                        w0Var.f180836o = -1;
                        if (q2.i(mSnsInfo, mv5Var3.f405204d)) {
                            vsVar2 = vsVar;
                            SnsInfo snsInfo = vsVar2.f160842a;
                            Context context2 = getContext();
                            mv5Var3 = mv5Var3;
                            Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
                            i28 = 0;
                            o0 o0Var = new o0(snsInfo, activity, 0);
                            int i59 = vsVar2.f160849d0;
                            w0Var.f180835n = o0Var;
                            w0Var.f180836o = i59;
                            w0Var.f180837p = 31;
                        } else {
                            vsVar2 = vsVar;
                            mv5Var3 = mv5Var3;
                            i28 = 0;
                        }
                        snsCommentCollapseLayout3.setPressTouchListener(w0Var);
                    } else {
                        vsVar2 = vsVar;
                        i28 = 0;
                    }
                    CharSequence[] charSequenceArr = new CharSequence[2];
                    charSequenceArr[i28] = charSequence2;
                    charSequenceArr[1] = charSequence;
                    o.d(charSequence2);
                    o.d(charSequence);
                    SnsMethodCalculate.markStartTimeMs("attachStatusSpan", str19);
                    ((f1) ((k0) n0.c(k0.class))).Sa(view7, charSequence);
                    SnsMethodCalculate.markEndTimeMs("attachStatusSpan", str19);
                    CharSequence charSequence3 = charSequenceArr[i28];
                    o.f(charSequence3, "get(...)");
                    CharSequence charSequence4 = charSequenceArr[1];
                    o.f(charSequence4, "get(...)");
                    vsVar3 = vsVar2;
                    mv5Var = mv5Var3;
                    str6 = str19;
                    b(view7, charSequence3, charSequence4, i49, i56, mv5Var);
                    i29 = i28;
                    view2 = view7;
                }
                if (i27 > 0) {
                    if (i29 != 0) {
                        view2.setPadding(is4.a.b(getContext(), 8), is4.a.b(getContext(), 4), is4.a.b(getContext(), i28), is4.a.b(getContext(), 3));
                    } else {
                        view2.setPadding(is4.a.b(getContext(), 8), is4.a.b(getContext(), 4), is4.a.b(getContext(), 0), is4.a.b(getContext(), 3));
                    }
                    if (i27 == cVar4.b() - 1) {
                        view2.setBackgroundResource(R.drawable.b2v);
                    } else {
                        view2.setBackgroundResource(R.drawable.b1h);
                    }
                } else {
                    if (i29 != 0) {
                        view2.setPadding(is4.a.b(getContext(), 8), is4.a.b(getContext(), 6), is4.a.b(getContext(), 0), is4.a.b(getContext(), 3));
                    } else {
                        view2.setPadding(is4.a.b(getContext(), 8), is4.a.b(getContext(), 6), is4.a.b(getContext(), 0), is4.a.b(getContext(), 3));
                    }
                    view2.setBackgroundResource(R.drawable.b2u);
                }
                if (i29 != 0) {
                    int iH = is4.a.h(getContext(), R.dimen.j3);
                    SnsMethodCalculate.markStartTimeMs("setSplitPadding", "com.tencent.mm.plugin.sns.ui.TranslateCommentTextView");
                    ((TranslateCommentTextView) view2).f157927e.getSplitlineView().setPadding(0, 0, iH, 0);
                    SnsMethodCalculate.markEndTimeMs("setSplitPadding", "com.tencent.mm.plugin.sns.ui.TranslateCommentTextView");
                }
                if (q2.j(mv5Var)) {
                    view2.setOnLongClickListener(null);
                    view2.setOnClickListener(null);
                    str7 = str5;
                } else {
                    view2.setOnLongClickListener(new d04.d(this, view2));
                    str7 = str5;
                    view2.setOnClickListener(new e(this, mv5Var, str3, str7));
                }
                String str20 = vsVar3.f160854h;
                String str21 = vsVar3.f160855i;
                String str22 = vsVar3.f160870x;
                TimeLineObject timeLineObject = vsVar3.f160844b;
                view2.setTag(new u1(str20, str21, mv5Var, str11, str7, view2, 1, str22, timeLineObject != null ? timeLineObject.Id : null));
                if (z16) {
                    commentLayout2.removeView(view2);
                    commentLayout2.addView(view2);
                }
                i46 = i27 + 1;
                i47 = i26 + 1;
                str9 = str6;
                struct = vsVar3;
                childCount = i19;
                iB2 = i48;
                commentLayout = linearLayout2;
                str10 = str15;
                linkedList = linkedList2;
                str8 = str4;
            }
            str2 = str8;
            String str23 = str10;
            str = str9;
            SnsMethodCalculate.markEndTimeMs(str23, str);
            i18 = 0;
            linearLayout = commentLayout;
        } else {
            str = "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView";
            str2 = "loadCommentData";
            linearLayout = commentLayout;
            i18 = 8;
        }
        linearLayout.setVisibility(i18);
        SnsMethodCalculate.markEndTimeMs(str2, str);
    }

    public final void b(View view, CharSequence charSequence, CharSequence charSequence2, int i16, int i17, mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("spanCommentTextView", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        if (view instanceof SnsCommentCollapseLayout) {
            ((SnsCommentCollapseLayout) view).d(charSequence, charSequence2, i16, i17, mv5Var.f405222y);
        } else if (view instanceof TextView) {
            ((TextView) view).setText(charSequence);
        }
        hx3.b.f265595a.b(view, mv5Var);
        SnsMethodCalculate.markEndTimeMs("spanCommentTextView", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
    }

    public final r getCommentClickListener() {
        SnsMethodCalculate.markStartTimeMs("getCommentClickListener", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        r rVar = this.commentClickListener;
        SnsMethodCalculate.markEndTimeMs("getCommentClickListener", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        return rVar;
    }

    public final LinearLayout getCommentLayout() {
        SnsMethodCalculate.markStartTimeMs("getCommentLayout", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        LinearLayout linearLayout = (LinearLayout) this.commentLayout.getValue();
        SnsMethodCalculate.markEndTimeMs("getCommentLayout", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        return linearLayout;
    }

    public final q getCommentLongClickListener() {
        SnsMethodCalculate.markStartTimeMs("getCommentLongClickListener", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        q qVar = this.commentLongClickListener;
        SnsMethodCalculate.markEndTimeMs("getCommentLongClickListener", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        return qVar;
    }

    public final SnsLikesTextView getLikeLayout() {
        SnsMethodCalculate.markStartTimeMs("getLikeLayout", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        SnsLikesTextView snsLikesTextView = (SnsLikesTextView) this.likeLayout.getValue();
        SnsMethodCalculate.markEndTimeMs("getLikeLayout", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        return snsLikesTextView;
    }

    public final View.OnClickListener getSingleCommentCollapseClickListener() {
        SnsMethodCalculate.markStartTimeMs("getSingleCommentCollapseClickListener", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        View.OnClickListener onClickListener = this.singleCommentCollapseClickListener;
        SnsMethodCalculate.markEndTimeMs("getSingleCommentCollapseClickListener", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        return onClickListener;
    }

    @Override // d04.f
    public void reset() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        this.commentClickListener = null;
        this.commentLongClickListener = null;
        this.singleCommentCollapseClickListener = null;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
    }

    public final void setCommentClickListener(r rVar) {
        SnsMethodCalculate.markStartTimeMs("setCommentClickListener", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        this.commentClickListener = rVar;
        SnsMethodCalculate.markEndTimeMs("setCommentClickListener", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
    }

    public final void setCommentLongClickListener(q qVar) {
        SnsMethodCalculate.markStartTimeMs("setCommentLongClickListener", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        this.commentLongClickListener = qVar;
        SnsMethodCalculate.markEndTimeMs("setCommentLongClickListener", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
    }

    public final void setSingleCommentCollapseClickListener(View.OnClickListener onClickListener) {
        SnsMethodCalculate.markStartTimeMs("setSingleCommentCollapseClickListener", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
        this.singleCommentCollapseClickListener = onClickListener;
        SnsMethodCalculate.markEndTimeMs("setSingleCommentCollapseClickListener", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView");
    }

    public TimelineCommentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.likeLayout = h.a(new c(this));
        this.divider = h.a(new b(this));
        this.commentLayout = h.a(new a(this));
        SnsMethodCalculate.markStartTimeMs("getLikeCollapseLines", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        int iD1 = x8.D1(d.g().j("clicfg_sns_like_collapse_lines", "0", false, true), 0);
        SnsMethodCalculate.markEndTimeMs("getLikeCollapseLines", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        this.f159442g = iD1;
        SnsMethodCalculate.markStartTimeMs("enableLikeCollapse", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        boolean z16 = x8.D1(d.g().j("clicfg_sns_like_collapse_enable", "0", false, true), 0) == 1;
        SnsMethodCalculate.markEndTimeMs("enableLikeCollapse", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        this.f159443h = z16;
        setBackgroundResource(R.drawable.adw);
        setOrientation(1);
    }

    public TimelineCommentView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.likeLayout = h.a(new c(this));
        this.divider = h.a(new b(this));
        this.commentLayout = h.a(new a(this));
        SnsMethodCalculate.markStartTimeMs("getLikeCollapseLines", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        int iD1 = x8.D1(d.g().j("clicfg_sns_like_collapse_lines", "0", false, true), 0);
        SnsMethodCalculate.markEndTimeMs("getLikeCollapseLines", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        this.f159442g = iD1;
        SnsMethodCalculate.markStartTimeMs("enableLikeCollapse", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        boolean z16 = x8.D1(d.g().j("clicfg_sns_like_collapse_enable", "0", false, true), 0) == 1;
        SnsMethodCalculate.markEndTimeMs("enableLikeCollapse", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        this.f159443h = z16;
        setBackgroundResource(R.drawable.adw);
        setOrientation(1);
    }
}
