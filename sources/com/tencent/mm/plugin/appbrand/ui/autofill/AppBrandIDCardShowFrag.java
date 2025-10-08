package com.tencent.mm.plugin.appbrand.ui.autofill;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.b;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import nc1.a;
import nc1.c;
import nc1.c0;
import nc1.d;
import nc1.e;
import nc1.f;
import nc1.g;
import nc1.i;
import nc1.m0;
import wq4.lb;
import wq4.ys5;
import wt0.d0;
import wt0.q0;

/* loaded from: classes8.dex */
public class AppBrandIDCardShowFrag extends MMFragment {

    /* renamed from: d, reason: collision with root package name */
    public m0 f84290d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f84291e;

    /* renamed from: f, reason: collision with root package name */
    public View f84292f;

    /* renamed from: g, reason: collision with root package name */
    public j f84293g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f84294h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f84295i;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f84296m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f84297n;

    /* renamed from: o, reason: collision with root package name */
    public Button f84298o;

    /* renamed from: p, reason: collision with root package name */
    public CheckBox f84299p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f84300q;

    /* renamed from: r, reason: collision with root package name */
    public LinearLayout f84301r;

    /* renamed from: s, reason: collision with root package name */
    public View f84302s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f84303t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f84304u;

    @Override // com.tencent.mm.ui.MMFragment
    public void dealContentView(View view) {
        m0 m0Var = this.f84290d;
        if (m0Var == null || ((c0) m0Var).f309813a.f84313p == null) {
            m2.e("MicroMsg.AppBrandIDCardShowFrag", "idCardUILogic or idCardUILogic.getIDCardShowInfo() is null, err", null);
            return;
        }
        this.f84291e = (LinearLayout) view.findViewById(R.id.f39884xs);
        this.f84294h = (ImageView) view.findViewById(R.id.f39881xp);
        this.f84295i = (TextView) view.findViewById(R.id.f39880xo);
        this.f84296m = (RecyclerView) view.findViewById(R.id.f39886xu);
        this.f84297n = (TextView) view.findViewById(R.id.f39877xl);
        this.f84298o = (Button) view.findViewById(R.id.f39879xn);
        this.f84299p = (CheckBox) view.findViewById(R.id.f39878xm);
        this.f84300q = (TextView) view.findViewById(R.id.a0_);
        this.f84301r = (LinearLayout) view.findViewById(R.id.f39876xk);
        this.f84302s = view.findViewById(R.id.f39889xx);
        this.f84303t = (TextView) view.findViewById(R.id.f39887xv);
        this.f84304u = (TextView) view.findViewById(R.id.f39888xw);
        View viewInflate = ad.b(getContext()).inflate(R.layout.b_, (ViewGroup) null);
        this.f84292f = viewInflate;
        viewInflate.setBackgroundColor(getResources().getColor(R.color.a07));
        this.f84293g = new j(this.f84292f);
        this.f84291e.addView(this.f84292f, 0, new LinearLayout.LayoutParams(-1, b.a(getActivity())));
        ys5 ys5Var = ((c0) this.f84290d).f309813a.f84313p;
        this.f84293g.g(ys5Var.f415490g);
        this.f84293g.c(new a(this));
        d0.f417016a.b(this.f84294h, ys5Var.f415491h, wt0.a.h(), q0.f417042d);
        this.f84295i.setText(ys5Var.f415492i + " " + ys5Var.f415493m);
        LinkedList linkedList = ys5Var.f415494n;
        if (linkedList != null) {
            this.f84296m.setVisibility(0);
            this.f84296m.setLayoutManager(new LinearLayoutManager(getContext()));
            this.f84296m.setAdapter(new i(linkedList));
        } else {
            m2.e("MicroMsg.AppBrandIDCardShowFrag", "idCardShowInfo.user_id_list is null", null);
            this.f84296m.setVisibility(8);
        }
        this.f84297n.setText(ys5Var.f415495o);
        if (x8.K0(ys5Var.f415496p)) {
            this.f84298o.setText(getString(R.string.f46134ml));
        } else {
            this.f84298o.setText(ys5Var.f415496p);
        }
        m2.j("MicroMsg.AppBrandIDCardShowFrag", "idCardShowInfo.auth_checked:%b", Boolean.valueOf(ys5Var.f415501u));
        this.f84299p.setChecked(ys5Var.f415501u);
        this.f84298o.setEnabled(ys5Var.f415501u);
        if (x8.K0(ys5Var.f415502v)) {
            this.f84299p.setText(getString(R.string.f46135mm));
        } else {
            this.f84299p.setText(ys5Var.f415502v);
        }
        this.f84299p.setOnCheckedChangeListener(new nc1.b(this));
        this.f84298o.setOnClickListener(new c(this));
        lb lbVar = ys5Var.f415497q;
        if (lbVar != null) {
            this.f84300q.setText(lbVar.f403923d);
            this.f84300q.setOnClickListener(new d(this, ys5Var));
        }
        LinkedList linkedList2 = ys5Var.f415498r;
        if (linkedList2 != null) {
            linkedList2.size();
            if (linkedList2.size() == 0) {
                this.f84301r.setVisibility(8);
                return;
            }
            if (linkedList2.size() == 1) {
                this.f84301r.setVisibility(0);
                View view2 = this.f84302s;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f84304u.setVisibility(8);
                if (linkedList2.get(0) != null) {
                    this.f84303t.setText(((lb) linkedList2.get(0)).f403923d);
                    this.f84303t.setOnClickListener(new e(this, ys5Var));
                    return;
                }
                return;
            }
            this.f84301r.setVisibility(0);
            View view3 = this.f84302s;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f84304u.setVisibility(0);
            if (linkedList2.get(0) != null) {
                this.f84303t.setText(((lb) linkedList2.get(0)).f403923d);
                this.f84303t.setOnClickListener(new f(this, ys5Var));
            }
            if (linkedList2.get(1) != null) {
                this.f84304u.setText(((lb) linkedList2.get(1)).f403923d);
                this.f84304u.setOnClickListener(new g(this, ys5Var));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return R.layout.f44143fc;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean noActionBar() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void onSwipeBack() {
        m0 m0Var = this.f84290d;
        if (m0Var != null) {
            ((c0) m0Var).f309813a.onSwipeBack();
        }
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean supportNavigationSwipeBack() {
        return false;
    }
}
