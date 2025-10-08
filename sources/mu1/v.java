package mu1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.j4;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import nt0.w1;
import wq4.ag0;
import wq4.gg0;
import wq4.rf0;

/* loaded from: classes10.dex */
public final class v extends m implements q0 {
    public final ImageView A;
    public final View B;
    public final ProgressBar C;
    public final ProgressBar D;
    public final View E;
    public final TextView F;
    public final ImageView G;
    public final Drawable H;
    public final Drawable I;

    /* renamed from: J, reason: collision with root package name */
    public b0 f307076J;
    public com.tencent.mm.plugin.emoji.model.q0 K;
    public final String L;
    public pt1.i M;

    /* renamed from: f, reason: collision with root package name */
    public final Context f307077f;

    /* renamed from: g, reason: collision with root package name */
    public final View f307078g;

    /* renamed from: h, reason: collision with root package name */
    public final List f307079h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f307080i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f307081m;

    /* renamed from: n, reason: collision with root package name */
    public final p0 f307082n;

    /* renamed from: o, reason: collision with root package name */
    public final View f307083o;

    /* renamed from: p, reason: collision with root package name */
    public final View f307084p;

    /* renamed from: q, reason: collision with root package name */
    public final ImageView f307085q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f307086r;

    /* renamed from: s, reason: collision with root package name */
    public final View f307087s;

    /* renamed from: t, reason: collision with root package name */
    public final WeButton f307088t;

    /* renamed from: u, reason: collision with root package name */
    public final WeButton f307089u;

    /* renamed from: v, reason: collision with root package name */
    public final WeButton f307090v;

    /* renamed from: w, reason: collision with root package name */
    public final ImageView f307091w;

    /* renamed from: x, reason: collision with root package name */
    public final View f307092x;

    /* renamed from: y, reason: collision with root package name */
    public final ViewGroup f307093y;

    /* renamed from: z, reason: collision with root package name */
    public final TextView f307094z;

