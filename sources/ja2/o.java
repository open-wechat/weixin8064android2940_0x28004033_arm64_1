package ja2;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.b8;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;
import qb2.h4;
import qb2.w6;
import s65.i2;
import s65.k2;
import s65.x5;
import wq4.fv1;
import wq4.o76;
import x52.nl;
import zd2.d4;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public abstract class o implements n0 {

    /* renamed from: a */
    public final View f278881a;

    /* renamed from: b */
    public final ia2.e f278882b;

    /* renamed from: c */
    public final String f278883c;

    /* renamed from: d */
    public final String f278884d;

    /* renamed from: e */
    public final String f278885e;

    /* renamed from: f */
    public final int f278886f;

    /* renamed from: g */
    public final int f278887g;

    /* renamed from: h */
    public int f278888h;

    /* renamed from: i */
    public final View f278889i;

    /* renamed from: j */
    public final View f278890j;

    /* renamed from: k */
    public final View f278891k;

    /* renamed from: l */
    public String f278892l;

    /* renamed from: m */
    public final View f278893m;

    /* renamed from: n */
    public final MMPAGView f278894n;

    /* renamed from: o */
    public final View f278895o;

    /* renamed from: p */
    public final ImageView f278896p;

    /* renamed from: q */
    public final WeImageView f278897q;

    /* renamed from: r */
    public final TextView f278898r;

    /* renamed from: s */
    public final View f278899s;

    /* renamed from: t */
    public final View f278900t;

    /* renamed from: u */
    public final TextView f278901u;

    /* renamed from: v */
    public final TextView f278902v;

    /* renamed from: w */
    public final View f278903w;

    /* renamed from: x */
    public final View f278904x;

    /* renamed from: y */
    public final View f278905y;

    /* renamed from: z */
    public final e4 f278906z;

    public o(View root, ia2.e server) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(server, "server");
        this.f278881a = root;
        this.f278882b = server;
        this.f278883c = n();
        this.f278884d = "finder_live_pk_fire_ball.pag";
        this.f278885e = "finder_live_pk_fire_ball_super_fans.pag";
        this.f278886f = (int) root.getContext().getResources().getDimension(R.dimen.dd);
        this.f278887g = is4.a.a(root.getContext(), 64.0f);
        View viewFindViewById = root.findViewById(R.id.ep_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f278889i = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.epd);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f278890j = viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.epc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f278891k = viewFindViewById3;
        this.f278892l = "red";
        View viewFindViewById4 = root.findViewById(R.id.epc);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f278893m = viewFindViewById4;
        View viewFindViewById5 = root.findViewById(R.id.epb);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        MMPAGView mMPAGView = (MMPAGView) viewFindViewById5;
        this.f278894n = mMPAGView;
        View viewFindViewById6 = root.findViewById(R.id.epe);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f278895o = viewFindViewById6;
        View viewFindViewById7 = root.findViewById(R.id.q9p);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f278896p = (ImageView) viewFindViewById7;
        View viewFindViewById8 = root.findViewById(R.id.qva);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f278897q = (WeImageView) viewFindViewById8;
        View viewFindViewById9 = root.findViewById(R.id.epg);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById9;
        this.f278898r = textView;
        View viewFindViewById10 = root.findViewById(R.id.epf);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f278899s = viewFindViewById10;
        View viewFindViewById11 = root.findViewById(R.id.ep2);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f278900t = viewFindViewById11;
        View viewFindViewById12 = root.findViewById(R.id.ep8);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById12;
        this.f278901u = textView2;
        View viewFindViewById13 = root.findViewById(R.id.ep5);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById13;
        this.f278902v = textView3;
        View viewFindViewById14 = root.findViewById(R.id.ep3);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f278903w = viewFindViewById14;
        View viewFindViewById15 = root.findViewById(R.id.ep6);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f278904x = viewFindViewById15;
        this.f278905y = root.findViewById(R.id.qq0);
        p();
        this.f278906z = new e4(new i(this), true);
        k2 k2Var = k2.f352543a;
        i2[] i2VarArr = i2.f352507d;
        mMPAGView.o(nl.f420402a.a(x5.P));
        AssetManager assets = root.getContext().getAssets();
        kotlin.jvm.internal.o.f(assets, "getAssets(...)");
        mMPAGView.k(assets, "finder_live_pk_fire_ball.pag");
        mMPAGView.setRepeatCount(0);
        mMPAGView.g();
        mMPAGView.setScaleY(1.5f);
        mMPAGView.setScaleX(1.5f);
        h12.f fVar = h12.f.f257991a;
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        float fC = fVar.c(context, 11.0f, false);
        textView2.setTextSize(1, fC);
        textView3.setTextSize(1, fC);
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        textView.setTextSize(1, fVar.c(context2, 12.6f, false));
    }

    @Override // ja2.n0
    public void c() {
        i();
        s(m(), l(), true);
        View view = this.f278895o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "onStartBattleAnimateEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "onStartBattleAnimateEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f278899s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "onStartBattleAnimateEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "onStartBattleAnimateEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f278900t;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "onStartBattleAnimateEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "onStartBattleAnimateEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // ja2.n0
    public void d(boolean z16) {
        StringBuilder sb6 = new StringBuilder("battleEnd curBattle:");
        ia2.e eVar = this.f278882b;
        sb6.append(((d4) ((b8) eVar).a().a(d4.class)).Y);
        m2.j(this.f278883c, sb6.toString(), null);
        this.f278898r.setText(xi0.m.f423963a.b(0, ":"));
        this.f278906z.d();
        if (((d4) ((b8) eVar).a().a(d4.class)).Y != null) {
            View view = this.f278895o;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "battleEnd", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "battleEnd", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (z16) {
                return;
            }
            i();
        }
    }

    @Override // ja2.n0
    public void e() {
        String str;
        Long lM = m();
        Long l16 = l();
        m2.j(this.f278883c, "updateBattleInfo: selfBattleWeCoinHot:" + lM + " otherBattleWecoinHot:" + l16, null);
        String strValueOf = String.valueOf(lM != null ? lM.longValue() : 0L);
        TextView textView = this.f278901u;
        textView.setText(strValueOf);
        String strValueOf2 = String.valueOf(l16 != null ? l16.longValue() : 0L);
        TextView textView2 = this.f278902v;
        textView2.setText(strValueOf2);
        View view = this.f278881a;
        this.f278904x.setContentDescription(view.getContext().getResources().getString(R.string.cm8, textView.getText()));
        Resources resources = view.getContext().getResources();
        Object[] objArr = new Object[2];
        xd2.p pVarV3 = ((d4) ((b8) this.f278882b).a().a(d4.class)).V3();
        if (pVarV3 == null || (str = pVarV3.f422722d) == null) {
            str = "";
        }
        objArr[0] = str;
        objArr[1] = textView2.getText();
        this.f278903w.setContentDescription(resources.getString(R.string.cm9, objArr));
        s(lM, l16, false);
    }

    @Override // ja2.n0
    public void f() {
    }

    @Override // ja2.n0
    public View g() {
        return this.f278881a;
    }

    public final void h(boolean z16) {
        o76 o76Var;
        LinkedList list;
        LinkedList list2;
        Object next;
        this.f278892l = "red";
        this.f278890j.setBackgroundDrawable(k(z16));
        this.f278891k.setBackgroundDrawable(j(z16));
        h4 h4Var = ((d4) ((b8) this.f278882b).a().a(d4.class)).Y;
        if (h4Var != null) {
            if (h4Var.f334440g != 2) {
                q(new g(this));
                return;
            }
            if (h4Var.f()) {
                fv1 fv1Var = (fv1) ph5.n0.Y(h4Var.f334443j, 0);
                Object obj = null;
                if (fv1Var == null || (list2 = fv1Var.getList(0)) == null) {
                    o76Var = null;
                } else {
                    synchronized (list2) {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it.next();
                                if (kotlin.jvm.internal.o.b(((o76) next).getString(0), ((v0) ((b8) this.f278882b).a().a(v0.class)).f444185n)) {
                                    break;
                                }
                            }
                        }
                    }
                    o76Var = (o76) next;
                }
                if (o76Var != null) {
                    this.f278890j.setBackgroundDrawable(k(z16));
                    this.f278891k.setBackgroundDrawable(j(z16));
                }
                fv1 fv1Var2 = (fv1) ph5.n0.Y(h4Var.f334443j, 1);
                if (fv1Var2 != null && (list = fv1Var2.getList(0)) != null) {
                    synchronized (list) {
                        Iterator it5 = list.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                break;
                            }
                            Object next2 = it5.next();
                            if (kotlin.jvm.internal.o.b(((o76) next2).getString(0), ((v0) ((b8) this.f278882b).a().a(v0.class)).f444185n)) {
                                obj = next2;
                                break;
                            }
                        }
                    }
                    obj = (o76) obj;
                }
                if (obj != null) {
                    this.f278892l = "blue";
                    this.f278890j.setBackgroundDrawable(j(z16));
                    this.f278891k.setBackgroundDrawable(k(z16));
                }
            }
        }
        q(new h(this));
    }

    public void i() {
        b8 b8Var = (b8) this.f278882b;
        h4 h4Var = ((d4) b8Var.a().a(d4.class)).Y;
        if (h4Var != null) {
            z52.h hVarE = w6.f335063a.e(h4Var.f334442i);
            int i16 = h4Var.f334441h;
            ImageView imageView = this.f278896p;
            View view = this.f278895o;
            if (i16 != 1) {
                imageView.setVisibility(8);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = is4.a.b(view.getContext(), h4Var.f334447n <= 3600 ? 96 : 108);
                    return;
                }
                return;
            }
            if (((d4) b8Var.a().a(d4.class)).f443706s.size() != 1) {
                imageView.setVisibility(8);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = is4.a.b(view.getContext(), h4Var.f334447n <= 3600 ? 96 : 108);
                    return;
                }
                return;
            }
            imageView.setVisibility(0);
            m1 m1Var = new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue());
            String str = hVarE != null ? hVarE.field_thumbnailFileUrl : null;
            if (str == null) {
                str = "";
            }
            ((gj0.b) m1Var.a(new z3(str, f40.f119622f))).c(imageView);
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = is4.a.b(view.getContext(), 114);
            }
        }
    }

    public final Drawable j(boolean z16) throws Resources.NotFoundException {
        View view = this.f278881a;
        if (z16) {
            Drawable drawable = view.getContext().getResources().getDrawable(R.drawable.cod);
            kotlin.jvm.internal.o.d(drawable);
            return drawable;
        }
        Drawable drawable2 = view.getContext().getResources().getDrawable(R.drawable.a0b);
        kotlin.jvm.internal.o.d(drawable2);
        return drawable2;
    }

    public final Drawable k(boolean z16) throws Resources.NotFoundException {
        View view = this.f278881a;
        if (z16) {
            Drawable drawable = view.getContext().getResources().getDrawable(R.drawable.coe);
            kotlin.jvm.internal.o.d(drawable);
            return drawable;
        }
        Drawable drawable2 = view.getContext().getResources().getDrawable(R.drawable.a0c);
        kotlin.jvm.internal.o.d(drawable2);
        return drawable2;
    }

    public Long l() {
        Object next;
        h4 h4Var = ((d4) ((b8) this.f278882b).a().a(d4.class)).Y;
        if (h4Var == null) {
            return null;
        }
        if (h4Var.f334440g != 2) {
            h4 h4Var2 = ((d4) ((b8) this.f278882b).a().a(d4.class)).Y;
            if (h4Var2 == null) {
                return null;
            }
            xd2.p pVarV3 = ((d4) ((b8) this.f278882b).a().a(d4.class)).V3();
            xd2.k kVarC = h4Var2.c(pVarV3 != null ? pVarV3.f422721c : null);
            if (kVarC != null) {
                return Long.valueOf(h4Var.f334441h == 1 ? kVarC.f422679i : kVarC.f422673c);
            }
            return null;
        }
        for (fv1 fv1Var : h4Var.f334443j) {
            LinkedList list = fv1Var.getList(0);
            kotlin.jvm.internal.o.f(list, "getMembers(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((o76) next).getString(1), ((x0) ((b8) this.f278882b).a().a(x0.class)).f444316p.f411178n)) {
                        break;
                    }
                }
            }
            if (next == null) {
                return h4Var.f334441h == 1 ? Long.valueOf(fv1Var.getLong(3)) : Long.valueOf(fv1Var.getLong(1));
            }
        }
        return null;
    }

    public Long m() {
        Object next;
        h4 h4Var = ((d4) ((b8) this.f278882b).a().a(d4.class)).Y;
        if (h4Var == null) {
            return null;
        }
        if (h4Var.f334440g != 2) {
            xd2.k kVarE = h4Var.e(((v0) ((b8) this.f278882b).a().a(v0.class)).f444185n);
            if (kVarE != null) {
                return Long.valueOf(h4Var.f334441h == 1 ? kVarE.f422679i : kVarE.f422673c);
            }
            return null;
        }
        for (fv1 fv1Var : h4Var.f334443j) {
            LinkedList list = fv1Var.getList(0);
            kotlin.jvm.internal.o.f(list, "getMembers(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((o76) next).getString(1), ((x0) ((b8) this.f278882b).a().a(x0.class)).f444316p.f411178n)) {
                        break;
                    }
                }
            }
            if (next != null) {
                return h4Var.f334441h == 1 ? Long.valueOf(fv1Var.getLong(3)) : Long.valueOf(fv1Var.getLong(1));
            }
        }
        return null;
    }

    public abstract String n();

    public boolean o() {
        h4 h4Var = ((d4) ((b8) this.f278882b).a().a(d4.class)).Y;
        boolean z16 = false;
        if (h4Var != null && h4Var.f334438e == 2) {
            z16 = true;
        }
        return !z16;
    }

    public final void p() {
        ViewGroup.LayoutParams layoutParams = this.f278894n.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        View view = this.f278881a;
        ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(((nk.b(view.getContext()).x / 2) - this.f278888h) - lk.a(view.getContext(), 8));
        ViewGroup.LayoutParams layoutParams2 = this.f278893m.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginStart((nk.b(view.getContext()).x / 2) - this.f278888h);
    }

    public final void q(di5.l lVar) {
        boolean zB = kotlin.jvm.internal.o.b(this.f278892l, "red");
        View view = this.f278891k;
        View view2 = this.f278890j;
        if (zB) {
            view2.setOnClickListener(new j(lVar));
            view.setOnClickListener(new k(lVar));
        } else {
            view2.setOnClickListener(new l(lVar));
            view.setOnClickListener(new m(lVar));
        }
    }

    public void r() {
        m2.j(this.f278883c, "showCounting", null);
        View view = this.f278900t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "showCounting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "showCounting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f278899s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "showCounting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "showCounting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // ja2.n0
    public void reset() {
        setVisible(8);
        p();
        this.f278906z.d();
    }

    public final void s(Long l16, Long l17, boolean z16) {
        StringBuilder sb6 = new StringBuilder("updateBattleBar: selfWecoinHot:");
        sb6.append(l16);
        sb6.append(" otherWecoinHot:");
        sb6.append(l17);
        sb6.append(" needInit:");
        sb6.append(z16);
        sb6.append(" visibility: ");
        View view = this.f278889i;
        sb6.append(view.getVisibility());
        m2.j(this.f278883c, sb6.toString(), null);
        if (view.getVisibility() != 0) {
            return;
        }
        view.post(new n(this, l16, l17, z16));
    }

    @Override // ja2.n0
    public void setVisible(int i16) {
        View view = this.f278881a;
        if (view.getContext() instanceof AppCompatActivity) {
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e) {
                i16 = 8;
            }
        }
        m2.j(this.f278883c, "battle setVisible: " + i16, null);
        View view2 = this.f278881a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
