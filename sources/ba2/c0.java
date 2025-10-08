package ba2;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.pa;
import i72.u1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import md2.k4;
import org.json.JSONException;
import qb2.h4;
import tw4.u7;
import wq4.fv1;
import wq4.o76;
import zd2.d4;
import zd2.p2;

/* loaded from: classes3.dex */
public class c0 extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: h */
    public final com.tencent.mm.plugin.finder.live.plugin.i f13736h;

    /* renamed from: i */
    public com.tencent.mm.ui.widget.dialog.i1 f13737i;

    /* renamed from: m */
    public com.tencent.mm.ui.widget.dialog.i1 f13738m;

    /* renamed from: n */
    public v72.f f13739n;

    /* renamed from: o */
    public final LinkedList f13740o;

    /* renamed from: p */
    public final LinkedList f13741p;

    /* renamed from: q */
    public final HashMap f13742q;

    /* renamed from: r */
    public int f13743r;

    /* renamed from: s */
    public qb2.m f13744s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Context context, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f13736h = basePlugin;
        this.f13740o = new LinkedList();
        this.f13741p = new LinkedList();
        this.f13742q = new HashMap();
        this.f13743r = 1;
    }

    public final void A() {
        String str;
        String str2;
        if (this.f13740o.size() == 1) {
            xd2.p pVar = (xd2.p) ph5.n0.X(this.f13740o);
            if (pVar == null || (str2 = pVar.f422719a) == null) {
                str2 = "";
            }
            y(str2);
            return;
        }
        if (this.f13741p.size() == 1) {
            xd2.p pVar2 = (xd2.p) ph5.n0.X(this.f13741p);
            if (pVar2 == null || (str = pVar2.f422719a) == null) {
                str = "";
            }
            y(str);
            return;
        }
        HashMap map = this.f13742q;
        synchronized (map) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                ((z) ((Map.Entry) it.next()).getValue()).b(true);
            }
        }
    }

    public void B(z viewHolder) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
    }

    public final void C(qb2.m battleData) {
        kotlin.jvm.internal.o.g(battleData, "battleData");
        this.f13744s = battleData;
        super.u();
        D();
        E();
    }

    public final void D() {
        z();
        LinkedList linkedList = this.f13740o;
        qa2.k kVar = qa2.k.f334070d;
        v72.f fVar = this.f13739n;
        if (fVar == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        LinearLayout redTeamLayout = fVar.f379694g;
        kotlin.jvm.internal.o.f(redTeamLayout, "redTeamLayout");
        w(linkedList, kVar, redTeamLayout);
        LinkedList linkedList2 = this.f13741p;
        qa2.k kVar2 = qa2.k.f334071e;
        v72.f fVar2 = this.f13739n;
        if (fVar2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        LinearLayout blueTeamLayout = fVar2.f379689b;
        kotlin.jvm.internal.o.f(blueTeamLayout, "blueTeamLayout");
        w(linkedList2, kVar2, blueTeamLayout);
        A();
    }

    public void E() throws Resources.NotFoundException {
        this.f13743r = 1;
        v72.f fVar = this.f13739n;
        if (fVar == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        fVar.f379690c.setVisibility(8);
        v72.f fVar2 = this.f13739n;
        if (fVar2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        fVar2.f379692e.setVisibility(0);
        v72.f fVar3 = this.f13739n;
        if (fVar3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        fVar3.f379697j.setVisibility(8);
        v72.f fVar4 = this.f13739n;
        if (fVar4 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        fVar4.f379691d.setText(this.f111732d.getResources().getString(R.string.d6x));
    }

    public void F() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f13736h;
        if (((d4) iVar.P0(d4.class)).f443706s.size() < 2) {
            return;
        }
        if (this.f13740o.size() + this.f13741p.size() == ((d4) iVar.P0(d4.class)).f443706s.size() + 1) {
            m2.j("FinderLiveAnchorTeamPkApplyPanelWidget", "updateAnchorMicUserList save user, return", null);
        } else {
            D();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.anf;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.asx;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(rootView, R.id.asx);
        if (linearLayout != null) {
            i16 = R.id.c_0;
            WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.c_0);
            if (weImageView != null) {
                i16 = R.id.c_2;
                TextView textView = (TextView) q5.b.a(rootView, R.id.c_2);
                if (textView != null) {
                    i16 = R.id.c_u;
                    LinearLayout linearLayout2 = (LinearLayout) q5.b.a(rootView, R.id.c_u);
                    if (linearLayout2 != null) {
                        i16 = R.id.f6a;
                        View viewA = q5.b.a(rootView, R.id.f6a);
                        if (viewA != null) {
                            i16 = R.id.f6c;
                            FrameLayout frameLayout = (FrameLayout) q5.b.a(rootView, R.id.f6c);
                            if (frameLayout != null) {
                                i16 = R.id.fn8;
                                ImageView imageView = (ImageView) q5.b.a(rootView, R.id.fn8);
                                if (imageView != null) {
                                    i16 = R.id.lqt;
                                    LinearLayout linearLayout3 = (LinearLayout) q5.b.a(rootView, R.id.lqt);
                                    if (linearLayout3 != null) {
                                        i16 = R.id.nzb;
                                        TextView textView2 = (TextView) q5.b.a(rootView, R.id.nzb);
                                        if (textView2 != null) {
                                            i16 = R.id.nzi;
                                            TextView textView3 = (TextView) q5.b.a(rootView, R.id.nzi);
                                            if (textView3 != null) {
                                                i16 = R.id.p_m;
                                                TextView textView4 = (TextView) q5.b.a(rootView, R.id.p_m);
                                                if (textView4 != null) {
                                                    this.f13739n = new v72.f((NestedScrollView) rootView, linearLayout, weImageView, textView, linearLayout2, viewA, frameLayout, imageView, linearLayout3, textView2, textView3, textView4);
                                                    ((WeImageView) viewA.findViewById(R.id.f6b)).setIconColor(this.f111732d.getResources().getColor(R.color.aaz));
                                                    v72.f fVar = this.f13739n;
                                                    if (fVar == null) {
                                                        kotlin.jvm.internal.o.o("uiBinding");
                                                        throw null;
                                                    }
                                                    fVar.f379695h.setOnClickListener(this);
                                                    v72.f fVar2 = this.f13739n;
                                                    if (fVar2 == null) {
                                                        kotlin.jvm.internal.o.o("uiBinding");
                                                        throw null;
                                                    }
                                                    fVar2.f379692e.setOnClickListener(this);
                                                    v72.f fVar3 = this.f13739n;
                                                    if (fVar3 != null) {
                                                        oj.o0(fVar3.f379696i.getPaint(), 0.8f);
                                                        return;
                                                    } else {
                                                        kotlin.jvm.internal.o.o("uiBinding");
                                                        throw null;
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

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        LiveRoomControllerStore liveRoomControllerStore;
        qb2.m mVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorTeamPkApplyPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.f fVar = this.f13739n;
        if (fVar == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = fVar.f379695h.getId();
        Context context = this.f111732d;
        qa2.j jVar = qa2.j.f334069a;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f13736h;
        if (numValueOf != null && numValueOf.intValue() == id6) {
            h4 h4Var = ((d4) iVar.P0(d4.class)).Y;
            boolean z16 = h4Var != null && h4Var.h();
            qa2.s sVar = qa2.s.f334078a;
            if (z16) {
                qa2.s.b(sVar, yc2.m2.D, null, null, 0, 0, 30, null);
            } else {
                qa2.s.b(sVar, yc2.m2.C, null, null, 0, 0, 30, null);
            }
            this.f13737i = jVar.c(this.f13737i, context, new b0(this));
        } else {
            v72.f fVar2 = this.f13739n;
            if (fVar2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = fVar2.f379692e.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                int i16 = this.f13743r;
                if (i16 != 1) {
                    if (i16 == 2) {
                        this.f13738m = jVar.a(this.f13738m, context, new a0(this));
                    } else if (i16 == 3) {
                        a();
                        aj0.c.e(iVar.f106920g, aj0.b.f3772j4, null, 2, null);
                    }
                } else if (((p2) iVar.P0(p2.class)).L3(true)) {
                    LinkedList linkedList = new LinkedList();
                    fv1 fv1Var = new fv1();
                    LinkedList<xd2.p> linkedList2 = this.f13740o;
                    for (xd2.p pVar : linkedList2) {
                        LinkedList list = fv1Var.getList(0);
                        o76 o76Var = new o76();
                        o76Var.set(0, pVar.f422721c);
                        o76Var.set(1, pVar.f422719a);
                        list.add(o76Var);
                    }
                    linkedList.add(fv1Var);
                    fv1 fv1Var2 = new fv1();
                    LinkedList<xd2.p> linkedList3 = this.f13741p;
                    for (xd2.p pVar2 : linkedList3) {
                        LinkedList list2 = fv1Var2.getList(0);
                        o76 o76Var2 = new o76();
                        o76Var2.set(0, pVar2.f422721c);
                        o76Var2.set(1, pVar2.f422719a);
                        list2.add(o76Var2);
                    }
                    linkedList.add(fv1Var2);
                    if (linkedList2.size() + linkedList3.size() == ((d4) iVar.P0(d4.class)).f443706s.size() + 1) {
                        xd2.m mVarU0 = iVar.U0();
                        if (mVarU0 != null && (liveRoomControllerStore = mVarU0.f422692f) != null && (mVar = this.f13744s) != null) {
                            mVar.f334616f = linkedList;
                            u1 u1Var = (u1) liveRoomControllerStore.controller(u1.class);
                            if (u1Var != null) {
                                u1Var.S3(mVar, null);
                            }
                        }
                    } else {
                        Context context2 = a3.f181960a;
                        u7.makeText(context2, context2.getResources().getString(R.string.d6y), 0).show();
                    }
                    a();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorTeamPkApplyPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean p() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        super.u();
        D();
        E();
    }

    public final void w(LinkedList linkedList, qa2.k kVar, LinearLayout linearLayout) {
        z zVar;
        linearLayout.removeAllViews();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            xd2.p pVar = (xd2.p) it.next();
            HashMap map = this.f13742q;
            if (map.containsKey(pVar.f422719a)) {
                zVar = (z) map.get(pVar.f422719a);
            } else {
                View viewInflate = LayoutInflater.from(this.f111732d).inflate(R.layout.ane, (ViewGroup) null, false);
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                zVar = new z(this, viewInflate);
            }
            if (zVar != null) {
                String str = pVar.f422719a;
                if (str == null) {
                    str = "";
                }
                map.put(str, zVar);
                zVar.f13898g = pVar;
                boolean zL3 = d3.L3(pVar.f422721c);
                oe2.p1 p1Var = oe2.p1.f319052a;
                ImageView imageView = zVar.f13894c;
                if (zL3) {
                    p1Var.a().c(new oe2.w(pVar.f422720b, null, 2, null), imageView, p1Var.h(oe2.o1.f319029h));
                } else {
                    p1Var.l().c(new oe2.w(pVar.f422720b, null, 2, null), imageView, p1Var.h(oe2.o1.f319033o));
                }
                bv4.m mVarC = bv4.n0.c(pa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pa paVar = (pa) mVarC;
                Context context = zVar.f13892a.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                TextView textView = zVar.f13895d;
                TextPaint paint = textView.getPaint();
                kotlin.jvm.internal.o.f(paint, "getPaint(...)");
                textView.setText(pa.Ub(paVar, context, paint, k4.G0(k4.f304092a, pVar.f422721c, pVar.f422722d, false, 4, null), 0, 8, null));
                zVar.a(kVar);
                B(zVar);
                x(zVar, linearLayout);
            }
        }
    }

    public final void x(z zVar, LinearLayout linearLayout) {
        if (zVar != null) {
            View view = zVar.f13892a;
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(is4.a.b(view.getContext(), 118), is4.a.b(view.getContext(), 138));
            layoutParams.leftMargin = linearLayout.getChildCount() == 0 ? 0 : is4.a.b(this.f111732d, 8);
            linearLayout.addView(view, layoutParams);
        }
    }

    public final void y(String str) {
        HashMap map = this.f13742q;
        synchronized (map) {
            for (Map.Entry entry : map.entrySet()) {
                if (kotlin.jvm.internal.o.b(entry.getKey(), str)) {
                    ((z) entry.getValue()).b(false);
                } else {
                    ((z) entry.getValue()).b(true);
                }
            }
        }
    }

    public void z() {
        this.f13740o.clear();
        this.f13741p.clear();
        if (((d4) this.f13736h.P0(d4.class)).f443706s.size() == 2) {
            this.f13740o.add(((d4) this.f13736h.P0(d4.class)).M3());
            List list = ((d4) this.f13736h.P0(d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    this.f13741p.add((xd2.p) it.next());
                }
            }
            return;
        }
        if (((d4) this.f13736h.P0(d4.class)).f443706s.size() == 3) {
            this.f13740o.add(((d4) this.f13736h.P0(d4.class)).M3());
            List list2 = ((d4) this.f13736h.P0(d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list2, "<get-anchorPkMicUserList>(...)");
            synchronized (list2) {
                int i16 = 0;
                for (Object obj : list2) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    xd2.p pVar = (xd2.p) obj;
                    if (i16 == 1) {
                        this.f13740o.add(pVar);
                    } else {
                        this.f13741p.add(pVar);
                    }
                    i16 = i17;
                }
            }
        }
    }
}
