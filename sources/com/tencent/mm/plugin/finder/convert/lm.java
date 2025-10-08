package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.CollapsibleTextView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.FlowTextMixView;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.nn2;

/* loaded from: classes2.dex */
public final class lm extends ag {
    public final oh5.g Y;
    public final oh5.g Z;

    /* renamed from: l1 */
    public long f98281l1;

    /* renamed from: p0 */
    public final oh5.g f98282p0;

    /* renamed from: x0 */
    public final oh5.g f98283x0;

    /* renamed from: y0 */
    public Runnable f98284y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm(xm2.j7 videoCore, com.tencent.mm.plugin.finder.feed.j8 contract) {
        h42.c cVarL3;
        super(videoCore, contract, false, 301, true, 4, null);
        kotlin.jvm.internal.o.g(videoCore, "videoCore");
        kotlin.jvm.internal.o.g(contract, "contract");
        this.Y = oh5.h.a(hm.f97956d);
        this.Z = oh5.h.a(new jm(contract, this));
        this.f98282p0 = oh5.h.a(new yl(contract));
        this.f98283x0 = oh5.h.a(km.f98202d);
        MMActivity context = contract.getF115726d();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        if (jzVar == null || (cVarL3 = jzVar.L3(this.f98486h)) == null) {
            return;
        }
        cVarL3.a(new nl(contract, this));
    }

