package jz3;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.p5;
import com.tencent.mm.plugin.sns.ui.vk;
import com.tencent.mm.plugin.ting.widget.MusicView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.ad;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import f74.k8;
import f74.w4;
import gf5.fz;
import gf5.n20;
import java.util.ArrayList;
import java.util.Collections;
import jz3.a3;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import nz3.p;
import pz3.a;
import vj.i9;
import wq4.r50;
import wq4.rh4;

/* loaded from: classes4.dex */
public final class a3 extends i2 {

    /* renamed from: v1, reason: collision with root package name */
    public static final /* synthetic */ int f284911v1 = 0;

    /* renamed from: p1, reason: collision with root package name */
    public View f284912p1;

    /* renamed from: q1, reason: collision with root package name */
    public final oh5.g f284913q1;

    /* renamed from: r1, reason: collision with root package name */
    public final oh5.g f284914r1;

    /* renamed from: s1, reason: collision with root package name */
    public final oh5.g f284915s1;

    /* renamed from: t1, reason: collision with root package name */
    public final oh5.g f284916t1;

    /* renamed from: u1, reason: collision with root package name */
    public final IListener f284917u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f284913q1 = oh5.h.a(new u2(this));
        this.f284914r1 = oh5.h.a(new v2(this));
        this.f284915s1 = oh5.h.a(new w2(this));
        this.f284916t1 = oh5.h.a(new z2(this));
        final androidx.lifecycle.y lifecycleOwner = getLifecycleOwner();
        this.f284917u1 = new IListener<MusicPlayerEvent>(lifecycleOwner) { // from class: com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$musicPlayerListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                a3 a3Var;
                MusicView musicViewQ;
                p pVarK;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$musicPlayerListener$1");
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$musicPlayerListener$1");
                o.g(event, "event");
                int i16 = event.f51857g.f213155a;
                if ((i16 == 0 || i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4 || i16 == 7) && (musicViewQ = a3.Q((a3Var = this.f159171d))) != null) {
                    a data = a3Var.getData();
                    musicViewQ.a(true, vk.b((data == null || (pVarK = data.k()) == null) ? null : pVarK.m1()));
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$musicPlayerListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem$musicPlayerListener$1");
                return false;
            }
        };
    }

    public static final /* synthetic */ MusicView Q(a3 a3Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMusicView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        MusicView musicView = a3Var.getMusicView();
        SnsMethodCalculate.markEndTimeMs("access$getMusicView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        return musicView;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007f A[PHI: r5
  0x007f: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:65:0x00bd, B:38:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void R(jz3.a3 r11, com.tencent.mm.protocal.protobuf.TimeLineObject r12, wq4.q84 r13, gf5.fz r14) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.a3.R(jz3.a3, com.tencent.mm.protocal.protobuf.TimeLineObject, wq4.q84, gf5.fz):void");
    }

    private final View getMusicMvRoot() {
        SnsMethodCalculate.markStartTimeMs("getMusicMvRoot", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        View view = (View) ((oh5.n) this.f284913q1).getValue();
        SnsMethodCalculate.markEndTimeMs("getMusicMvRoot", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        return view;
    }

    private final MusicView getMusicView() {
        SnsMethodCalculate.markStartTimeMs("getMusicView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        MusicView musicView = (MusicView) ((oh5.n) this.f284914r1).getValue();
        SnsMethodCalculate.markEndTimeMs("getMusicView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        return musicView;
    }

    private final ViewGroup getMusicViewContainer() {
        SnsMethodCalculate.markStartTimeMs("getMusicViewContainer", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f284915s1).getValue();
        SnsMethodCalculate.markEndTimeMs("getMusicViewContainer", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        return viewGroup;
    }

    private final ViewGroup getRoot() {
        SnsMethodCalculate.markStartTimeMs("getRoot", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f284916t1).getValue();
        SnsMethodCalculate.markEndTimeMs("getRoot", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        return viewGroup;
    }

    @Override // jz3.c2
    public boolean B() {
        SnsMethodCalculate.markStartTimeMs("enableRepeatLoad", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("enableRepeatLoad", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        return true;
    }

    @Override // jz3.c2
    public Object E(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new t2(this, null), continuation);
        SnsMethodCalculate.markEndTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        return objG;
    }

    public final void S(int i16, ViewGroup viewGroup) {
        MusicView musicView;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        SnsMethodCalculate.markStartTimeMs("updateMusicViewWidth", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        if (viewGroup == null) {
            SnsMethodCalculate.markEndTimeMs("updateMusicViewWidth", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = null;
        if (!(layoutParams3 != null && layoutParams3.width == i16)) {
            ViewGroup.LayoutParams layoutParams5 = viewGroup.getLayoutParams();
            if (layoutParams5 != null) {
                layoutParams5.width = i16;
            } else {
                layoutParams5 = null;
            }
            viewGroup.setLayoutParams(layoutParams5);
        }
        MusicView musicView2 = getMusicView();
        if (!((musicView2 == null || (layoutParams2 = musicView2.getLayoutParams()) == null || layoutParams2.width != i16) ? false : true) && (musicView = getMusicView()) != null) {
            MusicView musicView3 = getMusicView();
            if (musicView3 != null && (layoutParams = musicView3.getLayoutParams()) != null) {
                layoutParams.width = i16;
                layoutParams4 = layoutParams;
            }
            musicView.setLayoutParams(layoutParams4);
        }
        SnsMethodCalculate.markEndTimeMs("updateMusicViewWidth", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // kz3.f1, jz3.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(c75.s0 r18, pz3.a r19, int r20, boolean r21, kotlin.coroutines.Continuation r22) {
        /*
            r17 = this;
            r6 = r17
            r0 = r22
            java.lang.String r7 = "onBindViewHolder"
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
            boolean r1 = r0 instanceof jz3.x2
            if (r1 == 0) goto L1f
            r1 = r0
            jz3.x2 r1 = (jz3.x2) r1
            int r2 = r1.f285184g
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L1f
            int r2 = r2 - r3
            r1.f285184g = r2
            goto L24
        L1f:
            jz3.x2 r1 = new jz3.x2
            r1.<init>(r6, r0)
        L24:
            r5 = r1
            java.lang.Object r0 = r5.f285182e
            uh5.a r9 = uh5.a.f373049d
            int r1 = r5.f285184g
            r2 = 1
            if (r1 == 0) goto L43
            if (r1 != r2) goto L38
            java.lang.Object r1 = r5.f285181d
            jz3.a3 r1 = (jz3.a3) r1
            kotlin.ResultKt.throwOnFailure(r0)
            goto L9f
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            throw r0
        L43:
            kotlin.ResultKt.throwOnFailure(r0)
            java.util.ArrayList r0 = kz3.f1.J(r17)
            java.util.Iterator r0 = r0.iterator()
        L4e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5f
            java.lang.Object r1 = r0.next()
            kz3.g r1 = (kz3.g) r1
            boolean r3 = r1 instanceof kz3.u0
            if (r3 == 0) goto L4e
            goto L60
        L5f:
            r1 = 0
        L60:
            if (r1 != 0) goto L86
            kz3.u0 r0 = new kz3.u0
            android.content.Context r1 = r17.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.o.f(r1, r3)
            r0.<init>(r1)
            android.view.View r11 = r17.getMusicMvRoot()
            r12 = 0
            r13 = 1
            r14 = 0
            r15 = 10
            r16 = 0
            r10 = r0
            kz3.g.l(r10, r11, r12, r13, r14, r15, r16)
            java.util.ArrayList r1 = r17.getClickInstanceList()
            r1.add(r0)
        L86:
            r5.f285181d = r6
            r5.f285184g = r2
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            java.lang.Object r0 = super.c(r1, r2, r3, r4, r5)
            if (r0 != r9) goto L9e
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            return r9
        L9e:
            r1 = r6
        L9f:
            com.tencent.mm.sdk.event.IListener r0 = r1.f284917u1
            r0.dead()
            com.tencent.mm.sdk.event.IListener r0 = r1.f284917u1
            r0.alive()
            oh5.f0 r0 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.a3.c(c75.s0, pz3.a, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.w1
    public int getViewType() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        return 24;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // jz3.g2, jz3.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object h(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            java.lang.String r0 = "onViewRecycled"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r8 instanceof jz3.y2
            if (r2 == 0) goto L1b
            r2 = r8
            jz3.y2 r2 = (jz3.y2) r2
            int r3 = r2.f285195g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f285195g = r3
            goto L20
        L1b:
            jz3.y2 r2 = new jz3.y2
            r2.<init>(r7, r8)
        L20:
            java.lang.Object r8 = r2.f285193e
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f285195g
            oh5.f0 r5 = oh5.f0.f319900a
            r6 = 1
            if (r4 == 0) goto L40
            if (r4 != r6) goto L35
            java.lang.Object r2 = r2.f285192d
            jz3.a3 r2 = (jz3.a3) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L51
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r8
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            r2.f285192d = r7
            r2.f285195g = r6
            super.h(r2)
            if (r5 != r3) goto L50
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L50:
            r2 = r7
        L51:
            com.tencent.mm.sdk.event.IListener r8 = r2.f284917u1
            r8.dead()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.a3.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.w1
    public oh5.l k() {
        SnsMethodCalculate.markStartTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        View viewInflate = ad.b(getContext()).inflate(R.layout.csk, (ViewGroup) this, false);
        this.f284912p1 = viewInflate;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams.f6583s = 0;
        oh5.l lVar = new oh5.l(viewInflate, layoutParams);
        SnsMethodCalculate.markEndTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        return lVar;
    }

    @Override // jz3.w1, jz3.s0
    public String name() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        return "MusicImproveTimelineItem";
    }

    @Override // jz3.g2
    public void r() {
        fz fzVarB;
        n20 n20VarGa;
        nz3.p pVarK;
        TimeLineObject timeLineObjectM1;
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("loadAppNameView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
        pz3.a data = getData();
        rh4 rh4Var = (data == null || (pVarK = data.k()) == null || (timeLineObjectM1 = pVarK.m1()) == null || (r50Var = timeLineObjectM1.ContentObj) == null) ? null : r50Var.f408762w;
        if (rh4Var == null || rh4Var.getInteger(18) <= 0 || (fzVarB = w4.b(rh4Var.getString(19))) == null || (n20VarGa = ((k8) ((i9) bv4.n0.c(i9.class))).ga(fzVarB)) == null) {
            super.r();
            getAppNameStub().invalidate();
            getAppNameStub().requestLayout();
            SnsMethodCalculate.markEndTimeMs("loadAppNameView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
            return;
        }
        if (getAppNameStub() instanceof ViewStub) {
            TextView textViewL = w1.l(this, true, R.color.f36338a62, R.dimen.f36736j4, true, 0, 0, null, 112, null);
            textViewL.setEllipsize(TextUtils.TruncateAt.END);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
            layoutParams.setMargins(is4.a.h(getContext(), R.dimen.f36489c8), 0, 0, 0);
            layoutParams.weight = 1.0f;
            View appNameStub = getAppNameStub();
            kotlin.jvm.internal.o.e(appNameStub, "null cannot be cast to non-null type android.view.ViewStub");
            f04.d.a((ViewStub) appNameStub, textViewL, layoutParams);
            setAppNameStub(textViewL);
        }
        String string = getContext().getString(R.string.f49130lg5, n20VarGa.f242615s[9] ? n20VarGa.f242611o : "");
        kotlin.jvm.internal.o.f(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new s2(this, n20VarGa), 0, spannableString.length(), 33);
        getAppNameStub().setClickable(true);
        getAppNameStub().setOnTouchListener(new p5());
        View appNameStub2 = getAppNameStub();
        kotlin.jvm.internal.o.e(appNameStub2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) appNameStub2;
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
        textView.setContentDescription(spannableString);
        View appNameStub3 = getAppNameStub();
        kotlin.jvm.internal.o.e(appNameStub3, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) appNameStub3).setTextColor(is4.a.d(getContext(), R.color.f36338a62));
        View appNameStub4 = getAppNameStub();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(appNameStub4, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/MusicImproveTimelineItem", "loadAppNameView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        appNameStub4.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(appNameStub4, "com/tencent/mm/plugin/sns/ui/improve/item/MusicImproveTimelineItem", "loadAppNameView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getAppNameStub().invalidate();
        getAppNameStub().requestLayout();
        SnsMethodCalculate.markEndTimeMs("loadAppNameView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicImproveTimelineItem");
    }
}
