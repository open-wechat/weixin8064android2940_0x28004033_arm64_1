package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.LoadingTipsView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mx4.b;
import nt0.kc;
import oh5.g;
import oh5.h;
import p55.d;
import ph5.b0;
import ph5.h0;
import ph5.n0;
import ph5.q1;
import t75.k;
import t75.l;
import us4.m;
import wf3.f;
import yf3.ab;
import yf3.bb;
import yf3.cb;
import yf3.db;
import yf3.e7;
import yf3.eb;
import yf3.fb;
import yf3.gb;
import yf3.hb;
import yf3.ib;
import yf3.lb;
import yf3.mb;
import yf3.mg;
import yf3.nb;
import yf3.ob;
import yf3.ra;
import yf3.sa;
import yf3.ta;
import yf3.ua;
import yf3.va;
import yf3.wa;
import yf3.xa;
import yf3.za;
import yw0.n;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes3.dex */
public final class RecommendDeleteContactUI extends MMActivity {
    public static final /* synthetic */ int B = 0;
    public final f A;

    /* renamed from: e, reason: collision with root package name */
    public final g f145022e = h.a(new ua(this));

    /* renamed from: f, reason: collision with root package name */
    public final g f145023f = h.a(new sa(this));

    /* renamed from: g, reason: collision with root package name */
    public final g f145024g = h.a(new ra(this));

    /* renamed from: h, reason: collision with root package name */
    public final g f145025h = h.a(new ta(this));

    /* renamed from: i, reason: collision with root package name */
    public final g f145026i = h.a(new nb(this));

    /* renamed from: m, reason: collision with root package name */
    public final g f145027m = h.a(new ob(this));

    /* renamed from: n, reason: collision with root package name */
    public final g f145028n = h.a(new mb(this));

    /* renamed from: o, reason: collision with root package name */
    public final g f145029o = h.a(new ab(this));

    /* renamed from: p, reason: collision with root package name */
    public boolean f145030p;

    /* renamed from: q, reason: collision with root package name */
    public LoadingTipsView f145031q;

    /* renamed from: r, reason: collision with root package name */
    public final HashSet f145032r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f145033s;

    /* renamed from: t, reason: collision with root package name */
    public final b f145034t;

    /* renamed from: u, reason: collision with root package name */
    public n f145035u;

    /* renamed from: v, reason: collision with root package name */
    public View f145036v;

    /* renamed from: w, reason: collision with root package name */
    public final g f145037w;

    /* renamed from: x, reason: collision with root package name */
    public final g f145038x;

    /* renamed from: y, reason: collision with root package name */
    public final g f145039y;

    /* renamed from: z, reason: collision with root package name */
    public String f145040z;

    public RecommendDeleteContactUI() {
        h.a(new xa(this));
        h.a(new wa(this));
        this.f145032r = new HashSet();
        this.f145033s = new ArrayList();
        b bVar = new b();
        bVar.f307688e = new db(this);
        bVar.f307689f = new eb(this);
        this.f145034t = bVar;
        this.f145037w = h.a(new cb(this));
        this.f145038x = h.a(new lb(this));
        this.f145039y = h.a(new ib(this));
        h.a(new bb(this));
        this.f145040z = "infrequentcontactsortpage_sessionid_" + kc.c();
        this.A = new f(this);
    }

    public final void K6(List list) {
        if (x8.L0(list)) {
            return;
        }
        ArrayList arrayList = (ArrayList) ((oh5.n) this.f145037w).getValue();
        o.d(list);
        arrayList.removeAll(n0.V0(list));
        AppCompatActivity context = getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = getContext().getResources().getString(R.string.mf7);
        b4Var.b(R.raw.check_mark_regular);
        b4Var.c();
        b bVar = this.f145034t;
        List list2 = bVar.f307687d;
        if (list2 != null) {
            h0.A(list2, new va(list));
        }
        List list3 = bVar.f307687d;
        int size = list3 != null ? list3.size() : 0;
        m2.j("MicroMsg.RecommendDeleteContactUI", "dealDeleteContact() called with: userNameList = " + list + " remainSize:" + size, null);
        View view = this.f145036v;
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI", "dealDeleteContact", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI", "dealDeleteContact", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        n nVar = this.f145035u;
        if (nVar != null) {
            ((in.n0) nVar).b(bVar);
        }
        if (size <= 0 && this.f145030p) {
            L6();
        }
        Q6();
    }

    public final void L6() {
        View view = this.f145036v;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI", "fresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI", "fresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        showLoading();
        this.f145040z = "infrequentcontactsortpage_sessionid_" + kc.c();
        this.A.B3(wf3.h.f391611a);
        Q6();
    }

    public final WeButton M6() {
        Object value = ((oh5.n) this.f145023f).getValue();
        o.f(value, "getValue(...)");
        return (WeButton) value;
    }

    public final String N6() {
        return (String) ((oh5.n) this.f145039y).getValue();
    }

    public final boolean O6() {
        List list = this.f145034t.f307687d;
        if (list == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = ((mx4.a) obj).f307682d;
            if (true ^ (str == null || str.length() == 0)) {
                arrayList.add(obj);
            }
        }
        return arrayList.isEmpty() ^ true;
    }

    public final void P6(boolean z16) {
        if (!z16) {
            M6().setVisibility(4);
        } else {
            M6().setVisibility(O6() ? 0 : 8);
        }
    }

