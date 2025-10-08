package s72;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.jf;
import com.tencent.mm.plugin.finder.feed.qf;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import com.tencent.mm.view.MMPAGView;
import com.tencent.mm.view.ratio.RatioLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.fv1;
import wq4.g21;
import wq4.o76;
import wq4.v61;
import xm2.o9;

/* loaded from: classes3.dex */
public final class k extends u42.c implements u42.h, ba2.r1 {

    /* renamed from: e */
    public final String f353049e;

    /* renamed from: f */
    public final int f353050f;

    /* renamed from: g */
    public long f353051g;

    /* renamed from: h */
    public ca2.a f353052h;

    /* renamed from: i */
    public ia2.g f353053i;

    /* renamed from: m */
    public ia2.g f353054m;

    /* renamed from: n */
    public o92.a f353055n;

    /* renamed from: o */
    public o92.a f353056o;

    /* renamed from: p */
    public int f353057p;

    /* renamed from: q */
    public boolean f353058q;

    /* renamed from: r */
    public final j f353059r;

    /* renamed from: s */
    public String f353060s;

    /* renamed from: t */
    public String f353061t;

    /* renamed from: u */
    public kotlinx.coroutines.q2 f353062u;

    /* renamed from: v */
    public kotlinx.coroutines.q2 f353063v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353049e = "LiveConvertBattleUIController";
        this.f353050f = 1;
        this.f353057p = 0;
        this.f353059r = new j(this);
    }

    @Override // u42.c
    public void C3() {
        View rootView;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View rootView2;
        ImageView imageView;
        MMPAGView mMPAGView;
        FinderItem feedObject;
        u42.g gVar = this.f369882d;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        this.f353060s = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.field_username;
        c75.s0 s0Var = gVar.f369890i;
        View viewN = s0Var != null ? s0Var.n(R.id.ep9) : null;
        if (viewN != null) {
            this.f353052h = new ca2.j(viewN, this);
        }
        j jVar = this.f353059r;
        if (viewN != null && (mMPAGView = (MMPAGView) viewN.findViewById(R.id.eou)) != null) {
            this.f353053i = new k52.d(mMPAGView, jVar);
        }
        if (viewN != null && (rootView2 = viewN.getRootView()) != null && (imageView = (ImageView) rootView2.findViewById(R.id.g98)) != null) {
            this.f353054m = new ia2.k(imageView, jVar);
        }
        if (viewN != null && (viewGroup2 = (ViewGroup) viewN.findViewById(R.id.eoh)) != null) {
            this.f353055n = new wa2.b(viewGroup2, this);
        }
        if (viewN != null && (rootView = viewN.getRootView()) != null && (viewGroup = (ViewGroup) rootView.findViewById(R.id.exz)) != null) {
            this.f353056o = new wa2.a(viewGroup);
        }
        if (viewN != null) {
            s65.a1.h(viewN, new g(this));
        }
    }

    @Override // u42.c
    public void I3() {
        V3();
    }

    @Override // u42.c
    public void L3() {
        ia2.g gVar = this.f353053i;
        if (gVar != null) {
            ((k52.d) gVar).reset();
        }
        ia2.g gVar2 = this.f353054m;
        if (gVar2 != null) {
            ((ia2.k) gVar2).reset();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M3(boolean r13) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.k.M3(boolean):void");
    }

    public final void N3(boolean z16) {
        ia2.g gVarS3;
        String str;
        ArrayList arrayList;
        pp2.a aVar;
        pp2.b7 liveFeedDecorator;
        pp2.b7 liveFeedDecorator2;
        pp2.a aVar2;
        pp2.b7 liveFeedDecorator3;
        o76 o76Var;
        o76 o76Var2;
        LinkedList list;
        Object next;
        LinkedList list2;
        Object next2;
        com.tencent.mm.sdk.platformtools.m2.j(this.f353049e, "battleStart withAnim:" + z16, null);
        if (this.f353052h == null) {
            return;
        }
        boolean z17 = false;
        this.f353057p = 0;
        o92.a aVar3 = this.f353055n;
        if (aVar3 != null) {
            ((wa2.b) aVar3).a(z16);
        }
        o92.a aVar4 = this.f353056o;
        if (aVar4 != null) {
            ((wa2.a) aVar4).a(z16);
        }
        for (o92.a aVar5 : U3()) {
            if (aVar5 != null) {
                aVar5.a(z16);
            }
        }
        ca2.a aVar6 = this.f353052h;
        if (aVar6 != null) {
            ca2.j jVar = (ca2.j) aVar6;
            View view = jVar.f21286a;
            Context context = view != null ? view.getContext() : null;
            if (context != null) {
                jVar.d(0);
                kotlinx.coroutines.x0 x0Var = jVar.f21287b.f369882d.f369888g;
                if (x0Var != null) {
                    kotlinx.coroutines.l.d(x0Var, null, null, new ca2.e(jVar, context, null), 3, null);
                }
                View view2 = jVar.f21286a;
                if (view2 != null) {
                    View view3 = jVar.f21310y;
                    if (view3 != null) {
                        view3.setBackgroundDrawable(view2.getContext().getResources().getDrawable(R.drawable.a0c));
                    }
                    View view4 = jVar.f21311z;
                    if (view4 != null) {
                        view4.setBackgroundDrawable(view2.getContext().getResources().getDrawable(R.drawable.a0b));
                    }
                    qb2.h4 h4VarT3 = jVar.f21287b.T3();
                    if (h4VarT3 != null && h4VarT3.f334440g == 2) {
                        fv1 fv1Var = (fv1) ph5.n0.Y(h4VarT3.f334443j, 0);
                        if (fv1Var == null || (list2 = fv1Var.getList(0)) == null) {
                            o76Var = null;
                        } else {
                            synchronized (list2) {
                                Iterator it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        if (kotlin.jvm.internal.o.b(((o76) next2).getString(0), jVar.f21287b.f353060s)) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                            }
                            o76Var = (o76) next2;
                        }
                        if (o76Var != null) {
                            View view5 = jVar.f21310y;
                            if (view5 != null) {
                                view5.setBackgroundDrawable(view2.getContext().getResources().getDrawable(R.drawable.a0c));
                            }
                            View view6 = jVar.f21311z;
                            if (view6 != null) {
                                view6.setBackgroundDrawable(view2.getContext().getResources().getDrawable(R.drawable.a0b));
                            }
                        }
                        fv1 fv1Var2 = (fv1) ph5.n0.Y(h4VarT3.f334443j, 1);
                        if (fv1Var2 == null || (list = fv1Var2.getList(0)) == null) {
                            o76Var2 = null;
                        } else {
                            synchronized (list) {
                                Iterator it5 = list.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        next = it5.next();
                                        if (kotlin.jvm.internal.o.b(((o76) next).getString(0), jVar.f21287b.f353060s)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                            }
                            o76Var2 = (o76) next;
                        }
                        if (o76Var2 != null) {
                            View view7 = jVar.f21310y;
                            if (view7 != null) {
                                view7.setBackgroundDrawable(view2.getContext().getResources().getDrawable(R.drawable.a0b));
                            }
                            View view8 = jVar.f21311z;
                            if (view8 != null) {
                                view8.setBackgroundDrawable(view2.getContext().getResources().getDrawable(R.drawable.a0c));
                            }
                        }
                    }
                }
                TextView textView = jVar.f21291f;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                View view9 = jVar.f21292g;
                if (view9 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view9, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view9.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view9, "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view10 = jVar.f21302q;
                if (view10 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view10, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view10.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view10, "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                kotlinx.coroutines.q2 q2Var = jVar.A;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                kotlinx.coroutines.x0 x0Var2 = jVar.f21287b.f369882d.f369888g;
                jVar.A = x0Var2 != null ? kotlinx.coroutines.l.d(x0Var2, null, null, new ca2.b(jVar, null), 3, null) : null;
                TextView textView2 = jVar.f21303r;
                if (textView2 != null) {
                    xi0.l lVar = xi0.m.f423963a;
                    qb2.h4 h4VarT32 = jVar.f21287b.T3();
                    textView2.setText(lVar.b(h4VarT32 != null ? h4VarT32.f334436c : 0, ":"));
                }
                v42.e eVar = (v42.e) jVar.f21287b.B3(v42.e.class);
                o9 o9VarN3 = eVar != null ? ((v32.l) eVar).N3() : null;
                FinderLivePlayView finderLivePlayView = o9VarN3 instanceof FinderLivePlayView ? (FinderLivePlayView) o9VarN3 : null;
                oh5.l videoParam = finderLivePlayView != null ? finderLivePlayView.getVideoParam() : null;
                if (videoParam != null) {
                    int iE0 = md2.k4.f304092a.E0(((Number) videoParam.f319907d).intValue(), ((Number) videoParam.f319908e).intValue());
                    View view11 = jVar.f21286a;
                    if (view11 != null) {
                        view11.setPadding(0, iE0, 0, 0);
                    }
                    if (view11 != null) {
                        view11.requestLayout();
                    }
                }
                if (z16) {
                    b32.g gVar = b32.h.f11556a;
                    k kVar = jVar.f21287b;
                    b32.s1 s1VarB = gVar.b(kVar.f353060s);
                    String avatarUrl = s1VarB != null ? s1VarB.getAvatarUrl() : null;
                    b32.s1 s1VarB2 = gVar.b(kVar.f353060s);
                    String strG0 = s1VarB2 != null ? s1VarB2.G0() : null;
                    ImageView imageView = jVar.f21296k;
                    if (imageView != null) {
                        oe2.p1 p1Var = oe2.p1.f319052a;
                        p1Var.a().c(new oe2.w(avatarUrl, null, 2, null), imageView, p1Var.h(oe2.o1.f319029h));
                    }
                    TextView textView3 = jVar.f21297l;
                    if (textView3 != null) {
                        textView3.setText(strG0);
                    }
                    ca2.c cVar = new ca2.c(jVar);
                    v42.e eVar2 = (v42.e) kVar.B3(v42.e.class);
                    o9 o9VarN32 = eVar2 != null ? ((v32.l) eVar2).N3() : null;
                    FinderLivePlayView finderLivePlayView2 = o9VarN32 instanceof FinderLivePlayView ? (FinderLivePlayView) o9VarN32 : null;
                    List listF = (finderLivePlayView2 == null || (liveFeedDecorator3 = finderLivePlayView2.getLiveFeedDecorator()) == null) ? null : ((qf) liveFeedDecorator3).f();
                    if (listF == null || (aVar2 = (pp2.a) ph5.n0.X(listF)) == null || (str = aVar2.f329396a) == null) {
                        str = "";
                    }
                    if (finderLivePlayView2 != null && (liveFeedDecorator2 = finderLivePlayView2.getLiveFeedDecorator()) != null) {
                        qf qfVar = (qf) liveFeedDecorator2;
                        String strH = qfVar.h();
                        StringBuilder sb6 = new StringBuilder("getPkUserData sdkUserId\uff1a");
                        sb6.append(str);
                        sb6.append(" micUserCache: ");
                        HashMap map = qfVar.f102976q;
                        sb6.append(map);
                        com.tencent.mm.sdk.platformtools.m2.j(strH, sb6.toString(), null);
                        if (map.get(str) != null) {
                            xd2.p pVar = (xd2.p) map.get(str);
                            if (pVar != null) {
                                cVar.invoke(pVar);
                            }
                            z17 = true;
                        } else {
                            qfVar.f102984y.put(str, cVar);
                            if (!qfVar.f102965f) {
                                qfVar.p();
                            }
                        }
                    }
                    String str2 = jVar.f21288c;
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "setCurLinkMicUserInfo anchorList: " + listF + " otherAnchorUserId: " + str + " result: " + z17, null);
                    if (finderLivePlayView2 != null && (liveFeedDecorator = finderLivePlayView2.getLiveFeedDecorator()) != null) {
                        ca2.h hVar = new ca2.h(jVar);
                        jf jfVar = ((qf) liveFeedDecorator).f102969j;
                        jfVar.getClass();
                        jfVar.C = hVar;
                    }
                    if (!z17) {
                        com.tencent.mm.sdk.platformtools.m2.j(str2, "loadOtherUserInfo use joinLiveData", null);
                        d dVar = (d) kVar.A3(d.class);
                        if (dVar != null && (arrayList = dVar.f352869i) != null && (aVar = (pp2.a) ph5.n0.X(arrayList)) != null) {
                            jVar.c(aVar.f329400e, aVar.f329397b, aVar.f329399d, aVar.f329396a);
                        }
                    }
                } else {
                    View view12 = jVar.f21294i;
                    if (view12 != null) {
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(view12, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view12.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view12, "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    jVar.e();
                    View view13 = jVar.f21302q;
                    if (view13 != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList5.add(0);
                        Collections.reverse(arrayList5);
                        ie0.a.d(view13, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view13.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(view13, "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view14 = jVar.f21304s;
                    if (view14 != null) {
                        ArrayList arrayList6 = new ArrayList();
                        ThreadLocal threadLocal5 = je0.c.f279565a;
                        arrayList6.add(0);
                        Collections.reverse(arrayList6);
                        ie0.a.d(view14, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view14.setVisibility(((Integer) arrayList6.get(0)).intValue());
                        ie0.a.f(view14, "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view15 = jVar.f21305t;
                    if (view15 != null) {
                        ArrayList arrayList7 = new ArrayList();
                        ThreadLocal threadLocal6 = je0.c.f279565a;
                        arrayList7.add(8);
                        Collections.reverse(arrayList7);
                        ie0.a.d(view15, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view15.setVisibility(((Integer) arrayList7.get(0)).intValue());
                        ie0.a.f(view15, "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
        }
        if (!z16) {
            ia2.g gVarS32 = S3();
            if (gVarS32 != null) {
                gVarS32.setVisibility(8);
                return;
            }
            return;
        }
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        sf2.f1 f1Var = baseFinderFeed instanceof sf2.f1 ? (sf2.f1) baseFinderFeed : null;
        if (f1Var != null) {
            qb2.h4 h4VarT33 = T3();
            f1Var.f355338f = h4VarT33 != null ? h4VarT33.f334434a : null;
        }
        kotlinx.coroutines.x0 x0Var3 = this.f369882d.f369888g;
        if (x0Var3 == null || (gVarS3 = S3()) == null) {
            return;
        }
        gVarS3.b(x0Var3);
    }

    public final void O3(long j16) {
        kotlinx.coroutines.q2 q2Var = this.f353062u;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.x0 x0Var = this.f369882d.f369888g;
        this.f353062u = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new e(this, j16, null), 3, null) : null;
    }

    public final void P3(long j16) {
        kotlinx.coroutines.q2 q2Var = this.f353063v;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.x0 x0Var = this.f369882d.f369888g;
        this.f353063v = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new f(this, j16, null), 3, null) : null;
    }

    public final List Q3() {
        pp2.b7 liveFeedDecorator;
        v42.e eVar = (v42.e) B3(v42.e.class);
        pp2.k4 k4VarN3 = eVar != null ? ((v32.l) eVar).N3() : null;
        FinderLivePlayView finderLivePlayView = k4VarN3 instanceof FinderLivePlayView ? (FinderLivePlayView) k4VarN3 : null;
        return (finderLivePlayView == null || (liveFeedDecorator = finderLivePlayView.getLiveFeedDecorator()) == null) ? new ArrayList() : ((qf) liveFeedDecorator).f();
    }

    public final int R3() {
        ArrayList arrayList;
        pp2.b7 liveFeedDecorator;
        v42.e eVar = (v42.e) B3(v42.e.class);
        pp2.k4 k4VarN3 = eVar != null ? ((v32.l) eVar).N3() : null;
        FinderLivePlayView finderLivePlayView = k4VarN3 instanceof FinderLivePlayView ? (FinderLivePlayView) k4VarN3 : null;
        if (finderLivePlayView != null && (liveFeedDecorator = finderLivePlayView.getLiveFeedDecorator()) != null) {
            return ((qf) liveFeedDecorator).f().size();
        }
        d dVar = (d) A3(d.class);
        if (dVar == null || (arrayList = dVar.f352869i) == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final ia2.g S3() {
        ia2.g gVar;
        return (R3() <= 1 || (gVar = this.f353054m) == null) ? this.f353053i : gVar;
    }

    public final qb2.h4 T3() {
        d dVar = (d) A3(d.class);
        if (dVar != null) {
            return dVar.f352868h;
        }
        return null;
    }

    public final ArrayList U3() {
        pp2.b7 liveFeedDecorator;
        ArrayList arrayList = new ArrayList();
        v42.e eVar = (v42.e) B3(v42.e.class);
        pp2.k4 k4VarN3 = eVar != null ? ((v32.l) eVar).N3() : null;
        FinderLivePlayView finderLivePlayView = k4VarN3 instanceof FinderLivePlayView ? (FinderLivePlayView) k4VarN3 : null;
        if (finderLivePlayView != null && (liveFeedDecorator = finderLivePlayView.getLiveFeedDecorator()) != null) {
            ArrayList arrayList2 = new ArrayList();
            RatioLayout ratioLayout = ((qf) liveFeedDecorator).f102961b;
            if (ratioLayout != null) {
                int childCount = ratioLayout.getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt = ratioLayout.getChildAt(i16);
                    if (childAt instanceof l92.e) {
                        arrayList2.add(childAt);
                    }
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                o92.a battleResultWidgetCallback = ((l92.e) it.next()).getBattleResultWidgetCallback();
                if (battleResultWidgetCallback != null) {
                    arrayList.add(battleResultWidgetCallback);
                }
            }
        }
        return arrayList;
    }

    public final void V3() {
        this.f353057p = 0;
        ia2.g gVar = this.f353053i;
        if (gVar != null) {
            ((k52.d) gVar).reset();
        }
        ia2.g gVar2 = this.f353054m;
        if (gVar2 != null) {
            ((ia2.k) gVar2).reset();
        }
        o92.a aVar = this.f353055n;
        if (aVar != null) {
            ((wa2.b) aVar).reset();
        }
        Iterator it = U3().iterator();
        while (it.hasNext()) {
            o92.a aVar2 = (o92.a) it.next();
            if (aVar2 != null) {
                aVar2.reset();
            }
        }
        o92.a aVar3 = this.f353056o;
        if (aVar3 != null) {
            ((wa2.a) aVar3).reset();
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f353049e, "battle setVisible: 8", null);
        ca2.a aVar4 = this.f353052h;
        if (aVar4 != null) {
            ((ca2.j) aVar4).d(8);
        }
        kotlinx.coroutines.q2 q2Var = this.f353063v;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var2 = this.f353062u;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        ca2.a aVar5 = this.f353052h;
        if (aVar5 != null) {
            ca2.j jVar = (ca2.j) aVar5;
            jVar.d(8);
            kotlinx.coroutines.q2 q2Var3 = jVar.A;
            if (q2Var3 != null) {
                kotlinx.coroutines.o2.a(q2Var3, null, 1, null);
            }
            jVar.A = null;
        }
    }

    @Override // ba2.r1
    public xd2.k W2() {
        qb2.h4 h4VarT3 = T3();
        if (h4VarT3 != null) {
            return h4VarT3.e(this.f353060s);
        }
        return null;
    }

    public final void W3() {
        ca2.a aVar = this.f353052h;
        if (aVar != null) {
            ca2.j jVar = (ca2.j) aVar;
            Long lB = jVar.b();
            Long lA = jVar.a();
            com.tencent.mm.sdk.platformtools.m2.j(jVar.f21288c, "updateBattleInfo: selfBattleWeCoinHot:" + lB + " otherBattleWecoinHot:" + lA + " otherAnchorUserName: " + jVar.f21287b.f353061t, null);
            TextView textView = jVar.f21306u;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = jVar.f21307v;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            jVar.f(lB, lA, false);
        }
    }

    @Override // ba2.r1
    public xd2.k Y1() {
        qb2.h4 h4VarT3 = T3();
        String str = null;
        if (h4VarT3 == null) {
            return null;
        }
        String str2 = this.f353061t;
        if (str2 == null) {
            pp2.a aVar = (pp2.a) ph5.n0.X(Q3());
            if (aVar != null) {
                str = aVar.f329397b;
            }
        } else {
            str = str2;
        }
        return h4VarT3.c(str);
    }

    @Override // ba2.r1
    public qb2.h4 b2() {
        return T3();
    }

    @Override // u42.h
    public void onLiveMsg(g21 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        if (T3() != null) {
            this.f353058q = true;
            W3();
        }
    }

    @Override // u42.h
    public void onLiveStart(v61 v61Var) {
        if (T3() != null) {
            W3();
        }
    }
}
