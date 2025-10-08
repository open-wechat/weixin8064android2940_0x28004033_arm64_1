package com.tencent.mm.plugin.newtips;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.newtips.model.a;
import com.tencent.mm.plugin.newtips.model.i;
import com.tencent.mm.plugin.newtips.model.p;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import i60.q;
import j60.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import je0.c;
import wq4.f96;

/* loaded from: classes7.dex */
public class NewTipPreference extends Preference implements a {
    public final Context K;
    public View L;
    public View M;
    public View N;
    public final String P;
    public WeakReference Q;
    public boolean R;

    public NewTipPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        this.M = view.findViewById(R.id.lqe);
        T(this.R);
        ((q) ((o) n0.c(o.class))).getClass();
        int iC = i.c(this.P);
        HashMap map = p.f143550f;
        jc3.i.ga().n(iC);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, R.layout.c0q, viewGroup2);
        this.L = viewG;
        return viewG;
    }

    public final boolean T(boolean z16) {
        if (this.M == null) {
            return false;
        }
        m2.j("MicroMsg.NewTips.NewTipPreference", "hash:%d, showRedDot() show:%s", Integer.valueOf(hashCode()), Boolean.valueOf(z16));
        if (z16) {
            View view = this.M;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/newtips/NewTipPreference", "showRedDot", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/newtips/NewTipPreference", "showRedDot", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        View view2 = this.M;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/newtips/NewTipPreference", "showRedDot", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/newtips/NewTipPreference", "showRedDot", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return this.P;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        if (this.N == null) {
            this.N = new View(this.K);
        }
        return this.N;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        r rVar;
        m2.j("MicroMsg.NewTips.NewTipPreference", "hash:%d, showRedPoint() show:%s", Integer.valueOf(hashCode()), Boolean.valueOf(z16));
        if (!T(z16)) {
            return false;
        }
        this.R = z16;
        WeakReference weakReference = this.Q;
        if (weakReference == null || (rVar = (r) weakReference.get()) == null) {
            return true;
        }
        ((h0) rVar).notifyDataSetChanged();
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        ((q) ((o) n0.c(o.class))).getClass();
        return i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, com.tencent.mm.plugin.newtips.model.q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
        ((q) ((o) n0.c(o.class))).getClass();
        i.b(this, qVar, z16);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }

    public NewTipPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NewTipPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.Q = null;
        this.R = false;
        this.K = context;
        this.G = R.layout.byv;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rc0.a.f344137a, i16, 0);
        String string = typedArrayObtainStyledAttributes.getString(0);
        this.P = string;
        typedArrayObtainStyledAttributes.recycle();
        m2.j("MicroMsg.NewTips.NewTipPreference", "NewTipPreference() path:%s", string);
    }
}
