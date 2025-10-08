package com.tencent.mm.plugin.emoji.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.button.WeButton;
import gf5.f7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class e4 implements mu1.q0 {
    public final View A;
    public final ProgressBar B;
    public final ProgressBar C;
    public final TextView D;
    public final TextView E;
    public final LinearLayout F;
    public final String G;

    /* renamed from: d, reason: collision with root package name */
    public final View f92534d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f92535e;

    /* renamed from: f, reason: collision with root package name */
    public final int f92536f;

    /* renamed from: g, reason: collision with root package name */
    public final int f92537g;

    /* renamed from: h, reason: collision with root package name */
    public final pt1.i f92538h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f92539i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f92540m;

    /* renamed from: n, reason: collision with root package name */
    public di5.a f92541n;

    /* renamed from: o, reason: collision with root package name */
    public final String f92542o;

    /* renamed from: p, reason: collision with root package name */
    public final int f92543p;

    /* renamed from: q, reason: collision with root package name */
    public final int f92544q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f92545r;

    /* renamed from: s, reason: collision with root package name */
    public final TextView f92546s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f92547t;

    /* renamed from: u, reason: collision with root package name */
    public final FlexboxLayout f92548u;

    /* renamed from: v, reason: collision with root package name */
    public final View f92549v;

    /* renamed from: w, reason: collision with root package name */
    public final WeButton f92550w;

    /* renamed from: x, reason: collision with root package name */
    public final WeButton f92551x;

    /* renamed from: y, reason: collision with root package name */
    public final WeButton f92552y;

    /* renamed from: z, reason: collision with root package name */
    public final ImageView f92553z;

    public e4(View itemView, Context context, int i16, int i17, pt1.i emotionData, List list, boolean z16, boolean z17, di5.a aVar, String str, int i18, int i19, boolean z18, int i26, kotlin.jvm.internal.i iVar) {
        List designerNewProductList = (i26 & 32) != 0 ? ph5.p0.f327427d : list;
        boolean z19 = (i26 & 64) != 0 ? false : z16;
        boolean z26 = (i26 & 128) != 0 ? true : z17;
        di5.a aVar2 = (i26 & 256) != 0 ? null : aVar;
        String sdkRequestID = (i26 & 512) != 0 ? "" : str;
        boolean z27 = (i26 & 4096) == 0 ? z18 : false;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(emotionData, "emotionData");
        kotlin.jvm.internal.o.g(designerNewProductList, "designerNewProductList");
        kotlin.jvm.internal.o.g(sdkRequestID, "sdkRequestID");
        this.f92534d = itemView;
        this.f92535e = context;
        this.f92536f = i16;
        this.f92537g = i17;
        this.f92538h = emotionData;
        this.f92539i = z19;
        this.f92540m = z26;
        this.f92541n = aVar2;
        this.f92542o = sdkRequestID;
        this.f92543p = i18;
        this.f92544q = i19;
        this.f92545r = z27;
        View viewFindViewById = itemView.findViewById(R.id.omi);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f92546s = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.omh);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f92547t = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.f40786hq4);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f92548u = (FlexboxLayout) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.f41828hj0);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f92549v = viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.r9r);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f92550w = (WeButton) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.r9s);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f92551x = (WeButton) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.r9t);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f92552y = (WeButton) viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.hjh);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f92553z = (ImageView) viewFindViewById8;
        View viewFindViewById9 = itemView.findViewById(R.id.hj_);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.A = viewFindViewById9;
        View viewFindViewById10 = itemView.findViewById(R.id.hhl);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.B = (ProgressBar) viewFindViewById10;
        View viewFindViewById11 = itemView.findViewById(R.id.f42723l53);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.C = (ProgressBar) viewFindViewById11;
        View viewFindViewById12 = itemView.findViewById(R.id.hob);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.D = (TextView) viewFindViewById12;
        View viewFindViewById13 = itemView.findViewById(R.id.sak);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.E = (TextView) viewFindViewById13;
        View viewFindViewById14 = itemView.findViewById(R.id.sah);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.F = (LinearLayout) viewFindViewById14;
        s65.x.a(context, 8.0f);
        this.G = "MicroMsg.EmojiStoreV3HomeMainHolder";
    }

    public void a() {
        this.C.setVisibility(8);
        View view = this.A;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealWaitForDownloadView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealWaitForDownloadView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        h(true);
        WeButton weButton = this.f92550w;
        weButton.setText(R.string.byn);
        weButton.setEnabled(true);
    }

    @Override // mu1.q0
    public void b(int i16, String productId) {
        kotlin.jvm.internal.o.g(productId, "productId");
        pt1.i iVar = this.f92538h;
        if (iVar == null) {
            return;
        }
        g(iVar, productId, i16);
        if (i16 == 7) {
            com.tencent.mm.plugin.emoji.model.p pVar = com.tencent.mm.plugin.emoji.model.q.f92199c;
            com.tencent.mm.plugin.emoji.model.q.f92201e.put(productId, 7);
        }
        if (iVar.f330607f == -1) {
            com.tencent.mm.sdk.platformtools.m2.j(this.G, "force refresh status", null);
            iVar.b(nt0.w1.z(), null, com.tencent.mm.plugin.emoji.model.q.f92199c.a(productId));
        }
        e();
    }

    @Override // mu1.q0
    public pt1.i c() {
        return this.f92538h;
    }

    @Override // mu1.q0
    public void d(String productId) {
        kotlin.jvm.internal.o.g(productId, "productId");
        pt1.i iVar = this.f92538h;
        if (iVar == null) {
            return;
        }
        iVar.c(-1);
        iVar.b(nt0.w1.z(), null, com.tencent.mm.plugin.emoji.model.q.f92199c.a(productId));
    }

    @Override // mu1.q0
    public void e() {
        pt1.i iVar = this.f92538h;
        if (iVar == null) {
            return;
        }
        i(8);
        int i16 = iVar.f330607f;
        if (i16 == 0) {
            a();
            return;
        }
        if (i16 == 3) {
            a();
            return;
        }
        f7 f7Var = iVar.f330604c;
        WeButton weButton = this.f92550w;
        ProgressBar progressBar = this.C;
        ImageView imageView = this.f92553z;
        if (i16 != 4) {
            if (i16 == 6) {
                progressBar.setVisibility(8);
                i(8);
                imageView.setVisibility(8);
                ProgressBar progressBar2 = this.B;
                progressBar2.setVisibility(0);
                progressBar2.setProgress(iVar.f330606e);
                String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.f47047bw2);
                kotlin.jvm.internal.o.f(strJ, "getString(...)");
                String str = String.format(strJ, Arrays.copyOf(new Object[]{Integer.valueOf(iVar.f330606e)}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                progressBar2.setContentDescription(str);
                weButton.setEnabled(false);
                View view = this.A;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealDownloadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealDownloadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (i16 == 7) {
                if (!iVar.f330611j || !pt1.g.b(f7Var.f239857i, 64)) {
                    progressBar.setVisibility(8);
                    h(false);
                    imageView.setVisibility(4);
                    View view2 = this.A;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(4);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealDownloadedView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealDownloadedView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                h(true);
                i(8);
                this.f92552y.setVisibility(0);
                imageView.setVisibility(4);
                View view3 = this.A;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealRewardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealRewardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (i16 == 8) {
                progressBar.setVisibility(8);
                h(true);
                weButton.setText(R.string.byq);
                weButton.setEnabled(false);
                imageView.setVisibility(4);
                View view4 = this.A;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(4);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealExpiredView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealExpiredView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            switch (i16) {
                case 10:
                    progressBar.setVisibility(8);
                    h(true);
                    weButton.setText(R.string.f47059bz3);
                    imageView.setVisibility(4);
                    weButton.setEnabled(true);
                    View view5 = this.A;
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(4);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealLoadGoogleMarketFailView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealLoadGoogleMarketFailView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    break;
                case 11:
                    progressBar.setVisibility(0);
                    i(8);
                    imageView.setVisibility(4);
                    View view6 = this.A;
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal6 = je0.c.f279565a;
                    arrayList6.add(4);
                    Collections.reverse(arrayList6);
                    ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealLoadingGoogleMarketView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealLoadingGoogleMarketView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    break;
                case 12:
                    break;
                default:
                    com.tencent.mm.sdk.platformtools.m2.s(this.G, "unknown product status:%d", Integer.valueOf(i16));
                    break;
            }
            return;
        }
        progressBar.setVisibility(8);
        View view7 = this.A;
        ArrayList arrayList7 = new ArrayList();
        ThreadLocal threadLocal7 = je0.c.f279565a;
        arrayList7.add(4);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealWaitForPayView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder", "dealWaitForPayView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        h(true);
        imageView.setVisibility(4);
        if (f7Var != null) {
            ru1.h hVar = ru1.i.f349661a;
            if ((f7Var.f239857i & 512) == 512) {
                int i17 = f7Var.f239866u;
                Context context = this.f92535e;
                weButton.setText(hVar.d(context, i17, "", context.getColor(R.color.aaq)));
                String strJ2 = com.tencent.mm.sdk.platformtools.a3.j(R.string.c0n);
                kotlin.jvm.internal.o.f(strJ2, "getString(...)");
                String str2 = String.format(strJ2, Arrays.copyOf(new Object[]{Integer.valueOf(f7Var.f239866u)}, 1));
                kotlin.jvm.internal.o.f(str2, "format(...)");
                weButton.setContentDescription(str2);
            }
        }
        weButton.setEnabled(true);
    }

    @Override // mu1.q0
    public void f(int i16, String productId) {
        kotlin.jvm.internal.o.g(productId, "productId");
        pt1.i iVar = this.f92538h;
        if (iVar == null) {
            return;
        }
        boolean z16 = false;
        if (i16 >= 0 && i16 < 100) {
            z16 = true;
        }
        if (z16) {
            g(iVar, productId, 6);
            iVar.f330606e = i16;
        }
        if (i16 >= 100) {
            g(iVar, productId, 7);
        }
        e();
    }

    public final void g(pt1.i iVar, String str, int i16) {
        if (iVar == null || str == null || kotlin.jvm.internal.o.b(str, "")) {
            return;
        }
        iVar.c(i16);
    }

    public final void h(boolean z16) {
        WeButton weButton = this.f92551x;
        if (weButton.isEnabled()) {
            weButton.setText(R.string.byp);
            weButton.setIcon(R.raw.icons_filled_done);
            weButton.setEnabled(false);
            weButton.setBackgroundColor(0);
        }
        WeButton weButton2 = this.f92550w;
        if (z16) {
            weButton.setVisibility(8);
            weButton2.setVisibility(0);
        } else {
            weButton2.setVisibility(8);
            weButton.setVisibility(0);
        }
        this.f92552y.setVisibility(8);
    }

    public final void i(int i16) {
        this.f92550w.setVisibility(i16);
        this.f92551x.setVisibility(i16);
        this.f92552y.setVisibility(i16);
    }
}
