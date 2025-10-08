package xj2;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.c8;
import com.tencent.mm.plugin.finder.live.plugin.sg;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.plugin.wc;
import com.tencent.mm.plugin.finder.live.plugin.xb0;
import com.tencent.mm.plugin.finder.live.plugin.y60;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.plugin.finder.live.widget.vd;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class y extends l1 {

    /* renamed from: d */
    public final String f424249d;

    /* renamed from: e */
    public bk2.v f424250e;

    /* renamed from: f */
    public za0 f424251f;

    /* renamed from: g */
    public xb0 f424252g;

    /* renamed from: h */
    public bk2.k f424253h;

    /* renamed from: i */
    public sg f424254i;

    /* renamed from: j */
    public c8 f424255j;

    /* renamed from: k */
    public vf f424256k;

    /* renamed from: l */
    public y60 f424257l;

    /* renamed from: m */
    public wc f424258m;

    /* renamed from: n */
    public bk2.i f424259n;

    /* renamed from: o */
    public bk2.n1 f424260o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AppCompatActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f424249d = "FinderLiveReplayDecorateUIC";
    }

    public static /* synthetic */ void h(y yVar, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        if ((i16 & 4) != 0) {
            z18 = false;
        }
        yVar.g(z16, z17, z18);
    }

    public void e(boolean z16, boolean z17) throws Resources.NotFoundException {
        Integer num;
        xb0 xb0Var;
        bk2.u0 u0Var;
        bk2.u0 u0Var2;
        bk2.i iVar;
        bk2.n1 n1Var;
        String str;
        Integer num2;
        ViewGroup.LayoutParams layoutParams;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f424186c;
        String str2 = this.f424249d;
        if (k0Var != null) {
            za0 za0Var = (za0) k0Var.getPlugin(za0.class);
            if (za0Var == null) {
                View viewGenRootViewByStub = k0Var.genRootViewByStub(R.id.g1i, k0Var);
                kotlin.jvm.internal.o.e(viewGenRootViewByStub, "null cannot be cast to non-null type android.view.ViewGroup");
                za0Var = new za0((ViewGroup) viewGenRootViewByStub, k0Var, null);
            }
            this.f424251f = za0Var;
            xb0 xb0Var2 = (xb0) k0Var.getPlugin(xb0.class);
            if (xb0Var2 == null) {
                View viewGenRootViewByStub2 = k0Var.genRootViewByStub(R.id.g1k, k0Var);
                kotlin.jvm.internal.o.e(viewGenRootViewByStub2, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) viewGenRootViewByStub2;
                View viewFindViewById = viewGroup.findViewById(R.id.ozm);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                xb0Var2 = new xb0(viewGroup, (ImageView) viewFindViewById, viewGroup, k0Var);
            }
            this.f424252g = xb0Var2;
            bk2.q0 q0Var = (bk2.q0) k0Var.getPlugin(bk2.q0.class);
            if (q0Var == null) {
                View viewFindViewById2 = k0Var.findViewById(R.id.g1h);
                kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                q0Var = new bk2.q0((ViewGroup) viewFindViewById2, k0Var);
            }
            q0Var.K0(0);
            bk2.b0 b0Var = (bk2.b0) k0Var.getPlugin(bk2.b0.class);
            if (b0Var == null) {
                View viewFindViewById3 = k0Var.findViewById(R.id.g1m);
                kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
                b0Var = new bk2.b0((ViewGroup) viewFindViewById3, k0Var);
            }
            b0Var.K0(0);
            bk2.k kVar = (bk2.k) k0Var.getPlugin(bk2.k.class);
            if (kVar == null) {
                View viewFindViewById4 = k0Var.findViewById(R.id.g1l);
                kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
                kVar = new bk2.k((ViewGroup) viewFindViewById4, k0Var);
            }
            this.f424253h = kVar;
            kVar.K0(0);
            sg sgVar = (sg) k0Var.getPlugin(sg.class);
            if (sgVar == null) {
                View viewGenRootViewByStub3 = k0Var.genRootViewByStub(R.id.i95, k0Var);
                kotlin.jvm.internal.o.e(viewGenRootViewByStub3, "null cannot be cast to non-null type android.view.ViewGroup");
                sgVar = new sg((ViewGroup) viewGenRootViewByStub3, k0Var);
            }
            this.f424254i = sgVar;
            com.tencent.mm.sdk.platformtools.m2.e(str2, "initCommonInfoPlugin isLandscape = " + k0Var.isLandscape() + " anchorLiveStatePlugin: " + this.f424255j, null);
            c8 c8Var = (c8) k0Var.getPlugin(c8.class);
            if (c8Var == null) {
                View viewFindViewById5 = k0Var.findViewById(R.id.fnw);
                kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.view.ViewGroup");
                c8Var = new c8((ViewGroup) viewFindViewById5, k0Var);
            }
            this.f424255j = c8Var;
            vf vfVar = (vf) k0Var.getPlugin(vf.class);
            if (vfVar == null) {
                View viewGenRootViewByStub4 = k0Var.genRootViewByStub(R.id.g1d, k0Var);
                kotlin.jvm.internal.o.e(viewGenRootViewByStub4, "null cannot be cast to non-null type android.view.ViewGroup");
                vfVar = new vf((ViewGroup) viewGenRootViewByStub4, k0Var, null);
            }
            this.f424256k = vfVar;
            bk2.v vVar = (bk2.v) k0Var.getPlugin(bk2.v.class);
            if (vVar == null) {
                View viewFindViewById6 = k0Var.findViewById(R.id.g1g);
                kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
                vVar = new bk2.v((ViewGroup) viewFindViewById6, k0Var);
            }
            this.f424250e = vVar;
            wc wcVar = (wc) k0Var.getPlugin(wc.class);
            if (wcVar == null) {
                View viewGenRootViewByStub5 = k0Var.genRootViewByStub(R.id.g1e, k0Var);
                kotlin.jvm.internal.o.e(viewGenRootViewByStub5, "null cannot be cast to non-null type android.view.ViewGroup");
                str = "null cannot be cast to non-null type android.view.ViewGroup";
                num2 = 0;
                wcVar = new wc((ViewGroup) viewGenRootViewByStub5, k0Var, null, 4, null);
            } else {
                str = "null cannot be cast to non-null type android.view.ViewGroup";
                num2 = 0;
            }
            this.f424258m = wcVar;
            y60 y60Var = (y60) k0Var.getPlugin(y60.class);
            if (y60Var == null) {
                View viewGenRootViewByStub6 = k0Var.genRootViewByStub(R.id.fk8, k0Var);
                kotlin.jvm.internal.o.e(viewGenRootViewByStub6, str);
                y60Var = new y60((ViewGroup) viewGenRootViewByStub6, k0Var);
            }
            this.f424257l = y60Var;
            if (k0Var.isLandscape()) {
                xb0 xb0Var3 = this.f424252g;
                if (xb0Var3 != null) {
                    xb0Var3.K0(0);
                }
                View viewFindViewById7 = k0Var.findViewById(R.id.ien);
                if (viewFindViewById7 != null && (layoutParams = viewFindViewById7.getLayoutParams()) != null) {
                    int measuredHeight = k0Var.findViewById(R.id.ien) != null ? k0Var.findViewById(R.id.ien).getMeasuredHeight() : 0;
                    if (measuredHeight <= 0) {
                        measuredHeight = a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.bw);
                    }
                    layoutParams.height = measuredHeight;
                }
            } else {
                xb0 xb0Var4 = this.f424252g;
                if (xb0Var4 != null) {
                    xb0Var4.K0(8);
                }
            }
            if (((dk2.j) c(dk2.j.class)).f212135x) {
                bk2.v vVar2 = this.f424250e;
                if (vVar2 != null) {
                    vVar2.K0(0);
                    View view = (View) ((oh5.n) vVar2.f16799r).getValue();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(4);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/plugin/ReplayLivingHeaderPlugin", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/replay/plugin/ReplayLivingHeaderPlugin", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    vVar2.s1(((zd2.v0) vVar2.P0(zd2.v0.class)).f444185n);
                    ((View) ((oh5.n) vVar2.f16798q).getValue()).setOnClickListener(new bk2.u(vVar2));
                }
            } else {
                bk2.v vVar3 = this.f424250e;
                if (vVar3 != null) {
                    vVar3.K0(8);
                    View view2 = (View) ((oh5.n) vVar3.f16799r).getValue();
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    num = num2;
                    arrayList2.add(num);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/replay/plugin/ReplayLivingHeaderPlugin", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/replay/plugin/ReplayLivingHeaderPlugin", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            num = num2;
        } else {
            num = 0;
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = this.f424186c;
        if (k0Var2 != null) {
            k0Var2.registerLazyInitPluginTask("Finder.Live:" + bk2.i.class.getCanonicalName(), new r(this, k0Var2));
            k0Var2.registerLazyInitPluginTask("Finder.Live:" + bk2.u0.class.getCanonicalName(), new s(this, k0Var2));
            k0Var2.registerLazyInitPluginTask("Finder.Live:" + bk2.n1.class.getCanonicalName(), new t(this, k0Var2));
        }
        za0 za0Var2 = this.f424251f;
        if (za0Var2 != null) {
            za0.N1(za0Var2, null, false, 3, null);
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "ReplayTransition0:showReplayTransition fromFloat:" + z16, null);
            com.tencent.mm.plugin.finder.live.view.k0 k0Var3 = this.f424186c;
            if (k0Var3 == null || (n1Var = (bk2.n1) k0Var3.getPlugin(bk2.n1.class)) == null) {
                return;
            }
            bk2.k kVar2 = this.f424253h;
            com.tencent.mm.sdk.platformtools.m2.j(n1Var.f16747p, "ReplayTransition0.1:showCover,requireTouchView:" + (kVar2 != null ? kVar2.f3734d : null) + ",fromFloat:" + z16, null);
            ((dk2.j) n1Var.P0(dk2.j.class)).D = true;
            n1Var.f3734d.setVisibility(0);
            View viewT1 = n1Var.t1();
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewT1, arrayList3.toArray(), "com/tencent/mm/plugin/finder/replay/plugin/ReplayTransitionLazyPlugin", "showCover", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewT1.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewT1, "com/tencent/mm/plugin/finder/replay/plugin/ReplayTransitionLazyPlugin", "showCover", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Object value = ((oh5.n) n1Var.f16751t).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            View view3 = (View) value;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/replay/plugin/ReplayTransitionLazyPlugin", "showCover", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/replay/plugin/ReplayTransitionLazyPlugin", "showCover", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (z16) {
                n1Var.u1().setVisibility(0);
                bk2.n1.x1(n1Var, n1Var.u1(), "...", ph5.c0.i("", ".", "..", "..."), 0L, 8, null);
                return;
            }
            n1Var.w1().setVisibility(0);
            n1Var.w1().setAlpha(1.0f);
            n1Var.v1().setVisibility(0);
            n1Var.v1().setAlpha(1.0f);
            n1Var.R0().showBlurBg();
            return;
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var4 = this.f424186c;
        if (k0Var4 != null && (iVar = (bk2.i) k0Var4.getPlugin(bk2.i.class)) != null) {
            u0 u0Var3 = k1.f424159r;
            if (((Boolean) ((oh5.n) k1.f424161t).getValue()).booleanValue()) {
                iVar.K0(0);
                yj2.p pVar = iVar.f16717q;
                ViewGroup viewGroup2 = iVar.f3734d;
                if (pVar == null) {
                    pVar = (yj2.p) viewGroup2.findViewById(R.id.cq_);
                }
                iVar.f16717q = pVar;
                if (pVar != null) {
                    View viewFindViewById8 = viewGroup2.findViewById(R.id.b1w);
                    kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
                    pVar.setAnchorView(viewFindViewById8);
                }
                yj2.p pVar2 = iVar.f16717q;
                if (pVar2 != null) {
                    View view4 = pVar2.getView();
                    yj2.e0 e0Var = (yj2.e0) ((oh5.n) iVar.f16720t).getValue();
                    if (iVar.f16719s == null) {
                        yj2.o0 o0Var = new yj2.o0(view4, iVar.S0(), e0Var);
                        o0Var.f437302h = new bk2.f(o0Var, iVar);
                        iVar.f16719s = o0Var;
                    }
                    yj2.o oVar = iVar.f16719s;
                    kotlin.jvm.internal.o.d(oVar);
                    pVar2.e(oVar, ((dk2.d) iVar.S0().a(dk2.d.class)).A3());
                    View view5 = pVar2.getView();
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList5.add(num);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/replay/plugin/ReplayBulletLazyPlugin", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/finder/replay/plugin/ReplayBulletLazyPlugin", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    yj2.o oVar2 = iVar.f16719s;
                    kotlin.jvm.internal.o.d(oVar2);
                    if (iVar.f16718r == null) {
                        Context context = viewGroup2.getContext();
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        iVar.f16718r = new yj2.m(context, iVar.S0(), oVar2);
                    }
                }
            }
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var5 = this.f424186c;
        if (k0Var5 != null && (u0Var2 = (bk2.u0) k0Var5.getPlugin(bk2.u0.class)) != null) {
            ViewGroup viewGroup3 = u0Var2.f3734d;
            View viewFindViewById9 = viewGroup3.findViewById(R.id.mho);
            if (viewFindViewById9 == null) {
                viewFindViewById9 = LayoutInflater.from(viewGroup3.getContext()).inflate(R.layout.asu, viewGroup3, false);
                com.tencent.mm.sdk.platformtools.m2.j("ReplayScreenDragLazyPlugin", "seekTimeLayoutGenerator " + viewFindViewById9.hashCode(), null);
                if (viewGroup3 instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 17;
                    viewGroup3.addView(viewFindViewById9, layoutParams2);
                } else if (viewGroup3 instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams3.addRule(13);
                    viewGroup3.addView(viewFindViewById9, layoutParams3);
                }
            }
            u0Var2.f16790p = viewFindViewById9;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            View view6 = viewFindViewById9;
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin", "activate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById9.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin", "activate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        y60 y60Var2 = this.f424257l;
        if (y60Var2 != null) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var6 = this.f424186c;
            y60Var2.w1((k0Var6 == null || (u0Var = (bk2.u0) k0Var6.getPlugin(bk2.u0.class)) == null) ? null : (bk2.s0) ((oh5.n) u0Var.f16792r).getValue());
        }
        if (((dk2.j) c(dk2.j.class)).f212124m == 3 || (xb0Var = this.f424252g) == null) {
            return;
        }
        xb0Var.w1(((zd2.v0) c(zd2.v0.class)).M6(), false);
    }

    public void f(com.tencent.mm.plugin.finder.live.view.k0 baseRouter) {
        kotlin.jvm.internal.o.g(baseRouter, "baseRouter");
        tb2.e buContext = baseRouter.getBuContext();
        kotlin.jvm.internal.o.g(buContext, "<set-?>");
        this.f389186a = buContext;
        this.f424186c = baseRouter;
    }

    public final void g(boolean z16, boolean z17, boolean z18) {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f424186c;
        if (k0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.o(this.f424249d, "liveinfo:" + qd2.a.f335566a.y(((dk2.j) c(dk2.j.class)).C3()), new Object[0]);
            if (((bk2.q) k0Var.getPlugin(bk2.q.class)) == null) {
                FrameLayout frameLayout = new FrameLayout(k0Var.getContext());
                frameLayout.setElevation(2.0f);
                k0Var.addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
                new bk2.q(frameLayout, k0Var);
            }
            if (z16) {
                bk2.q qVar = (bk2.q) k0Var.getPlugin(bk2.q.class);
                if (qVar != null) {
                    String strA3 = ((dk2.j) c(dk2.j.class)).A3();
                    com.tencent.mm.sdk.platformtools.m2.j(qVar.f16767p, "showPrivateCount anchorUserName:".concat(strA3), null);
                    qVar.f3734d.setVisibility(0);
                    qVar.s1(strA3);
                    vd vdVar = qVar.f16768q;
                    if (vdVar != null) {
                        vd.d(vdVar, 9, null, 0, new bk2.o(qVar), 6, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z17) {
                bk2.q qVar2 = (bk2.q) k0Var.getPlugin(bk2.q.class);
                if (qVar2 != null) {
                    String strA32 = ((dk2.j) c(dk2.j.class)).A3();
                    com.tencent.mm.sdk.platformtools.m2.j(qVar2.f16767p, "showPrivateCount anchorUserName:".concat(strA32), null);
                    qVar2.f3734d.setVisibility(0);
                    qVar2.s1(strA32);
                    vd vdVar2 = qVar2.f16768q;
                    if (vdVar2 != null) {
                        vd.d(vdVar2, 11, null, 0, new bk2.p(qVar2), 6, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z18) {
                bk2.q qVar3 = (bk2.q) k0Var.getPlugin(bk2.q.class);
                if (qVar3 != null) {
                    String strA33 = ((dk2.j) c(dk2.j.class)).A3();
                    com.tencent.mm.sdk.platformtools.m2.j(qVar3.f16767p, "showLiveEnd anchorUserName:".concat(strA33), null);
                    qVar3.f3734d.setVisibility(0);
                    qVar3.s1(strA33);
                    vd vdVar3 = qVar3.f16768q;
                    if (vdVar3 != null) {
                        vd.d(vdVar3, 13, null, 0, new bk2.m(qVar3), 6, null);
                        return;
                    }
                    return;
                }
                return;
            }
            bk2.q qVar4 = (bk2.q) k0Var.getPlugin(bk2.q.class);
            if (qVar4 != null) {
                String strA34 = ((dk2.j) c(dk2.j.class)).A3();
                com.tencent.mm.sdk.platformtools.m2.j(qVar4.f16767p, "showPrivateCount anchorUserName:".concat(strA34), null);
                qVar4.f3734d.setVisibility(0);
                qVar4.s1(strA34);
                vd vdVar4 = qVar4.f16768q;
                if (vdVar4 != null) {
                    vd.d(vdVar4, 10, null, 0, new bk2.n(qVar4), 6, null);
                }
            }
        }
    }
}
