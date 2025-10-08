package ba2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import md2.n4;
import md2.p4;
import org.json.JSONException;
import qb2.h4;
import zd2.d4;

/* loaded from: classes3.dex */
public final class j1 extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {
    public final va2.p A;

    /* renamed from: h, reason: collision with root package name */
    public final n92.c f13769h;

    /* renamed from: i, reason: collision with root package name */
    public View f13770i;

    /* renamed from: m, reason: collision with root package name */
    public View f13771m;

    /* renamed from: n, reason: collision with root package name */
    public View f13772n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f13773o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f13774p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f13775q;

    /* renamed from: r, reason: collision with root package name */
    public View f13776r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f13777s;

    /* renamed from: t, reason: collision with root package name */
    public View f13778t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f13779u;

    /* renamed from: v, reason: collision with root package name */
    public WeImageView f13780v;

    /* renamed from: w, reason: collision with root package name */
    public View f13781w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f13782x;

    /* renamed from: y, reason: collision with root package name */
    public final ya2.p f13783y;

    /* renamed from: z, reason: collision with root package name */
    public final xa2.k f13784z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(Context context, n92.e userInterface, n92.c pluginAbility) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userInterface, "userInterface");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        this.f13769h = pluginAbility;
        this.f13782x = oh5.h.a(new i1(this, context));
        View view = this.f13781w;
        if (view == null) {
            kotlin.jvm.internal.o.o("inviteListLayout");
            throw null;
        }
        this.A = new va2.p(view, pluginAbility.m(), new y0(this), null, new z0(this));
        ViewGroup.LayoutParams layoutParams = this.f111735g.f389043d.getLayoutParams();
        if (layoutParams != null) {
            View view2 = this.f13770i;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            layoutParams.height = (nk.b(view2.getContext()).y * 3) / 4;
        }
        tb2.e eVarM = pluginAbility.m();
        View view3 = this.f13770i;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        this.f13784z = new xa2.k(context, eVarM, view3, pluginAbility, userInterface, new x0(this));
        View view4 = this.f13770i;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById = view4.findViewById(R.id.qv7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f13783y = new ya2.p(view4, viewFindViewById, pluginAbility.m(), userInterface);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dle;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View j(ViewGroup root, n4 uiMode) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        p4 p4Var = p4.f304158a;
        n4 n4Var = n4.f304136f;
        Context context = this.f111732d;
        return p4Var.b(R.layout.dle, root, false, n4Var, context, ad.b(context));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f13770i = rootView;
        View viewFindViewById = rootView.findViewById(R.id.hrl);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f13771m = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.f43305qx4);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f13772n = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.hqq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f13774p = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.hqp);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f13775q = (TextView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.f6c);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f13776r = viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R.id.fkk);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f13777s = (TextView) viewFindViewById6;
        View viewFindViewById7 = rootView.findViewById(R.id.qvb);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f13778t = viewFindViewById7;
        View viewFindViewById8 = rootView.findViewById(R.id.qx5);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f13779u = (TextView) viewFindViewById8;
        View viewFindViewById9 = rootView.findViewById(R.id.f43304qx3);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f13780v = (WeImageView) viewFindViewById9;
        View viewFindViewById10 = rootView.findViewById(R.id.qtx);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f13781w = viewFindViewById10;
        View view = this.f13771m;
        if (view == null) {
            kotlin.jvm.internal.o.o("changeModeLayout");
            throw null;
        }
        view.setOnClickListener(this);
        View view2 = this.f13772n;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("startPkLayout");
            throw null;
        }
        view2.setOnClickListener(this);
        View view3 = this.f13776r;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("leftLayout");
            throw null;
        }
        view3.setOnClickListener(this);
        TextView textView = this.f13777s;
        if (textView == null) {
            kotlin.jvm.internal.o.o("rightTextView");
            throw null;
        }
        textView.setOnClickListener(this);
        TextView textView2 = this.f13774p;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("headerTitleText");
            throw null;
        }
        oj.o0(textView2.getPaint(), 0.8f);
        TextView textView3 = this.f13777s;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("rightTextView");
            throw null;
        }
        oj.o0(textView3.getPaint(), 0.8f);
        TextView textView4 = this.f13775q;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("battleStatusText");
            throw null;
        }
        oj.o0(textView4.getPaint(), 0.8f);
        ((WeImageView) rootView.findViewById(R.id.f6b)).setIconColor(this.f111732d.getResources().getColor(R.color.f35939q5));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0107  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r14) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ba2.j1.onClick(android.view.View):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        if (w()) {
            this.A.b();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void t() throws JSONException, Resources.NotFoundException {
        h4 h4Var = ((d4) this.f13769h.m().a(d4.class)).Y;
        boolean z16 = false;
        if (h4Var != null && h4Var.h()) {
            z16 = true;
        }
        Context context = this.f111732d;
        qa2.j jVar = qa2.j.f334069a;
        qa2.s sVar = qa2.s.f334078a;
        if (z16) {
            sVar.a(yc2.h1.f433928n);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f13773o;
            String string = context.getResources().getString(R.string.f47384m35);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            this.f13773o = jVar.b(i1Var, context, string, new d1(this));
            return;
        }
        sVar.a(yc2.h1.f433927m);
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = this.f13773o;
        String string2 = context.getResources().getString(R.string.jdz);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        this.f13773o = jVar.b(i1Var2, context, string2, new f1(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        oh5.f0 f0Var;
        super.u();
        TextView textView = this.f13777s;
        if (textView == null) {
            kotlin.jvm.internal.o.o("rightTextView");
            throw null;
        }
        Context context = this.f111732d;
        textView.setText(context.getResources().getString(R.string.jdz));
        TextView textView2 = this.f13777s;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("rightTextView");
            throw null;
        }
        textView2.setVisibility(0);
        View view = this.f13778t;
        if (view == null) {
            kotlin.jvm.internal.o.o("playOptionLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveVisitorPkPanelWidget", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveVisitorPkPanelWidget", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        n92.c cVar = this.f13769h;
        h4 h4Var = ((d4) cVar.m().a(d4.class)).Y;
        if (h4Var != null) {
            if (h4Var.h()) {
                if (((zd2.x0) cVar.m().a(zd2.x0.class)).O3()) {
                    TextView textView3 = this.f13777s;
                    if (textView3 == null) {
                        kotlin.jvm.internal.o.o("rightTextView");
                        throw null;
                    }
                    textView3.setText(context.getResources().getString(R.string.f47384m35));
                } else {
                    TextView textView4 = this.f13777s;
                    if (textView4 == null) {
                        kotlin.jvm.internal.o.o("rightTextView");
                        throw null;
                    }
                    textView4.setVisibility(8);
                }
                View view2 = this.f13778t;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("playOptionLayout");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveVisitorPkPanelWidget", "showRightTextView", "(Lcom/tencent/mm/plugin/finder/live/model/FinderLiveBattleData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveVisitorPkPanelWidget", "showRightTextView", "(Lcom/tencent/mm/plugin/finder/live/model/FinderLiveBattleData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (h4Var.i()) {
                WeImageView weImageView = this.f13780v;
                if (weImageView == null) {
                    kotlin.jvm.internal.o.o("startPkIcon");
                    throw null;
                }
                weImageView.setImageResource(R.raw.icons_filled_refresh);
                TextView textView5 = this.f13779u;
                if (textView5 == null) {
                    kotlin.jvm.internal.o.o("startPkTextView");
                    throw null;
                }
                textView5.setText(context.getResources().getString(R.string.d6v));
            } else {
                WeImageView weImageView2 = this.f13780v;
                if (weImageView2 == null) {
                    kotlin.jvm.internal.o.o("startPkIcon");
                    throw null;
                }
                weImageView2.setImageResource(R.raw.icons_filled_play);
                TextView textView6 = this.f13779u;
                if (textView6 == null) {
                    kotlin.jvm.internal.o.o("startPkTextView");
                    throw null;
                }
                textView6.setText(context.getResources().getString(R.string.lzs));
            }
            String string = h4Var.f334440g == 1 ? context.getResources().getString(R.string.f47567dw1) : context.getResources().getString(R.string.f47569dw4);
            kotlin.jvm.internal.o.d(string);
            String string2 = h4Var.f334441h == 0 ? context.getResources().getString(R.string.ljg) : context.getResources().getString(R.string.lje);
            kotlin.jvm.internal.o.d(string2);
            TextView textView7 = this.f13774p;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("headerTitleText");
                throw null;
            }
            textView7.setText(context.getResources().getString(R.string.lzr, string, string2));
            String string3 = h4Var.f334438e == 2 ? context.getResources().getString(R.string.iqp) : context.getResources().getString(R.string.lzt);
            kotlin.jvm.internal.o.d(string3);
            TextView textView8 = this.f13775q;
            if (textView8 == null) {
                kotlin.jvm.internal.o.o("battleStatusText");
                throw null;
            }
            textView8.setText(string3);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            int i16 = uk.b.f373543a;
            m2.e("VisitorPkPanelWidget", "curBattle is null", null);
        }
        View view3 = this.f13781w;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("inviteListLayout");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveVisitorPkPanelWidget", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveVisitorPkPanelWidget", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (w()) {
            this.A.f();
        }
        this.f13783y.n();
        this.f13784z.s();
    }

    public final boolean w() {
        n92.c cVar = this.f13769h;
        return ((zd2.x0) cVar.m().a(zd2.x0.class)).O3() || ((zd2.v0) cVar.m().a(zd2.v0.class)).I;
    }

    public void x() {
        this.f13784z.r("onTimerUpdateData");
        ya2.p pVar = this.f13783y;
        pVar.getClass();
        ah0.v.V(new ya2.l(pVar));
        if (w()) {
            this.A.c();
        }
    }
}
