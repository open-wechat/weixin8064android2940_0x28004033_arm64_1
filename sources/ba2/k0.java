package ba2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import md2.n4;
import md2.p4;

/* loaded from: classes3.dex */
public final class k0 extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final n92.c f13787h;

    /* renamed from: i, reason: collision with root package name */
    public View f13788i;

    /* renamed from: m, reason: collision with root package name */
    public View f13789m;

    /* renamed from: n, reason: collision with root package name */
    public View f13790n;

    /* renamed from: o, reason: collision with root package name */
    public View f13791o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f13792p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f13793q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f13794r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f13795s;

    /* renamed from: t, reason: collision with root package name */
    public View f13796t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, n92.e userInterface, n92.c pluginAbility) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userInterface, "userInterface");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        this.f13787h = pluginAbility;
        ViewGroup.LayoutParams layoutParams = this.f111735g.f389043d.getLayoutParams();
        if (layoutParams != null) {
            View view = this.f13788i;
            if (view != null) {
                layoutParams.height = (nk.b(view.getContext()).y * 3) / 4;
            } else {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dnx;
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
        return p4Var.b(R.layout.dnx, root, false, n4Var, context, ad.b(context));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f13788i = rootView;
        View viewFindViewById = rootView.findViewById(R.id.hqq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f13795s = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.f6c);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f13796t = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.r9o);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f13794r = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.f39076bp);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f13789m = viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.b5i);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f13790n = viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R.id.f40839r61);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f13791o = viewFindViewById6;
        View view = this.f13789m;
        if (view == null) {
            kotlin.jvm.internal.o.o("acceptBtn");
            throw null;
        }
        view.setOnClickListener(this);
        View view2 = this.f13790n;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        view2.setOnClickListener(this);
        View view3 = this.f13796t;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("leftLayout");
            throw null;
        }
        view3.setOnClickListener(this);
        View view4 = this.f13791o;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("exitMicBtn");
            throw null;
        }
        view4.setOnClickListener(this);
        TextView textView = this.f13795s;
        if (textView == null) {
            kotlin.jvm.internal.o.o("headerTitleText");
            throw null;
        }
        oj.o0(textView.getPaint(), 0.8f);
        TextView textView2 = this.f13794r;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("waittingTextView");
            throw null;
        }
        oj.o0(textView2.getPaint(), 0.8f);
        ((WeImageView) rootView.findViewById(R.id.f6b)).setIconColor(this.f111732d.getResources().getColor(R.color.f35939q5));
        ((WeImageView) rootView.findViewById(R.id.r8y)).s(R.raw.icons_outlined_time, R.color.Blue_100);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorWaitingPkPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.f39076bp) {
            a();
            aj0.c.e(this.f13787h.l(), aj0.b.f3772j4, null, 2, null);
        } else {
            Context context = this.f111732d;
            qa2.j jVar = qa2.j.f334069a;
            if (numValueOf != null && numValueOf.intValue() == R.id.b5i) {
                this.f13792p = jVar.a(this.f13792p, context, new i0(this));
            } else if (numValueOf != null && numValueOf.intValue() == R.id.f40839r61) {
                this.f13793q = jVar.c(this.f13793q, context, new j0(this));
            } else if (numValueOf != null && numValueOf.intValue() == R.id.f6c) {
                a();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorWaitingPkPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x02a6  */
    @Override // com.tencent.mm.plugin.finder.live.widget.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void u() {
        /*
            Method dump skipped, instructions count: 692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ba2.k0.u():void");
    }
}
