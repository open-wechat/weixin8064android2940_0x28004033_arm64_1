package aa2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.pk.factory.FinderLivePayLinkConvertFactory;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import i72.k3;
import i72.m3;
import java.util.ArrayList;
import java.util.LinkedList;
import v72.k1;
import wq4.j35;
import wq4.mn1;
import wq4.ra;

/* loaded from: classes3.dex */
public final class w0 extends com.tencent.mm.plugin.finder.live.widget.d0 implements View.OnClickListener {
    public final m3 H;
    public k1 I;

    /* renamed from: J, reason: collision with root package name */
    public final ArrayList f2060J;
    public i1 K;
    public final WxRecyclerAdapter L;
    public final oh5.g M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(Context context, m3 controller) {
        super(context, false, null, 0.75f, 6, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.H = controller;
        FinderLivePayLinkConvertFactory finderLivePayLinkConvertFactory = new FinderLivePayLinkConvertFactory();
        ArrayList arrayList = new ArrayList();
        this.f2060J = arrayList;
        this.L = new WxRecyclerAdapter(finderLivePayLinkConvertFactory, arrayList, false);
        this.M = oh5.h.a(new s0(context, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.r2_;
        WeButton weButton = (WeButton) q5.b.a(rootView, R.id.r2_);
        if (weButton != null) {
            i16 = R.id.f39449r34;
            TextView textView = (TextView) q5.b.a(rootView, R.id.f39449r34);
            if (textView != null) {
                i16 = R.id.b5i;
                WeButton weButton2 = (WeButton) q5.b.a(rootView, R.id.b5i);
                if (weButton2 != null) {
                    i16 = R.id.f40511ca1;
                    TextView textView2 = (TextView) q5.b.a(rootView, R.id.f40511ca1);
                    if (textView2 != null) {
                        i16 = R.id.ci6;
                        LinearLayout linearLayout = (LinearLayout) q5.b.a(rootView, R.id.ci6);
                        if (linearLayout != null) {
                            i16 = R.id.riw;
                            LinearLayout linearLayout2 = (LinearLayout) q5.b.a(rootView, R.id.riw);
                            if (linearLayout2 != null) {
                                i16 = R.id.riy;
                                WeButton weButton3 = (WeButton) q5.b.a(rootView, R.id.riy);
                                if (weButton3 != null) {
                                    i16 = R.id.rjo;
                                    LinearLayout linearLayout3 = (LinearLayout) q5.b.a(rootView, R.id.rjo);
                                    if (linearLayout3 != null) {
                                        i16 = R.id.gyq;
                                        RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(rootView, R.id.gyq);
                                        if (relativeLayout != null) {
                                            i16 = R.id.f41954i05;
                                            WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.f41954i05);
                                            if (weImageView != null) {
                                                i16 = R.id.imn;
                                                ProgressBar progressBar = (ProgressBar) q5.b.a(rootView, R.id.imn);
                                                if (progressBar != null) {
                                                    i16 = R.id.lqa;
                                                    WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(rootView, R.id.lqa);
                                                    if (wxRecyclerView != null) {
                                                        i16 = R.id.r9o;
                                                        TextView textView3 = (TextView) q5.b.a(rootView, R.id.r9o);
                                                        if (textView3 != null) {
                                                            i16 = R.id.pkg;
                                                            RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(rootView, R.id.pkg);
                                                            if (relativeLayout2 != null) {
                                                                this.I = new k1((FrameLayout) rootView, weButton, textView, weButton2, textView2, linearLayout, linearLayout2, weButton3, linearLayout3, relativeLayout, weImageView, progressBar, wxRecyclerView, textView3, relativeLayout2);
                                                                weImageView.setOnClickListener(this);
                                                                k1 k1Var = this.I;
                                                                if (k1Var == null) {
                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                    throw null;
                                                                }
                                                                TextView waitingText = k1Var.f379810l;
                                                                kotlin.jvm.internal.o.f(waitingText, "waitingText");
                                                                sj.a(waitingText);
                                                                k1 k1Var2 = this.I;
                                                                if (k1Var2 == null) {
                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                    throw null;
                                                                }
                                                                k1Var2.f379802d.setOnClickListener(this);
                                                                k1 k1Var3 = this.I;
                                                                if (k1Var3 == null) {
                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                    throw null;
                                                                }
                                                                k1Var3.f379805g.setOnClickListener(this);
                                                                k1 k1Var4 = this.I;
                                                                if (k1Var4 == null) {
                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                    throw null;
                                                                }
                                                                k1Var4.f379800b.setOnClickListener(this);
                                                                k1 k1Var5 = this.I;
                                                                if (k1Var5 == null) {
                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                    throw null;
                                                                }
                                                                k1Var5.f379809k.setLayoutManager(new LinearLayoutManager(this.f111497e));
                                                                k1 k1Var6 = this.I;
                                                                if (k1Var6 == null) {
                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                    throw null;
                                                                }
                                                                k1Var6.f379809k.setAdapter(this.L);
                                                                return;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    public final void Q(boolean z16, mn1 mn1Var) {
        com.tencent.mm.plugin.finder.live.widget.d0.J(this, null, false, 0, 7, null);
        if (!z16) {
            if (mn1Var != null) {
                R(mn1Var);
            }
        } else {
            S(true);
            v0 v0Var = new v0(this);
            m3 m3Var = this.H;
            m3Var.getClass();
            m2.j("FinderLivePayMicControl", "requestPurchaseInfo", null);
            ld2.u.d(m3Var, null, null, new k3(false, m3Var, v0Var, null), 3, null);
        }
    }

    public final void R(mn1 mn1Var) throws Resources.NotFoundException {
        if (mn1Var != null) {
            S(false);
            ra raVar = (ra) mn1Var.getCustom(2);
            if (raVar != null) {
                if (raVar.getBoolean(3)) {
                    k1 k1Var = this.I;
                    if (k1Var == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    k1Var.f379804f.setVisibility(8);
                    k1 k1Var2 = this.I;
                    if (k1Var2 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    k1Var2.f379806h.setVisibility(0);
                    k1 k1Var3 = this.I;
                    if (k1Var3 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    k1Var3.f379801c.setVisibility(0);
                } else {
                    k1 k1Var4 = this.I;
                    if (k1Var4 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    k1Var4.f379804f.setVisibility(0);
                    k1 k1Var5 = this.I;
                    if (k1Var5 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    k1Var5.f379806h.setVisibility(8);
                    k1 k1Var6 = this.I;
                    if (k1Var6 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    k1Var6.f379801c.setVisibility(8);
                }
                k1 k1Var7 = this.I;
                if (k1Var7 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                k1Var7.f379810l.setText(this.f111497e.getResources().getString(R.string.mmz, Integer.valueOf(raVar.getInteger(5))));
                ArrayList arrayList = this.f2060J;
                arrayList.clear();
                LinkedList<j35> list = raVar.getList(4);
                kotlin.jvm.internal.o.f(list, "getApplyed_audience_list(...)");
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
                for (j35 j35Var : list) {
                    kotlin.jvm.internal.o.d(j35Var);
                    arrayList2.add(new ga2.n(j35Var));
                }
                arrayList.addAll(arrayList2);
                this.L.notifyDataSetChanged();
            }
        }
    }

    public final void S(boolean z16) {
        if (z16) {
            k1 k1Var = this.I;
            if (k1Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            k1Var.f379808j.setVisibility(0);
            k1 k1Var2 = this.I;
            if (k1Var2 != null) {
                k1Var2.f379803e.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
        }
        k1 k1Var3 = this.I;
        if (k1Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        k1Var3.f379808j.setVisibility(8);
        k1 k1Var4 = this.I;
        if (k1Var4 != null) {
            k1Var4.f379803e.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.ds7;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLivePayMicWaittingPanel"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            r0 = 0
            if (r7 == 0) goto L27
            int r7 = r7.getId()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            goto L28
        L27:
            r7 = r0
        L28:
            v72.k1 r1 = r6.I
            java.lang.String r2 = "uiBinding"
            if (r1 == 0) goto Ld3
            com.tencent.mm.ui.widget.imageview.WeImageView r1 = r1.f379807i
            int r1 = r1.getId()
            r3 = 0
            r4 = 1
            if (r7 != 0) goto L39
            goto L44
        L39:
            int r5 = r7.intValue()
            if (r5 != r1) goto L44
            com.tencent.mm.plugin.finder.live.widget.d0.h(r6, r3, r4, r0)
            goto Lbb
        L44:
            v72.k1 r1 = r6.I
            if (r1 == 0) goto Lcf
            com.tencent.mm.ui.widget.button.WeButton r1 = r1.f379802d
            int r1 = r1.getId()
            if (r7 != 0) goto L51
            goto L59
        L51:
            int r5 = r7.intValue()
            if (r5 != r1) goto L59
        L57:
            r1 = r4
            goto L6e
        L59:
            v72.k1 r1 = r6.I
            if (r1 == 0) goto Lcb
            com.tencent.mm.ui.widget.button.WeButton r1 = r1.f379805g
            int r1 = r1.getId()
            if (r7 != 0) goto L66
            goto L6d
        L66:
            int r5 = r7.intValue()
            if (r5 != r1) goto L6d
            goto L57
        L6d:
            r1 = r3
        L6e:
            if (r1 == 0) goto L92
            qa2.j r7 = qa2.j.f334069a
            com.tencent.mm.ui.widget.dialog.i1 r0 = r6.K
            android.content.Context r1 = r6.f111497e
            android.content.res.Resources r2 = r1.getResources()
            r3 = 2131764230(0x7f102406, float:1.9159588E38)
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            aa2.u0 r3 = new aa2.u0
            r3.<init>(r6)
            com.tencent.mm.ui.widget.dialog.i1 r7 = r7.b(r0, r1, r2, r3)
            r6.K = r7
            goto Lbb
        L92:
            v72.k1 r1 = r6.I
            if (r1 == 0) goto Lc7
            com.tencent.mm.ui.widget.button.WeButton r1 = r1.f379800b
            int r1 = r1.getId()
            if (r7 != 0) goto L9f
            goto Lbb
        L9f:
            int r7 = r7.intValue()
            if (r7 != r1) goto Lbb
            com.tencent.mm.plugin.finder.live.widget.d0.h(r6, r3, r4, r0)
            oh5.g r7 = r6.M
            oh5.n r7 = (oh5.n) r7
            java.lang.Object r7 = r7.getValue()
            r0 = r7
            aa2.t r0 = (aa2.t) r0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 7
            r5 = 0
            com.tencent.mm.plugin.finder.live.widget.d0.J(r0, r1, r2, r3, r4, r5)
        Lbb:
            java.lang.String r7 = "onClick"
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r1 = "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLivePayMicWaittingPanel"
            java.lang.String r2 = "android/view/View$OnClickListener"
            ie0.a.h(r6, r1, r2, r7, r0)
            return
        Lc7:
            kotlin.jvm.internal.o.o(r2)
            throw r0
        Lcb:
            kotlin.jvm.internal.o.o(r2)
            throw r0
        Lcf:
            kotlin.jvm.internal.o.o(r2)
            throw r0
        Ld3:
            kotlin.jvm.internal.o.o(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: aa2.w0.onClick(android.view.View):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
