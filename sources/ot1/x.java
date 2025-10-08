package ot1;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.button.WeButton;
import gf5.f7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import mu1.m0;
import mu1.n0;
import mu1.p0;
import mu1.q0;
import nt0.w1;
import wq4.rf0;

/* loaded from: classes10.dex */
public final class x extends mu1.m implements q0 {
    public final TextView A;
    public final TextView B;
    public final LinearLayout C;
    public final String D;
    public pt1.i E;

    /* renamed from: f, reason: collision with root package name */
    public final Context f322308f;

    /* renamed from: g, reason: collision with root package name */
    public final View f322309g;

    /* renamed from: h, reason: collision with root package name */
    public final p0 f322310h;

    /* renamed from: i, reason: collision with root package name */
    public final String f322311i;

    /* renamed from: m, reason: collision with root package name */
    public final String f322312m;

    /* renamed from: n, reason: collision with root package name */
    public final int f322313n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f322314o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f322315p;

    /* renamed from: q, reason: collision with root package name */
    public final TextView f322316q;

    /* renamed from: r, reason: collision with root package name */
    public final FlexboxLayout f322317r;

    /* renamed from: s, reason: collision with root package name */
    public final View f322318s;

    /* renamed from: t, reason: collision with root package name */
    public final WeButton f322319t;

    /* renamed from: u, reason: collision with root package name */
    public final WeButton f322320u;

    /* renamed from: v, reason: collision with root package name */
    public final WeButton f322321v;

    /* renamed from: w, reason: collision with root package name */
    public final ImageView f322322w;

    /* renamed from: x, reason: collision with root package name */
    public final View f322323x;

    /* renamed from: y, reason: collision with root package name */
    public final ProgressBar f322324y;