    /* JADX WARN: Illegal instructions before constructor call */
    public v(Context context, View itemView, List list, boolean z16, boolean z17, p0 p0Var, int i16, kotlin.jvm.internal.i iVar) throws Resources.NotFoundException {
        List designerNewProductList = (i16 & 4) != 0 ? ph5.p0.f327427d : list;
        boolean z18 = (i16 & 8) != 0 ? false : z16;
        boolean z19 = (i16 & 16) != 0 ? true : z17;
        p0 p0Var2 = (i16 & 32) != 0 ? null : p0Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(designerNewProductList, "designerNewProductList");
        super(itemView, p0Var2);
        this.f307077f = context;
        this.f307078g = itemView;
        this.f307079h = designerNewProductList;
        this.f307080i = z18;
        this.f307081m = z19;
        this.f307082n = p0Var2;
        View viewFindViewById = itemView.findViewById(R.id.hib);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f307083o = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.hhb);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f307084p = viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.hhr);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f307085q = (ImageView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.hiq);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f307086r = (TextView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.f41828hj0);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f307087s = viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.r9r);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f307088t = (WeButton) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.r9s);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f307089u = (WeButton) viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.r9t);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f307090v = (WeButton) viewFindViewById8;
        View viewFindViewById9 = itemView.findViewById(R.id.hjm);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f307091w = (ImageView) viewFindViewById9;
        View viewFindViewById10 = itemView.findViewById(R.id.his);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f307092x = viewFindViewById10;
        View viewFindViewById11 = itemView.findViewById(R.id.hhy);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f307093y = (ViewGroup) viewFindViewById11;
        View viewFindViewById12 = itemView.findViewById(R.id.hhx);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f307094z = (TextView) viewFindViewById12;
        View viewFindViewById13 = itemView.findViewById(R.id.hjh);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.A = (ImageView) viewFindViewById13;
        View viewFindViewById14 = itemView.findViewById(R.id.hj_);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.B = viewFindViewById14;
        View viewFindViewById15 = itemView.findViewById(R.id.hhl);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.C = (ProgressBar) viewFindViewById15;
        View viewFindViewById16 = itemView.findViewById(R.id.f42723l53);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.D = (ProgressBar) viewFindViewById16;
        View viewFindViewById17 = itemView.findViewById(R.id.f40787db3);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.E = viewFindViewById17;
        View viewFindViewById18 = itemView.findViewById(R.id.f40789db5);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.F = (TextView) viewFindViewById18;
        View viewFindViewById19 = itemView.findViewById(R.id.f40788db4);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.G = (ImageView) viewFindViewById19;
        float fA = s65.x.a(context, 8.0f);
        int iD = is4.a.d(context, R.color.BW_100);
        int iD2 = is4.a.d(context, R.color.BW_0_Alpha_0_0_5);
        ru1.e eVar = ru1.e.f349658a;
        this.H = eVar.b(iD, iD2, fA, fA, 0.0f, 0.0f);
        this.I = eVar.b(iD, iD2, 0.0f, 0.0f, 0.0f, 0.0f);
        context.getResources().getDimension(R.dimen.f36550dv);
        this.L = "MicroMsg.EmojiStoreV3HomeMainHolder";
    }

    @Override // mu1.q0
    public void b(int i16, String productId) {
        kotlin.jvm.internal.o.g(productId, "productId");
        pt1.i iVar = this.M;
        if (iVar == null) {
            return;
        }
        j(iVar, productId, i16);
        if (iVar.f330607f == -1) {
            m2.j(this.L, "force refresh status", null);
            boolean z16 = w1.z();
            com.tencent.mm.plugin.emoji.model.q0 q0Var = this.K;
            iVar.b(z16, q0Var != null ? ((com.tencent.mm.plugin.emoji.model.q) q0Var).b(productId) : null, com.tencent.mm.plugin.emoji.model.q.f92199c.a(productId));
        }
        e();
    }

    @Override // mu1.q0
    public pt1.i c() {
        return this.M;
    }

    @Override // mu1.q0
    public void d(String productId) {
        kotlin.jvm.internal.o.g(productId, "productId");
        pt1.i iVar = this.M;
        if (iVar == null) {
            return;
        }
        iVar.c(-1);
        boolean z16 = w1.z();
        com.tencent.mm.plugin.emoji.model.q0 q0Var = this.K;
        iVar.b(z16, q0Var != null ? ((com.tencent.mm.plugin.emoji.model.q) q0Var).b(productId) : null, com.tencent.mm.plugin.emoji.model.q.f92199c.a(productId));
    }

    @Override // mu1.q0
    public void e() {
        pt1.i iVar = this.M;
        if (iVar == null) {
            return;
        }
        n(8);
        int i16 = iVar.f330607f;
        if (i16 == 0) {
            i();
            return;
        }
        if (i16 == 3) {
            i();
            return;
        }
        WeButton weButton = this.f307088t;
        ProgressBar progressBar = this.D;
        ImageView imageView = this.A;
        if (i16 != 4) {
            if (i16 == 6) {
                pt1.i iVar2 = this.M;
                if (iVar2 == null) {
                    return;
                }
                progressBar.setVisibility(8);
                n(8);
                imageView.setVisibility(8);
                ProgressBar progressBar2 = this.C;
                progressBar2.setVisibility(0);
                progressBar2.setProgress(iVar2.f330606e);
                String strJ = a3.j(R.string.f47047bw2);
                kotlin.jvm.internal.o.f(strJ, "getString(...)");
                String str = String.format(strJ, Arrays.copyOf(new Object[]{Integer.valueOf(iVar2.f330606e)}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                progressBar2.setContentDescription(str);
                View view = this.B;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealDownloadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealDownloadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (i16 == 7) {
                if (!iVar.f330611j || !pt1.g.b(iVar.f330603b.f399878n, 64)) {
                    progressBar.setVisibility(8);
                    k(false);
                    imageView.setVisibility(4);
                    View view2 = this.B;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(4);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealDownloadedView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealDownloadedView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                k(true);
                n(8);
                this.f307090v.setVisibility(0);
                imageView.setVisibility(4);
                View view3 = this.B;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealRewardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealRewardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (i16 == 8) {
                progressBar.setVisibility(8);
                k(true);
                weButton.setText(R.string.byq);
                weButton.setEnabled(false);
                imageView.setVisibility(4);
                View view4 = this.B;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(4);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealExpiredView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealExpiredView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            switch (i16) {
                case 10:
                    progressBar.setVisibility(8);
                    k(true);
                    weButton.setText(R.string.f47059bz3);
                    imageView.setVisibility(4);
                    weButton.setEnabled(true);
                    View view5 = this.B;
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(4);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealLoadGoogleMarketFailView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealLoadGoogleMarketFailView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    break;
                case 11:
                    progressBar.setVisibility(0);
                    n(8);
                    imageView.setVisibility(4);
                    View view6 = this.B;
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal6 = je0.c.f279565a;
                    arrayList6.add(4);
                    Collections.reverse(arrayList6);
                    ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealLoadingGoogleMarketView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealLoadingGoogleMarketView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    break;
                case 12:
                    break;
                default:
                    m2.s(this.L, "unknown product status:%d", Integer.valueOf(i16));
                    break;
            }
            return;
        }
        pt1.i iVar3 = this.M;
        if (iVar3 == null) {
            return;
        }
        progressBar.setVisibility(8);
        View view7 = this.B;
        ArrayList arrayList7 = new ArrayList();
        ThreadLocal threadLocal7 = je0.c.f279565a;
        arrayList7.add(4);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealWaitForPayView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealWaitForPayView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        k(true);
        imageView.setVisibility(4);
        gg0 gg0Var = iVar3.f330603b;
        if (gg0Var != null) {
            ru1.h hVar = ru1.i.f349661a;
            if ((gg0Var.f399878n & 512) == 512) {
                int i17 = gg0Var.A;
                Context context = this.f307077f;
                weButton.setText(hVar.d(context, i17, "", context.getColor(R.color.aaq)));
                String strJ2 = a3.j(R.string.c0n);
                kotlin.jvm.internal.o.f(strJ2, "getString(...)");
                String str2 = String.format(strJ2, Arrays.copyOf(new Object[]{Integer.valueOf(iVar3.f330603b.A)}, 1));
                kotlin.jvm.internal.o.f(str2, "format(...)");
                weButton.setContentDescription(str2);
            } else {
                weButton.setText(gg0Var.f399876i);
                String strJ3 = a3.j(R.string.bxc);
                kotlin.jvm.internal.o.f(strJ3, "getString(...)");
                String str3 = String.format(strJ3, Arrays.copyOf(new Object[]{weButton.getText()}, 1));
                kotlin.jvm.internal.o.f(str3, "format(...)");
                weButton.setContentDescription(str3);
            }
        }
        weButton.setEnabled(true);
    }

    @Override // mu1.q0
    public void f(int i16, String productId) {
        kotlin.jvm.internal.o.g(productId, "productId");
        pt1.i iVar = this.M;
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
        gg0 gg0Var;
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
        this.M = iVar;
        if (this.f307080i) {
            iVar.f330611j = true;
            iVar.f330609h = true;
            iVar.f330610i = false;
        }
        iVar.f330610i = this.f307081m;
        TextView textView = this.f307086r;
        ImageView imageView = this.f307085q;
        ImageView imageView2 = this.f307091w;
        rf0 rf0Var = iVar.f330605d;
        if (rf0Var == null) {
            View view = this.f307087s;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dellCellSet", "(Lcom/tencent/mm/plugin/emoji/adapter/data/EmotionItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dellCellSet", "(Lcom/tencent/mm/plugin/emoji/adapter/data/EmotionItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            z16 = false;
        } else {
            textView.setText(rf0Var.f409004e);
            l(rf0Var.f409010n);
            if (!x8.K0(rf0Var.f409009m)) {
                vu0.a aVarB = vu0.a.b();
                String str = rf0Var.f409009m;
                aVarB.h(str, imageView, cu1.f.b("", str));
            }
            if (x8.K0(rf0Var.f409012p)) {
                imageView2.setVisibility(8);
            } else {
                vu0.a aVarB2 = vu0.a.b();
                String str2 = rf0Var.f409012p;
                aVarB2.h(str2, imageView2, cu1.f.b("", str2));
                imageView2.setVisibility(0);
            }
            View view2 = this.f307087s;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dellCellSet", "(Lcom/tencent/mm/plugin/emoji/adapter/data/EmotionItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dellCellSet", "(Lcom/tencent/mm/plugin/emoji/adapter/data/EmotionItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            z16 = true;
        }
        if (z16 || (gg0Var = iVar.f330603b) == null) {
            return;
        }
        textView.setText(gg0Var.f399873f);
        if (ru1.k.c(gg0Var)) {
            vu0.a.b().g("", imageView);
            imageView.setImageResource(R.drawable.icon_002_cover);
        } else {
            vu0.a aVarB3 = vu0.a.b();
            String str3 = gg0Var.f399872e;
            aVarB3.h(str3, imageView, cu1.f.b(gg0Var.f399871d, str3));
        }
        boolean zB = pt1.g.b(gg0Var.f399877m, 2);
        if (!TextUtils.isEmpty(gg0Var.f399889y)) {
            imageView2.setImageDrawable(null);
            imageView2.setVisibility(0);
            vu0.a aVarB4 = vu0.a.b();
            String str4 = gg0Var.f399889y;
            aVarB4.h(str4, imageView2, cu1.f.b("", str4));
        } else if (zB) {
            imageView2.setVisibility(0);
            imageView2.setImageResource(R.drawable.bhy);
        } else {
            imageView2.setVisibility(8);
        }
        View view3 = this.f307092x;
        int i16 = this.f307079h.contains(gg0Var.f399871d) ? 0 : 8;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(i16));
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "onBind", "(Lcom/tencent/mm/plugin/emoji/ui/v3/model/IEmojiStoreTypeItem;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "onBind", "(Lcom/tencent/mm/plugin/emoji/ui/v3/model/IEmojiStoreTypeItem;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        l(!x8.K0(gg0Var.f399890z) ? gg0Var.f399890z : gg0Var.f399888x);
        e();
        this.f307084p.setBackgroundResource(R.drawable.f38115q6);
        boolean z17 = ((m0) item).f307046b;
        View view4 = this.f307083o;
        if (z17) {
            view4.setBackground(this.H);
        } else {
            view4.setBackground(this.I);
        }
        this.f307088t.setOnClickListener(new t(this, item));
        this.f307090v.setOnClickListener(new u(this, item));
        ag0 ag0Var = gg0Var.D;
        if (!EmojiLogic.v(ag0Var)) {
            View view5 = this.E;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "onBind", "(Lcom/tencent/mm/plugin/emoji/ui/v3/model/IEmojiStoreTypeItem;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "onBind", "(Lcom/tencent/mm/plugin/emoji/ui/v3/model/IEmojiStoreTypeItem;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view6 = this.E;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "onBind", "(Lcom/tencent/mm/plugin/emoji/ui/v3/model/IEmojiStoreTypeItem;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "onBind", "(Lcom/tencent/mm/plugin/emoji/ui/v3/model/IEmojiStoreTypeItem;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String str5 = ag0Var.f394751e;
        if (!(str5 == null || str5.length() == 0)) {
            fj0.e eVar = fj0.e.f229621a;
            fj0.a aVar = fj0.e.f229622b;
            String IconUrl = ag0Var.f394751e;
            kotlin.jvm.internal.o.f(IconUrl, "IconUrl");
            gj0.c cVarA = aVar.a(IconUrl);
            ij0.f fVar = new ij0.f();
            fVar.f270468b = true;
            cVarA.f247284c = fVar.a();
            ((gj0.b) cVarA).c(this.G);
            this.F.setText(ag0Var.f394752f);
        }
        this.f307093y.setVisibility(8);
    }

    public void i() {
        this.D.setVisibility(8);
        View view = this.B;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealWaitForDownloadView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreV3HomeMainHolder", "dealWaitForDownloadView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        k(true);
        WeButton weButton = this.f307088t;
        weButton.setText(R.string.byn);
        weButton.setEnabled(true);
        this.A.setVisibility(8);
    }

    public final void j(pt1.i iVar, String str, int i16) {
        j4 j4Var;
        if (iVar == null || str == null || kotlin.jvm.internal.o.b(str, "")) {
            return;
        }
        iVar.c(i16);
        com.tencent.mm.plugin.emoji.model.q0 q0Var = this.K;
        if (q0Var == null || (j4Var = (j4) ((com.tencent.mm.plugin.emoji.model.q) q0Var).f92204b.get(str)) == null) {
            return;
        }
        j4Var.a(i16);
    }

    public final void k(boolean z16) {
        WeButton weButton = this.f307089u;
        if (weButton.isEnabled()) {
            weButton.setText(R.string.byp);
            weButton.setIcon(R.raw.icons_filled_done);
            weButton.setEnabled(false);
            weButton.setBackgroundColor(0);
        }
        WeButton weButton2 = this.f307088t;
        if (z16) {
            weButton.setVisibility(8);
            weButton2.setVisibility(0);
        } else {
            weButton2.setVisibility(8);
            weButton.setVisibility(0);
        }
        this.f307090v.setVisibility(8);
    }

    public final void l(String str) {
        boolean zK0 = x8.K0(str);
        ViewGroup viewGroup = this.f307093y;
        TextView textView = this.f307094z;
        if (zK0) {
            viewGroup.setVisibility(8);
            textView.setVisibility(8);
        } else {
            viewGroup.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    public final void n(int i16) {
        this.f307088t.setVisibility(i16);
        this.f307089u.setVisibility(i16);
        this.f307090v.setVisibility(i16);
    }
}
