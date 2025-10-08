package b92;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import dz0.ra;
import qb2.nc;
import wq4.ly3;
import wq4.pz3;
import wq4.th1;

/* loaded from: classes14.dex */
public final class d extends a {

    /* renamed from: c, reason: collision with root package name */
    public final p82.e f13255c;

    /* renamed from: d, reason: collision with root package name */
    public final wa2.m0 f13256d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13257e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f13258f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f13259g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f13260h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f13261i;

    /* renamed from: j, reason: collision with root package name */
    public final TextView f13262j;

    /* renamed from: k, reason: collision with root package name */
    public final TextView f13263k;

    /* renamed from: l, reason: collision with root package name */
    public final KTVInteractiveWidget f13264l;

    /* renamed from: m, reason: collision with root package name */
    public int f13265m;

    /* renamed from: n, reason: collision with root package name */
    public String f13266n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, ViewGroup root, p82.e contentService, wa2.m0 pluginAbility) {
        super(context, root);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(contentService, "contentService");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        this.f13255c = contentService;
        this.f13256d = pluginAbility;
        this.f13257e = "KTVFinishSingingWidget";
        View viewFindViewById = this.f13216b.findViewById(R.id.s_4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f13258f = (ImageView) viewFindViewById;
        View viewFindViewById2 = this.f13216b.findViewById(R.id.rp9);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f13259g = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.f13216b.findViewById(R.id.s97);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f13260h = textView;
        View viewFindViewById4 = this.f13216b.findViewById(R.id.s98);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById4;
        this.f13261i = textView2;
        View viewFindViewById5 = this.f13216b.findViewById(R.id.rto);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById5;
        this.f13262j = textView3;
        View viewFindViewById6 = this.f13216b.findViewById(R.id.rtp);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById6;
        this.f13263k = textView4;
        View viewFindViewById7 = this.f13216b.findViewById(R.id.f41889tb2);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f13264l = (KTVInteractiveWidget) viewFindViewById7;
        this.f13265m = -1;
        this.f13266n = "";
        sj.a(textView);
        sj.a(textView2);
        sj.a(textView3);
        sj.a(textView4);
    }

    @Override // b92.a
    public int a() {
        return R.layout.drd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b92.a
    public void c(ae2.a0 singState) {
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(singState, "singState");
        wa2.m0 m0Var = this.f13256d;
        boolean z16 = m0Var instanceof com.tencent.mm.plugin.finder.live.plugin.i;
        KTVInteractiveWidget kTVInteractiveWidget = this.f13264l;
        if (z16 && ((ae2.g) ((com.tencent.mm.plugin.finder.live.plugin.i) m0Var).P0(ae2.g.class)).F3()) {
            kTVInteractiveWidget.setVisibility(8);
        }
        this.f13265m = -1;
        this.f13266n = "";
        this.f13255c.b(new b(this));
        ae2.z zVar = singState instanceof ae2.z ? (ae2.z) singState : null;
        if (zVar != null) {
            Context context = this.f13215a;
            Resources resources = context.getResources();
            ae2.m mVar = zVar.f2696a;
            this.f13259g.setText(resources.getString(R.string.mja, mVar.f2664e));
            th1 th1Var = mVar.f2661b;
            if (th1Var != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
                b(this.f13258f, finderContact);
            }
            ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
            if (!nc.f334689e) {
                kTVInteractiveWidget.c(context, m0Var, zVar);
            }
            f(zVar.f2697b);
        }
        wa2.n0 n0VarK = m0Var.K();
        wa2.n0 n0Var = wa2.n0.f390171e;
        View view = this.f13216b;
        if (n0VarK == n0Var) {
            view.setTranslationY(is4.a.b(view.getContext(), 40));
        } else {
            view.setTranslationY(0.0f);
        }
    }

    @Override // b92.a
    public void d(ly3 ktvData) {
        kotlin.jvm.internal.o.g(ktvData, "ktvData");
        pz3 pz3Var = ktvData.f404513i;
        if (pz3Var != null) {
            f(pz3Var);
        }
    }

    public final void f(pz3 pz3Var) {
        m2.j(this.f13257e, "total_score: " + pz3Var.f407823m + " level: " + pz3Var.f407824n, null);
        if (pz3Var.f407823m == this.f13265m && kotlin.jvm.internal.o.b(this.f13266n, pz3Var.f407824n)) {
            return;
        }
        ah0.v.V(new c(this, pz3Var));
    }
}