    public static final void I1(lm lmVar, c75.s0 s0Var, boolean z16) {
        lmVar.getClass();
        View viewN = s0Var.n(R.id.frs);
        int i16 = (viewN.getVisibility() != 0 || z16) ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "toggleSeekBar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "toggleSeekBar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN2 = s0Var.n(R.id.g99);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "toggleSeekBar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "toggleSeekBar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SeekBar seekBar = (SeekBar) s0Var.n(R.id.oy0);
        if (seekBar != null) {
            seekBar.setVisibility(i16 != 0 ? 0 : 8);
        }
        if (i16 == 0) {
            Runnable runnable = lmVar.f98284y0;
            if (runnable != null) {
                lmVar.K1().removeCallbacks(runnable);
                lmVar.f98284y0 = null;
            }
            lmVar.f98284y0 = new ol(s0Var, lmVar);
            lmVar.K1().postDelayed(lmVar.f98284y0, 5000L);
        } else {
            Runnable runnable2 = lmVar.f98284y0;
            if (runnable2 != null) {
                lmVar.K1().removeCallbacks(runnable2);
                lmVar.f98284y0 = null;
            }
        }
        View viewN3 = s0Var.n(R.id.fsk);
        ViewGroup.LayoutParams layoutParams = viewN3 != null ? viewN3.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.bottomMargin = s65.x.a(s0Var.f20431e, i16 == 0 ? 0.0f : 16.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x02fa  */
    @Override // com.tencent.mm.plugin.finder.convert.ag, com.tencent.mm.plugin.finder.convert.od
    /* renamed from: G1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I(c75.s0 r30, sf2.r1 r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 1021
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.lm.I(c75.s0, sf2.r1, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x027e  */
    @Override // com.tencent.mm.plugin.finder.convert.ag, c75.r
    /* renamed from: H1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r29, sf2.r1 r30, int r31, int r32, boolean r33, java.util.List r34) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.lm.h(c75.s0, sf2.r1, int, int, boolean, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    @Override // com.tencent.mm.plugin.finder.convert.od
    /* renamed from: J1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w(c75.s0 r12, sf2.r1 r13, int r14) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.lm.w(c75.s0, sf2.r1, int):void");
    }

    public final com.tencent.mm.sdk.platformtools.q3 K1() {
        return (com.tencent.mm.sdk.platformtools.q3) this.f98283x0.getValue();
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public int L(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98484f;
        com.tencent.mm.plugin.finder.feed.zk zkVar = j8Var instanceof com.tencent.mm.plugin.finder.feed.zk ? (com.tencent.mm.plugin.finder.feed.zk) j8Var : null;
        if (zkVar == null) {
            return super.L(holder);
        }
        View viewFindViewById = zkVar.g().f100708a.findViewById(R.id.iqo);
        if (viewFindViewById != null) {
            return viewFindViewById.getHeight();
        }
        return 0;
    }

    public final boolean L1() {
        return ((Boolean) this.f98282p0.getValue()).booleanValue();
    }

    public final void M1(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        FrameLayout frameLayout = (FrameLayout) holder.n(R.id.iqf);
        Context context = holder.f20431e;
        if (frameLayout != null) {
            View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.b2j, (ViewGroup) null, false);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.FinderVideoLayout");
            FinderVideoLayout finderVideoLayout = (FinderVideoLayout) viewInflate;
            finderVideoLayout.setVideoCore(this.T);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 17;
            frameLayout.addView(finderVideoLayout, 0, layoutParams);
        }
        em emVar = new em(this, holder);
        View viewN = holder.n(R.id.co4);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        com.tencent.mm.ui.sj.a((TextView) viewN);
        View viewN2 = holder.n(R.id.ohr);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        com.tencent.mm.ui.sj.a((TextView) viewN2);
        TextView textView = (TextView) holder.n(R.id.ehh);
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
        }
        TextView textView2 = (TextView) holder.n(R.id.e0e);
        if (textView2 != null) {
            com.tencent.mm.ui.sj.a(textView2);
        }
        TextView textView3 = (TextView) holder.itemView.findViewById(R.id.a8p);
        FlowTextMixView flowTextMixView = (FlowTextMixView) holder.itemView.findViewById(R.id.g9g);
        com.tencent.mm.ui.oj.o0(textView3.getPaint(), 0.8f);
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        flowTextMixView.setMaxWidth((int) (((Activity) context).getBaseContext().getResources().getDisplayMetrics().widthPixels * 0.36f));
        ImageView imageView = (ImageView) holder.n(R.id.a_4);
        imageView.setOnClickListener(emVar);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(imageView, "finder_feed_avatar");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(imageView, 8, 24617);
        NeatTextView neatTextView = (NeatTextView) holder.n(R.id.o45);
        com.tencent.mm.plugin.finder.view.w wVar = CollapsibleTextView.f123041x;
        kotlin.jvm.internal.o.d(neatTextView);
        neatTextView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(neatTextView, new com.tencent.mm.plugin.finder.view.v(neatTextView)));
        dm dmVar = new dm(this, holder);
        if (kotlin.jvm.internal.o.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            dmVar.run();
        } else {
            holder.itemView.post(dmVar);
        }
        View viewN3 = holder.n(R.id.gbz);
        if (viewN3 != null) {
            if (!((Boolean) a20.f118939a.p0().p()).booleanValue()) {
                viewN3.setOnClickListener(cm.f97539d);
            }
            TextView textView4 = (TextView) viewN3.findViewById(R.id.lja);
            if (textView4 != null) {
                textView4.setTextSize(1, 12.0f);
            }
            TextView textView5 = (TextView) viewN3.findViewById(R.id.dtx);
            if (textView5 != null) {
                textView5.setTextSize(1, 12.0f);
                textView5.setText(dl2.c0.f214813a.g());
            }
            TextView textView6 = (TextView) viewN3.findViewById(R.id.msm);
            if (textView6 != null) {
                textView6.setTextSize(1, 12.0f);
            }
            TextView textView7 = (TextView) viewN3.findViewById(R.id.i1g);
            if (textView7 != null) {
                textView7.setTextSize(1, 12.0f);
            }
            TextView textView8 = (TextView) viewN3.findViewById(R.id.ng3);
            if (textView8 != null) {
                textView8.setTextSize(1, 12.0f);
            }
            TextView textView9 = (TextView) viewN3.findViewById(R.id.c6s);
            if (textView9 != null) {
                textView9.setTextSize(1, 12.0f);
            }
        }
        TextView textView10 = (TextView) holder.n(R.id.i44);
        if (textView10 != null) {
            textView10.setTextSize(1, 10.0f);
        }
        View viewN4 = holder.n(R.id.ng5);
        if (viewN4 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN4, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "onCreateViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "onCreateViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        r(holder);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    /* renamed from: N1 */
    public void G0(c75.s0 holder, sf2.r1 item) {
        int iIntValue;
        LinkedList<nn2> short_title;
        nn2 nn2Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        NeatTextView neatTextView = (NeatTextView) holder.n(R.id.o45);
        Context context = holder.f20431e;
        if (this.f98487i) {
            neatTextView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_9));
        }
        CharSequence descriptionSpan = item.getFeedObject().getDescriptionSpan();
        if (descriptionSpan == null) {
            descriptionSpan = "";
        }
        boolean z16 = true;
        String string = null;
        if (!(descriptionSpan.length() == 0)) {
            neatTextView.k(0.0f, 1.2f);
            neatTextView.setOnClickListener(new fm(this, item, holder));
            neatTextView.setEllipsize(TextUtils.TruncateAt.END);
            if (L1()) {
                a20 a20Var = a20.f118939a;
                iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119271w2).getValue()).p()).intValue();
            } else {
                iIntValue = 4;
            }
            neatTextView.setMaxLines(iIntValue);
            neatTextView.setVisibility(0);
            item.getFeedObject().getTopicClickExtra().f97027c = new WeakReference(context);
            neatTextView.b(descriptionSpan);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoConvert", "content:" + ((Object) descriptionSpan) + " nickname:" + item.getFeedObject().getFeedObject().getNickname(), null);
        } else if (neatTextView != null) {
            neatTextView.setVisibility(8);
        }
        TextView textView = (TextView) holder.n(R.id.e0e);
        if (textView != null) {
            FinderObjectDesc objectDesc = item.getFeedObject().getFeedObject().getObjectDesc();
            if (objectDesc != null && (short_title = objectDesc.getShort_title()) != null && (nn2Var = (nn2) ph5.n0.X(short_title)) != null) {
                string = nn2Var.getString(0);
            }
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (z16) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
            textView.setOnClickListener(new gm(this, holder, item));
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    /* renamed from: O1 */
    public void S0(sf2.r1 item, c75.s0 holder, int i16, boolean z16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.ehc);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "refreshHotComment", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "refreshHotComment", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        super.S0(item, holder, i16, z16);
    }

    @Override // com.tencent.mm.plugin.finder.convert.ag, com.tencent.mm.plugin.finder.convert.od
    public void Y(c75.s0 holder, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        sf2.r1 r1Var = (sf2.r1) holder.f20435i;
        View viewN = holder.n(R.id.g4n);
        int i16 = (r1Var.getFeedObject().isLongVideo() && r1Var.M1(this.f98484f.b0())) ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "initBulletLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "initBulletLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        super.Y(holder, z16);
    }

    @Override // com.tencent.mm.plugin.finder.convert.ag, c75.r
    public int e() {
        return R.layout.ahk;
    }

    @Override // com.tencent.mm.plugin.finder.convert.ag, com.tencent.mm.plugin.finder.convert.od, c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        M1(holder);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void i0(c75.s0 holder, int i16, int i17, int i18) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
        if (r1Var == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("[onDeepEnjoyMedia] ");
        b32.s1 contact = r1Var.getContact();
        sb6.append(contact != null ? contact.G0() : null);
        sb6.append(" position=");
        sb6.append(i16);
        sb6.append(" type=");
        sb6.append(i17);
        sb6.append(" source=");
        sb6.append(i18);
        sb6.append(" feedId=");
        sb6.append(ah0.v.t(r1Var.getItemId()));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoConvert", sb6.toString(), null);
        if (this.f98484f.b0() || r1Var.getIsDeepEnjoy()) {
            return;
        }
        r1Var.T0(true);
        od.F(this, holder, r1Var, false, 4, null);
        G(holder, r1Var);
        e1(r1Var, holder);
        P0(holder);
    }

    @Override // com.tencent.mm.plugin.finder.convert.ag, com.tencent.mm.plugin.finder.convert.od, c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        u42.b bVar = this.f97427e;
        bVar.getClass();
        bVar.b(holder);
        e32.b0 b0Var = e32.b0.f218143a;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        e32.c0 c0VarA = b0Var.a(itemView);
        if (c0VarA != null) {
            c0VarA.onDetach();
        }
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        if (finderVideoLayout != null) {
            finderVideoLayout.R();
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void o1(BaseFinderFeed baseFinderFeed, c75.s0 holder) {
        sf2.r1 item = (sf2.r1) baseFinderFeed;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // com.tencent.mm.plugin.finder.convert.ag, com.tencent.mm.plugin.finder.convert.od
    public void s0(c75.s0 holder, int i16, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        this.f97427e.f(holder, i16, i17, z16);
        View viewN = holder.n(R.id.frs);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "onUnFocusFeedCenter", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "onUnFocusFeedCenter", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN2 = holder.n(R.id.g99);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "onUnFocusFeedCenter", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert", "onUnFocusFeedCenter", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SeekBar seekBar = (SeekBar) holder.n(R.id.oy0);
        if (seekBar != null) {
            seekBar.setVisibility(0);
        }
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        if (finderVideoLayout == null || finderVideoLayout.K()) {
            return;
        }
        finderVideoLayout.N();
    }
}
