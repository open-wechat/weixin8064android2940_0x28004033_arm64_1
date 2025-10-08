package ba2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import i72.u1;
import java.util.ArrayList;
import java.util.Collections;
import md2.n4;
import md2.p4;
import org.json.JSONException;
import qb2.h4;
import zd2.d4;
import zd2.p2;

/* loaded from: classes3.dex */
public class n extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {
    public final ja2.b A;

    /* renamed from: h */
    public final n92.c f13811h;

    /* renamed from: i */
    public View f13812i;

    /* renamed from: m */
    public View f13813m;

    /* renamed from: n */
    public View f13814n;

    /* renamed from: o */
    public com.tencent.mm.ui.widget.dialog.i1 f13815o;

    /* renamed from: p */
    public TextView f13816p;

    /* renamed from: q */
    public TextView f13817q;

    /* renamed from: r */
    public View f13818r;

    /* renamed from: s */
    public TextView f13819s;

    /* renamed from: t */
    public View f13820t;

    /* renamed from: u */
    public TextView f13821u;

    /* renamed from: v */
    public View f13822v;

    /* renamed from: w */
    public WeImageView f13823w;

    /* renamed from: x */
    public WeImageView f13824x;

    /* renamed from: y */
    public final oh5.g f13825y;

    /* renamed from: z */
    public final oh5.g f13826z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, n92.e userInterface, n92.c pluginAbility) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userInterface, "userInterface");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        this.f13811h = pluginAbility;
        this.f13825y = oh5.h.a(new d(context, this));
        this.f13826z = oh5.h.a(new m(this, context));
        ViewGroup.LayoutParams layoutParams = this.f111735g.f389043d.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (nk.b(w().getContext()).y * 3) / 4;
        }
        this.A = new ja2.b(w(), pluginAbility.m(), new t92.c(new t92.a(context.getResources().getColor(R.color.vu), new Rect(0, 0, 0, 1), t92.b.f362740d, null, 8, null)));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dnv;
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
        return p4Var.b(R.layout.dnv, root, false, n4Var, context, ad.b(context));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f13812i = rootView;
        View viewFindViewById = rootView.findViewById(R.id.hrl);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f13813m = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.qx4);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f13814n = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.hqq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f13816p = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.hqp);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f13817q = (TextView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.f6c);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f13818r = viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R.id.fkk);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f13819s = (TextView) viewFindViewById6;
        View viewFindViewById7 = rootView.findViewById(R.id.qvb);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f13820t = viewFindViewById7;
        View viewFindViewById8 = rootView.findViewById(R.id.qx5);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f13821u = (TextView) viewFindViewById8;
        View viewFindViewById9 = rootView.findViewById(R.id.qx3);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f13823w = (WeImageView) viewFindViewById9;
        View viewFindViewById10 = rootView.findViewById(R.id.efe);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f13822v = viewFindViewById10;
        this.f13824x = (WeImageView) rootView.findViewById(R.id.ook);
        View view = this.f13813m;
        if (view == null) {
            kotlin.jvm.internal.o.o("changeModeLayout");
            throw null;
        }
        view.setOnClickListener(this);
        View view2 = this.f13814n;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("startPkLayout");
            throw null;
        }
        view2.setOnClickListener(this);
        View view3 = this.f13818r;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("leftLayout");
            throw null;
        }
        view3.setOnClickListener(this);
        TextView textView = this.f13819s;
        if (textView == null) {
            kotlin.jvm.internal.o.o("rightTextView");
            throw null;
        }
        textView.setOnClickListener(this);
        WeImageView weImageView = this.f13824x;
        if (weImageView != null) {
            weImageView.setOnClickListener(this);
        }
        TextView textView2 = this.f13816p;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("headerTitleText");
            throw null;
        }
        oj.o0(textView2.getPaint(), 0.8f);
        TextView textView3 = this.f13819s;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("rightTextView");
            throw null;
        }
        oj.o0(textView3.getPaint(), 0.8f);
        TextView textView4 = this.f13817q;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("battleStatusText");
            throw null;
        }
        oj.o0(textView4.getPaint(), 0.8f);
        ((WeImageView) rootView.findViewById(R.id.f6b)).setIconColor(this.f111732d.getResources().getColor(R.color.q5));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorPkPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        WeImageView weImageView = this.f13824x;
        boolean zB = kotlin.jvm.internal.o.b(numValueOf, weImageView != null ? Integer.valueOf(weImageView.getId()) : null);
        n92.c cVar = this.f13811h;
        if (zB) {
            h4 h4Var = ((d4) cVar.m().a(d4.class)).Y;
            if (h4Var != null) {
                ((y92.x) ((oh5.n) this.f13825y).getValue()).S(h4Var.f334448o);
            }
        } else {
            if (numValueOf != null && numValueOf.intValue() == R.id.hrl) {
                qa2.s.f334078a.a(yc2.h1.f433926i);
                ((v) ((oh5.n) this.f13826z).getValue()).G(((p2) cVar.m().a(p2.class)).f443986p, true);
            } else if (numValueOf != null && numValueOf.intValue() == R.id.qx4) {
                h4 h4Var2 = ((d4) cVar.m().a(d4.class)).Y;
                if (h4Var2 != null && h4Var2.g()) {
                    h4 h4Var3 = ((d4) cVar.m().a(d4.class)).Y;
                    if (h4Var3 != null && h4Var3.i()) {
                        u1 u1Var = (u1) cVar.getController(u1.class);
                        if (u1Var != null) {
                            e eVar = new e(this);
                            qb2.m mVar = ((p2) u1Var.business(p2.class)).f443991u;
                            m2.j("FinderLiveMicAnchorBattlePkController", "anchorReplayCrossRoomBattleAgain , curBattle: " + ((d4) u1Var.business(d4.class)).Y + " setting: " + mVar, null);
                            if (mVar != null) {
                                ld2.u.d(u1Var, null, null, new i72.d1(u1Var, mVar, mVar, eVar, null), 3, null);
                            }
                        }
                    } else {
                        u1 u1Var2 = (u1) cVar.getController(u1.class);
                        if (u1Var2 != null) {
                            f fVar = new f(this);
                            h4 h4Var4 = ((d4) u1Var2.business(d4.class)).Y;
                            qb2.m mVar2 = ((p2) u1Var2.business(p2.class)).f443991u;
                            if (h4Var4 != null && mVar2 != null) {
                                ld2.u.d(u1Var2, null, null, new i72.f1(u1Var2, mVar2, fVar, null), 3, null);
                            }
                            m2.j("FinderLiveMicAnchorBattlePkController", "anchorStartCrossRoomBattle , curBattle: " + ((d4) u1Var2.business(d4.class)).Y + " setting: " + ((p2) u1Var2.business(p2.class)).f443991u, null);
                        }
                    }
                } else {
                    h4 h4Var5 = ((d4) cVar.m().a(d4.class)).Y;
                    if (h4Var5 != null) {
                        int i16 = h4Var5.f334440g;
                        int i17 = h4Var5.f334441h;
                        String str = h4Var5.f334442i;
                        if (str == null) {
                            str = "";
                        }
                        qb2.m mVar3 = new qb2.m(i16, i17, str, h4Var5.f334447n, h4Var5.f334446m, h4Var5.f334443j, h4Var5.f334448o);
                        u1 u1Var3 = (u1) cVar.getController(u1.class);
                        if (u1Var3 != null) {
                            u1Var3.S3(mVar3, new g(this));
                        }
                    }
                }
            } else if (numValueOf != null && numValueOf.intValue() == R.id.f6c) {
                a();
            } else if (numValueOf != null && numValueOf.intValue() == R.id.fkk) {
                t();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorPkPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void t() throws JSONException, Resources.NotFoundException {
        qa2.s.f334078a.a(yc2.h1.f433927m);
        qa2.j jVar = qa2.j.f334069a;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f13815o;
        Context context = this.f111732d;
        String string = context.getResources().getString(R.string.jdz);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f13815o = jVar.b(i1Var, context, string, new i(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        oh5.f0 f0Var;
        super.u();
        TextView textView = this.f13819s;
        if (textView == null) {
            kotlin.jvm.internal.o.o("rightTextView");
            throw null;
        }
        Context context = this.f111732d;
        textView.setText(context.getResources().getString(R.string.jdz));
        TextView textView2 = this.f13819s;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("rightTextView");
            throw null;
        }
        textView2.setVisibility(0);
        View view = this.f13820t;
        if (view == null) {
            kotlin.jvm.internal.o.o("playOptionLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorPkPanelWidget", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorPkPanelWidget", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        n92.c cVar = this.f13811h;
        h4 h4Var = ((d4) cVar.m().a(d4.class)).Y;
        if (h4Var != null) {
            if (h4Var.h()) {
                View view2 = this.f13820t;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("playOptionLayout");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorPkPanelWidget", "showRightTextView", "(Lcom/tencent/mm/plugin/finder/live/model/FinderLiveBattleData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorPkPanelWidget", "showRightTextView", "(Lcom/tencent/mm/plugin/finder/live/model/FinderLiveBattleData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (h4Var.i()) {
                WeImageView weImageView = this.f13823w;
                if (weImageView == null) {
                    kotlin.jvm.internal.o.o("startPkIcon");
                    throw null;
                }
                weImageView.setImageResource(R.raw.icons_filled_refresh);
                TextView textView3 = this.f13821u;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("startPkTextView");
                    throw null;
                }
                textView3.setText(context.getResources().getString(R.string.d6v));
            } else {
                WeImageView weImageView2 = this.f13823w;
                if (weImageView2 == null) {
                    kotlin.jvm.internal.o.o("startPkIcon");
                    throw null;
                }
                weImageView2.setImageResource(R.raw.icons_filled_play);
                TextView textView4 = this.f13821u;
                if (textView4 == null) {
                    kotlin.jvm.internal.o.o("startPkTextView");
                    throw null;
                }
                textView4.setText(context.getResources().getString(R.string.lzs));
            }
            String string = h4Var.f334440g == 1 ? context.getResources().getString(R.string.dw1) : h4Var.f334446m == 3 ? context.getResources().getString(R.string.m8r) : context.getResources().getString(R.string.dw4);
            kotlin.jvm.internal.o.d(string);
            String string2 = h4Var.f334441h == 0 ? context.getResources().getString(R.string.ljg) : context.getResources().getString(R.string.lje);
            kotlin.jvm.internal.o.d(string2);
            TextView textView5 = this.f13816p;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("headerTitleText");
                throw null;
            }
            textView5.setText(context.getResources().getString(R.string.lzr, string, string2));
            String string3 = h4Var.f334438e == 2 ? context.getResources().getString(R.string.iqp) : context.getResources().getString(R.string.lzt);
            kotlin.jvm.internal.o.d(string3);
            TextView textView6 = this.f13817q;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("battleStatusText");
                throw null;
            }
            textView6.setText(string3);
            View view3 = this.f13822v;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("anchorAcceptHeaderLayout");
                throw null;
            }
            view3.getVisibility();
            WeImageView weImageView3 = this.f13824x;
            if (weImageView3 != null) {
                weImageView3.setVisibility((h4Var.f() && h4Var.f334440g == 1 && ((zd2.v0) cVar.m().a(zd2.v0.class)).f444117J) ? 0 : 8);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            int i16 = uk.b.f373543a;
            m2.e("VisitorPkPanelWidget", "curBattle is null", null);
        }
        this.A.a();
    }

    public final View w() {
        View view = this.f13812i;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("rootView");
        throw null;
    }

    public void x() {
        this.A.a();
    }
}