    /* renamed from: z, reason: collision with root package name */
    public final ProgressBar f322325z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context, View itemView, p0 p0Var, String finderUserName, String sdkRequestID, int i16, String pageSessionID, boolean z16) {
        super(itemView, p0Var);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(sdkRequestID, "sdkRequestID");
        kotlin.jvm.internal.o.g(pageSessionID, "pageSessionID");
        this.f322308f = context;
        this.f322309g = itemView;
        this.f322310h = p0Var;
        this.f322311i = finderUserName;
        this.f322312m = sdkRequestID;
        this.f322313n = i16;
        this.f322314o = z16;
        View viewFindViewById = itemView.findViewById(R.id.omi);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f322315p = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.omh);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f322316q = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.f40786hq4);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f322317r = (FlexboxLayout) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.f41828hj0);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f322318s = viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.r9r);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f322319t = (WeButton) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.r9s);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f322320u = (WeButton) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.r9t);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f322321v = (WeButton) viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.hjh);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f322322w = (ImageView) viewFindViewById8;
        View viewFindViewById9 = itemView.findViewById(R.id.hj_);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f322323x = viewFindViewById9;
        View viewFindViewById10 = itemView.findViewById(R.id.hhl);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f322324y = (ProgressBar) viewFindViewById10;
        View viewFindViewById11 = itemView.findViewById(R.id.f42723l53);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f322325z = (ProgressBar) viewFindViewById11;
        View viewFindViewById12 = itemView.findViewById(R.id.hob);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.A = (TextView) viewFindViewById12;
        View viewFindViewById13 = itemView.findViewById(R.id.sak);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.B = (TextView) viewFindViewById13;
        View viewFindViewById14 = itemView.findViewById(R.id.sah);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.C = (LinearLayout) viewFindViewById14;
        this.D = "MicroMsg.EmojiStoreV3HomeMainHolder";
    }

    @Override // mu1.q0
    public void b(int i16, String productId) {
        kotlin.jvm.internal.o.g(productId, "productId");
        pt1.i iVar = this.E;
        if (iVar == null) {
            return;
        }
        j(iVar, productId, i16);
        if (i16 == 7) {
            com.tencent.mm.plugin.emoji.model.p pVar = com.tencent.mm.plugin.emoji.model.q.f92199c;
            com.tencent.mm.plugin.emoji.model.q.f92201e.put(productId, 7);
        }
        if (iVar.f330607f == -1) {
            m2.j(this.D, "force refresh status", null);
            iVar.b(w1.z(), null, com.tencent.mm.plugin.emoji.model.q.f92199c.a(productId));
        }
        e();
    }

    @Override // mu1.q0
    public pt1.i c() {
        return this.E;
    }

    @Override // mu1.q0
    public void d(String productId) {
        kotlin.jvm.internal.o.g(productId, "productId");
        pt1.i iVar = this.E;
        if (iVar == null) {
            return;
        }
        iVar.c(-1);
        iVar.b(w1.z(), null, com.tencent.mm.plugin.emoji.model.q.f92199c.a(productId));
    }

    @Override // mu1.q0
    public void e() {
        pt1.i iVar = this.E;
        if (iVar == null) {
            return;
        }
        l(8);
        int i16 = iVar.f330607f;
        if (i16 == 0) {
            i();
            return;
        }
        if (i16 == 3) {
            i();
            return;
        }
        WeButton weButton = this.f322319t;
        ProgressBar progressBar = this.f322325z;
        ImageView imageView = this.f322322w;
        if (i16 != 4) {
            if (i16 == 6) {
                pt1.i iVar2 = this.E;
                if (iVar2 == null) {
                    return;
                }
                progressBar.setVisibility(8);
                l(8);
                imageView.setVisibility(8);
                ProgressBar progressBar2 = this.f322324y;
                progressBar2.setVisibility(0);
                progressBar2.setProgress(iVar2.f330606e);
                String strJ = a3.j(R.string.f47047bw2);
                kotlin.jvm.internal.o.f(strJ, "getString(...)");
                String str = String.format(strJ, Arrays.copyOf(new Object[]{Integer.valueOf(iVar2.f330606e)}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                progressBar2.setContentDescription(str);
                View view = this.f322323x;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealDownloadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealDownloadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (i16 == 7) {
                if (!iVar.f330611j || !pt1.g.b(iVar.f330604c.f239857i, 64)) {
                    progressBar.setVisibility(8);
                    k(false);
                    imageView.setVisibility(4);
                    View view2 = this.f322323x;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(4);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealDownloadedView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealDownloadedView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                k(true);
                l(8);
                this.f322321v.setVisibility(0);
                imageView.setVisibility(4);
                View view3 = this.f322323x;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealRewardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealRewardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (i16 == 8) {
                progressBar.setVisibility(8);
                k(true);
                weButton.setText(R.string.byq);
                weButton.setEnabled(false);
                imageView.setVisibility(4);
                View view4 = this.f322323x;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(4);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealExpiredView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealExpiredView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            switch (i16) {
                case 10:
                    progressBar.setVisibility(8);
                    k(true);
                    weButton.setText(R.string.f47059bz3);
                    imageView.setVisibility(4);
                    weButton.setEnabled(true);
                    View view5 = this.f322323x;
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(4);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealLoadGoogleMarketFailView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealLoadGoogleMarketFailView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    break;
                case 11:
                    progressBar.setVisibility(0);
                    l(8);
                    imageView.setVisibility(4);
                    View view6 = this.f322323x;
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal6 = je0.c.f279565a;
                    arrayList6.add(4);
                    Collections.reverse(arrayList6);
                    ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealLoadingGoogleMarketView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealLoadingGoogleMarketView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    break;
                case 12:
                    break;
                default:
                    m2.s(this.D, "unknown product status:%d", Integer.valueOf(i16));
                    break;
            }
            return;
        }
        pt1.i iVar3 = this.E;
        if (iVar3 == null) {
            return;
        }
        progressBar.setVisibility(8);
        View view7 = this.f322323x;
        ArrayList arrayList7 = new ArrayList();
        ThreadLocal threadLocal7 = je0.c.f279565a;
        arrayList7.add(4);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealWaitForPayView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealWaitForPayView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        k(true);
        imageView.setVisibility(4);
        f7 f7Var = iVar3.f330604c;
        if (f7Var != null) {
            ru1.h hVar = ru1.i.f349661a;
            if ((f7Var.f239857i & 512) == 512) {
                int i17 = f7Var.f239866u;
                Context context = this.f322308f;
                weButton.setText(hVar.d(context, i17, "", context.getColor(R.color.aaq)));
                String strJ2 = a3.j(R.string.c0n);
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
        pt1.i iVar = this.E;
        if (iVar == null) {
            return;
        }
        boolean z16 = false;
        if (i16 >= 0 && i16 < 100) {
            z16 = true;
        }
        if (z16) {
            j(iVar, productId, 6);
            iVar.f330606e = i16;
        }
        if (i16 >= 100) {
            j(iVar, productId, 7);
        }
        e();
    }

    @Override // mu1.m
    public void h(n0 item, List payloads) {
        pt1.i iVar;
        boolean z16;
        f7 f7Var;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        super.h(item, payloads);
        if (!payloads.isEmpty()) {
            e();
            return;
        }
        m0 m0Var = item instanceof m0 ? (m0) item : null;
        if (m0Var == null || (iVar = m0Var.f307045a) == null) {
            return;
        }
        this.E = iVar;
        TextView textView = this.f322315p;
        rf0 rf0Var = iVar.f330605d;
        if (rf0Var == null) {
            View view = this.f322318s;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dellCellSet", "(Lcom/tencent/mm/plugin/emoji/adapter/data/EmotionItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dellCellSet", "(Lcom/tencent/mm/plugin/emoji/adapter/data/EmotionItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            z16 = false;
        } else {
            textView.setText(rf0Var.f409004e);
            View view2 = this.f322318s;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dellCellSet", "(Lcom/tencent/mm/plugin/emoji/adapter/data/EmotionItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dellCellSet", "(Lcom/tencent/mm/plugin/emoji/adapter/data/EmotionItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            z16 = true;
        }
        if (z16 || (f7Var = iVar.f330604c) == null) {
            return;
        }
        textView.setText(f7Var.f239854f);
        Object[] objArr = {Integer.valueOf(f7Var.E)};
        Context context = this.f322308f;
        this.f322316q.setText(context.getString(R.string.d7s, objArr));
        this.f322317r.post(new u(this, f7Var));
        ru1.e eVar = ru1.e.f349658a;
        this.B.setText(context.getString(R.string.d7q, eVar.c(f7Var.S.f398187e)));
        this.A.setText(context.getString(R.string.d7q, eVar.c(f7Var.S.f398186d)));
        LinearLayout linearLayout = this.C;
        boolean z17 = this.f322314o;
        if (z17) {
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
        }
        e();
        v vVar = new v(this, item);
        WeButton weButton = this.f322319t;
        weButton.setOnClickListener(vVar);
        this.f322321v.setOnClickListener(new w(this, item));
        String str = this.f322312m;
        if (str.length() > 0) {
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            View view3 = this.f322309g;
            aVar.pe(view3, "finder_profile_emoticon_cell");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(view3, 40, 10, false);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(weButton, "finder_profile_emoticon_cell_add");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(weButton, 8, 10, false);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            if (!(str.length() == 0)) {
                pt1.i iVar2 = this.E;
                f7 f7Var2 = iVar2 != null ? iVar2.f330604c : null;
                if (f7Var2 != null) {
                    String ProductID = f7Var2.f239852d;
                    kotlin.jvm.internal.o.f(ProductID, "ProductID");
                    map.put("pid", ProductID);
                    map.put("emoticon_type", 2);
                    map.put("emoticon_enter_scene", Integer.valueOf(this.f322313n));
                    map.put("pos_id", Integer.valueOf(getAdapterPosition()));
                    map.put("emoticon_sessionid", str);
                    map.put("emoticon_user_type", z17 ? "1" : "2");
                    qq1.c cVar = qq1.c.MainUI;
                    map2.put("page_id", 50103);
                    map2.put("page_name", "FinderProfileEmoticonTab");
                    map.put("cur_page", map2);
                }
            }
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(view3, map);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(weButton, map);
        }
    }

    public void i() {
        this.f322325z.setVisibility(8);
        View view = this.f322323x;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealWaitForDownloadView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder", "dealWaitForDownloadView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        k(true);
        WeButton weButton = this.f322319t;
        weButton.setText(R.string.byn);
        weButton.setEnabled(true);
        this.f322322w.setVisibility(8);
    }

    public final void j(pt1.i iVar, String str, int i16) {
        if (iVar == null || str == null || kotlin.jvm.internal.o.b(str, "")) {
            return;
        }
        iVar.c(i16);
    }

    public final void k(boolean z16) {
        WeButton weButton = this.f322320u;
        if (weButton.isEnabled()) {
            weButton.setText(R.string.byp);
            weButton.setIcon(R.raw.icons_filled_done);
            weButton.setEnabled(false);
            weButton.setBackgroundColor(0);
        }
        WeButton weButton2 = this.f322319t;
        if (z16) {
            weButton.setVisibility(8);
            weButton2.setVisibility(0);
        } else {
            weButton2.setVisibility(8);
            weButton.setVisibility(0);
        }
        this.f322321v.setVisibility(8);
    }

    public final void l(int i16) {
        this.f322319t.setVisibility(i16);
        this.f322320u.setVisibility(i16);
        this.f322321v.setVisibility(i16);
    }
}
