package x92;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import di5.p;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import md2.k4;
import oh5.n;
import org.json.JSONException;
import qa2.s;
import qb2.dd;
import qb2.e4;
import wq4.na4;
import yc2.m2;
import zd2.d4;
import zd2.x0;

/* loaded from: classes3.dex */
public class h extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: h */
    public final n92.c f421589h;

    /* renamed from: i */
    public final p f421590i;

    /* renamed from: m */
    public final String f421591m;

    /* renamed from: n */
    public View f421592n;

    /* renamed from: o */
    public View f421593o;

    /* renamed from: p */
    public View f421594p;

    /* renamed from: q */
    public TextView f421595q;

    /* renamed from: r */
    public TextView f421596r;

    /* renamed from: s */
    public long f421597s;

    /* renamed from: t */
    public boolean f421598t;

    /* renamed from: u */
    public final oh5.g f421599u;

    /* renamed from: v */
    public final oh5.g f421600v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, n92.c pluginAbility, p dismiss) {
        super(context, false, null, false, 14, null);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(dismiss, "dismiss");
        this.f421589h = pluginAbility;
        this.f421590i = dismiss;
        this.f421591m = w();
        boolean z16 = true;
        this.f421598t = true;
        this.f421599u = oh5.h.a(new b(context, this));
        this.f421600v = oh5.h.a(new d(context, this));
        ViewGroup.LayoutParams layoutParams = this.f111735g.f389043d.getLayoutParams();
        if (layoutParams != null) {
            Point pointB = nk.b(a3.f181960a);
            int i16 = pointB.x;
            int i17 = pointB.y;
            System.nanoTime();
            if (!oj.y() && !oj.Q() && !oj.A()) {
                z16 = false;
            }
            String str = z.f182616a;
            if (!z16) {
                i17 = i17 >= i16 ? i17 : i16;
            }
            layoutParams.height = i17 / 2;
        }
        this.f111735g.f389043d.setBackgroundResource(R.drawable.a0m);
    }

    public void A() {
        na4 na4Var = ((d4) this.f421589h.m().a(d4.class)).T;
        if (na4Var == null) {
            return;
        }
        ((y92.h) ((n) this.f421599u).getValue()).x((int) na4Var.f405535d);
    }

    public void B() throws Resources.NotFoundException {
        p92.e eVar = (p92.e) ((n) this.f421600v).getValue();
        n92.c cVar = this.f421589h;
        eVar.w(((d4) cVar.m().a(d4.class)).T.f405536e, ((d4) cVar.m().a(d4.class)).T.f405535d);
    }

    public void C() {
        na4 na4Var = ((d4) this.f421589h.m().a(d4.class)).T;
        long j16 = na4Var != null ? na4Var.f405535d : 0L;
        u();
        z(j16);
        this.f421597s = j16;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.auw;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.dvw);
        o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        o.g(rootView, "rootView");
        this.f421592n = rootView;
        View viewFindViewById = rootView.findViewById(R.id.el5);
        o.f(viewFindViewById, "findViewById(...)");
        this.f421593o = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.ek0);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f421594p = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.jiv);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f421595q = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.jjq);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f421596r = (TextView) viewFindViewById4;
        View view = this.f421593o;
        if (view == null) {
            o.o("finderLiveAnchorLinkWayLayout");
            throw null;
        }
        view.setOnClickListener(this);
        View view2 = this.f421594p;
        if (view2 != null) {
            view2.setOnClickListener(this);
        } else {
            o.o("finderLiveAnchorLinkConditionLayout");
            throw null;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/moreaction/FinderLiveMicMoreActionWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        View view2 = this.f421593o;
        if (view2 == null) {
            o.o("finderLiveAnchorLinkWayLayout");
            throw null;
        }
        int id6 = view2.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            this.f421598t = false;
            a();
            A();
        } else {
            View view3 = this.f421594p;
            if (view3 == null) {
                o.o("finderLiveAnchorLinkConditionLayout");
                throw null;
            }
            int id7 = view3.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                this.f421598t = false;
                a();
                B();
                s.b(s.f334078a, m2.f434126z, null, null, 0, 0, 30, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/moreaction/FinderLiveMicMoreActionWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        this.f421590i.invoke(Boolean.valueOf(this.f421598t), Boolean.valueOf(this.f421597s != ((d4) this.f421589h.m().a(d4.class)).T.f405535d));
    }

    public String w() {
        return "FinderLiveMicMoreActionWidget";
    }

    public void x(int i16) {
        n92.c cVar = this.f421589h;
        cVar.k(i16);
        v.V(new e(this, i16));
        dd ddVarP = cVar.p();
        if (ddVarP != null) {
            ((e4) ddVarP).l0(((x0) cVar.m().a(x0.class)).f444317q.getLong(0), ((x0) cVar.m().a(x0.class)).f444313m, i16, ((d4) cVar.m().a(d4.class)).T.f405537f, ((d4) cVar.m().a(d4.class)).T.f405538g, ((d4) cVar.m().a(d4.class)).T.f405539h, ((d4) cVar.m().a(d4.class)).T.f405540i, new f(this));
        }
    }

    public void y(int i16) {
        n92.c cVar = this.f421589h;
        long j16 = i16;
        if (((d4) cVar.m().a(d4.class)).T.f405535d != j16) {
            ((d4) cVar.m().a(d4.class)).T.f405535d = j16;
        }
        cVar.k(i16);
        dd ddVarP = cVar.p();
        if (ddVarP != null) {
            ((e4) ddVarP).l0(((x0) cVar.m().a(x0.class)).f444317q.getLong(0), ((x0) cVar.m().a(x0.class)).f444313m, j16, ((d4) cVar.m().a(d4.class)).T.f405537f, ((d4) cVar.m().a(d4.class)).T.f405538g, ((d4) cVar.m().a(d4.class)).T.f405539h, ((d4) cVar.m().a(d4.class)).T.f405540i, new g(this));
        }
    }

    public void z(long j16) {
        k4 k4Var = k4.f304092a;
        boolean zX2 = k4Var.x2(j16);
        Context context = this.f111732d;
        if (zX2) {
            TextView textView = this.f421595q;
            if (textView == null) {
                o.o("micConditionText");
                throw null;
            }
            textView.setText(context.getResources().getString(R.string.dur));
        } else if (k4Var.y2(j16)) {
            TextView textView2 = this.f421595q;
            if (textView2 == null) {
                o.o("micConditionText");
                throw null;
            }
            textView2.setText(context.getResources().getString(R.string.duu));
        } else if (k4Var.w2(j16)) {
            TextView textView3 = this.f421595q;
            if (textView3 == null) {
                o.o("micConditionText");
                throw null;
            }
            textView3.setText(context.getResources().getString(R.string.dup));
        } else if (k4Var.z2(j16)) {
            TextView textView4 = this.f421595q;
            if (textView4 == null) {
                o.o("micConditionText");
                throw null;
            }
            textView4.setText(context.getResources().getString(R.string.lz6));
        } else {
            TextView textView5 = this.f421595q;
            if (textView5 == null) {
                o.o("micConditionText");
                throw null;
            }
            textView5.setText(context.getResources().getString(R.string.duo));
        }
        TextView textView6 = this.f421596r;
        if (textView6 == null) {
            o.o("micWayText");
            throw null;
        }
        textView6.setText(v.y((int) j16, 16) ? context.getResources().getString(R.string.duk) : context.getResources().getString(R.string.dui));
        this.f421598t = true;
    }
}