    public final void Q6() {
        int size;
        ArrayList arrayList = (ArrayList) ((oh5.n) this.f145037w).getValue();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            o.d(str);
            if (true ^ wk5.n0.K(str)) {
                arrayList2.add(next);
            }
        }
        P6(true);
        List list = this.f145034t.f307687d;
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (((mx4.a) obj).f307684f) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                if (!wk5.n0.K(((mx4.a) next2).f307682d)) {
                    arrayList4.add(next2);
                }
            }
            size = arrayList4.size();
        } else {
            size = 0;
        }
        m2.j("MicroMsg.RecommendDeleteContactUI", "freshButton() called selectedItemsCount:" + size + " userNameList:" + arrayList2, null);
        M6().setEnabled(size > 0);
        M6().setText(size > 0 ? getString(R.string.f46338t0) + '(' + size + ')' : getString(R.string.f46338t0));
    }

    public final void R6(boolean z16) throws Resources.NotFoundException {
        this.f145030p = z16;
        m2.j("MicroMsg.RecommendDeleteContactUI", "updateFreshButton() called with: enabled = " + z16, null);
        g gVar = this.f145028n;
        g gVar2 = this.f145029o;
        if (z16) {
            Object value = ((oh5.n) gVar2).getValue();
            o.f(value, "getValue(...)");
            ((WeImageView) value).setIconColor(getContext().getResources().getColor(R.color.Link_100));
            Object value2 = ((oh5.n) gVar).getValue();
            o.f(value2, "getValue(...)");
            ((TextView) value2).setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, StateSet.WILD_CARD}, new int[]{getContext().getResources().getColor(R.color.Link_120), getContext().getResources().getColor(R.color.Link_100)}));
            return;
        }
        Object value3 = ((oh5.n) gVar2).getValue();
        o.f(value3, "getValue(...)");
        ((WeImageView) value3).setIconColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
        Object value4 = ((oh5.n) gVar).getValue();
        o.f(value4, "getValue(...)");
        int color = getContext().getResources().getColor(R.color.f36062tk);
        SnsMethodCalculate.markStartTimeMs("setTextColor", "com.tencent.mm.plugin.sns.ad.dsl.DSLViewAttributeKt");
        ((TextView) value4).setTextColor(color);
        SnsMethodCalculate.markEndTimeMs("setTextColor", "com.tencent.mm.plugin.sns.ad.dsl.DSLViewAttributeKt");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dvw;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.h(q1.h(q1.h(setImportUIComponents, e7.class), f.class), mg.class);
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.RecommendDeleteContactUI", "onActivityResult() called with: requestCode = " + i16 + ", resultCode = " + i17 + ", data = " + intent, null);
        if (i17 != -1 || i16 != 1 || intent == null || (stringExtra = intent.getStringExtra("Contact_User")) == null) {
            return;
        }
        m2.j("MicroMsg.RecommendDeleteContactUI", "onActivityResult: username:".concat(stringExtra), null);
        K6(b0.c(stringExtra));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        getWindow().setStatusBarColor(getResources().getColor(R.color.aaw));
        setNavigationbarColor(getResources().getColor(R.color.aaw));
        this.A.f391609g = (ArrayList) ((oh5.n) this.f145037w).getValue();
        this.f145031q = (LoadingTipsView) findViewById(R.id.imn);
        R6(false);
        L6();
        ((l) ((k) bv4.n0.c(k.class))).Ia();
        in.n0 n0Var = new in.n0();
        n0Var.b(this.f145034t);
        this.f145035u = n0Var;
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        this.f145036v = n0Var.a(context);
        Object value = ((oh5.n) this.f145022e).getValue();
        o.f(value, "getValue(...)");
        ((ViewGroup) value).addView(this.f145036v);
        ew1.h hVar = ew1.h.f224359a;
        Context context2 = a3.f181960a;
        o.f(context2, "getContext(...)");
        float fA = hVar.a(context2, 14.0f);
        Object value2 = ((oh5.n) this.f145026i).getValue();
        o.f(value2, "getValue(...)");
        ((TextView) value2).setTextSize(1, fA);
        Object value3 = ((oh5.n) this.f145028n).getValue();
        o.f(value3, "getValue(...)");
        ((TextView) value3).setTextSize(1, fA);
        g gVar = this.f145027m;
        Object value4 = ((oh5.n) gVar).getValue();
        o.f(value4, "getValue(...)");
        ((TextView) value4).setText((String) ((oh5.n) this.f145038x).getValue());
        Object value5 = ((oh5.n) gVar).getValue();
        o.f(value5, "getValue(...)");
        oj.p0(((TextView) value5).getPaint());
        Object value6 = ((oh5.n) gVar).getValue();
        o.f(value6, "getValue(...)");
        Context context3 = a3.f181960a;
        o.f(context3, "getContext(...)");
        ((TextView) value6).setTextSize(1, hVar.a(context3, 22.0f));
        Object value7 = ((oh5.n) this.f145024g).getValue();
        o.f(value7, "getValue(...)");
        ((View) value7).setOnClickListener(new fb(this));
        M6().setOnClickListener(new gb(this));
        Object value8 = ((oh5.n) this.f145025h).getValue();
        o.f(value8, "getValue(...)");
        ((View) value8).setOnClickListener(new hb(this));
        kotlinx.coroutines.l.d(m.b(this), null, null, new za(this, null), 3, null);
    }

    public final void showLoading() {
        LoadingTipsView loadingTipsView = this.f145031q;
        if (loadingTipsView != null) {
            String string = getString(R.string.i_b);
            o.f(string, "getString(...)");
            loadingTipsView.d(string);
        }
        LoadingTipsView loadingTipsView2 = this.f145031q;
        if (loadingTipsView2 == null) {
            return;
        }
        loadingTipsView2.setVisibility(0);
    }
}
