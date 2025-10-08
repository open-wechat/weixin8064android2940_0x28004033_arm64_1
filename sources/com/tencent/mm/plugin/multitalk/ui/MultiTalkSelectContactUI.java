package com.tencent.mm.plugin.multitalk.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MultiTalkActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.n4;
import com.tencent.mm.ui.contact.o4;
import com.tencent.mm.ui.contact.z4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import ji1.h0;
import k83.f1;
import k83.p3;
import k83.q5;
import nt0.w1;
import tw4.e1;

@tw4.a(3)
/* loaded from: classes7.dex */
public class MultiTalkSelectContactUI extends MMBaseSelectContactUI {
    public String D;
    public HashSet F;
    public HashSet G;
    public ArrayList H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public p3 f141441J;
    public RecyclerView K;
    public FrameLayout L;
    public f1 N;
    public boolean E = true;
    public boolean M = false;
    public final View.OnClickListener P = new v(this);
    public final IListener Q = new IListener<MultiTalkActionEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.multitalk.ui.MultiTalkSelectContactUI.3
        {
            this.__eventId = 1177822575;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            MultiTalkActionEvent multiTalkActionEvent = (MultiTalkActionEvent) iEvent;
            if (!(multiTalkActionEvent instanceof MultiTalkActionEvent) || multiTalkActionEvent.f51849g.f212324a != 0) {
                return false;
            }
            MultiTalkSelectContactUI.this.finish();
            return false;
        }
    };

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        return new w(this, this.D);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return new x(this, this.D);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return getIntent().getStringExtra("titile");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        String str2;
        String str3;
        String string;
        String string2;
        o4 o4VarS6 = S6();
        com.tencent.mm.ui.contact.item.d item = o4VarS6.getItem(i16 - this.f193522e.getHeaderViewsCount());
        if (item == null || (str = item.f193927r) == null) {
            return;
        }
        m2.j("MicroMsg.multitalk.MultiTalkSelectContactUI", "ClickUser=%s", str);
        String str4 = item.f193927r;
        if (w1.s().equals(str4)) {
            return;
        }
        P6();
        if (this.F.contains(str4)) {
            return;
        }
        boolean zContains = this.G.contains(str4);
        View.OnClickListener onClickListener = this.P;
        if (zContains) {
            if (this.I) {
                this.f141441J.b(str4);
            }
            this.G.remove(str4);
            int iIndexOf = this.H.indexOf(str4);
            this.H.remove(str4);
            q5 q5Var = (q5) this.K.getAdapter();
            ArrayList userNameList = this.H;
            q5Var.getClass();
            kotlin.jvm.internal.o.g(userNameList, "userNameList");
            kotlin.jvm.internal.o.g(onClickListener, "onClickListener");
            ArrayList arrayList = q5Var.f287591e;
            arrayList.clear();
            arrayList.add(w1.s());
            int size = userNameList.size();
            for (int i17 = 0; i17 < size; i17++) {
                Object obj = userNameList.get(i17);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                if (!q5Var.v((String) obj) && !kotlin.jvm.internal.o.b(userNameList.get(i17), w1.s())) {
                    arrayList.add(userNameList.get(i17));
                }
            }
            q5Var.f287592f = onClickListener;
            int size2 = arrayList.size();
            int i18 = q5Var.f287593g;
            if (size2 < 5) {
                for (int i19 = 0; i19 < 5; i19++) {
                    q5Var.notifyItemChanged(i19 + i18);
                }
            }
            q5Var.notifyItemRemoved(iIndexOf + i18);
            this.L.setContentDescription(((q5) this.K.getAdapter()).w().toString());
        } else {
            if (this.F.size() + this.G.size() == r83.j.e()) {
                this.M = true;
                if (!r83.c.k()) {
                    co.a.makeText(this, a3.f181960a.getString(R.string.h2v, Integer.valueOf(r83.j.e())), 0).show();
                    return;
                }
                if (!x8.K0(r83.c.d()) && !x8.K0(r83.c.e())) {
                    string = r83.c.d();
                    string2 = r83.c.e();
                } else if (r83.c.l()) {
                    string = getString(R.string.h2g);
                    string2 = getString(R.string.f48400h20);
                } else {
                    if (!r83.c.n()) {
                        str2 = "";
                        str3 = str2;
                        if (!x8.K0(str2) || x8.K0(str3)) {
                            m2.e("MicroMsg.MeetingLinkHelper", "cannot get dialog wording, ignore", null);
                            return;
                        } else {
                            e1.A(this, str2, "", str3, getString(R.string.f46319sg), new r83.a(this), new r83.b(), R.color.f35365a5);
                            r83.d.c(r83.c.i(), 0, 1, 0, 0, 0, 0, 0, 0, "", 0);
                            return;
                        }
                    }
                    string = getString(R.string.h2h);
                    string2 = getString(R.string.f48401h21);
                }
                str3 = string2;
                str2 = string;
                if (x8.K0(str2)) {
                }
                m2.e("MicroMsg.MeetingLinkHelper", "cannot get dialog wording, ignore", null);
                return;
            }
            if (this.I) {
                this.f141441J.a(str4);
            }
            this.G.add(str4);
            this.H.add(str4);
            q5 q5Var2 = (q5) this.K.getAdapter();
            ArrayList userNameList2 = this.H;
            q5Var2.getClass();
            kotlin.jvm.internal.o.g(userNameList2, "userNameList");
            kotlin.jvm.internal.o.g(onClickListener, "onClickListener");
            ArrayList arrayList2 = q5Var2.f287591e;
            arrayList2.clear();
            arrayList2.add(w1.s());
            int size3 = userNameList2.size();
            for (int i26 = 0; i26 < size3; i26++) {
                Object obj2 = userNameList2.get(i26);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                if (!q5Var2.v((String) obj2) && !kotlin.jvm.internal.o.b(userNameList2.get(i26), w1.s())) {
                    arrayList2.add(userNameList2.get(i26));
                }
            }
            q5Var2.f287592f = onClickListener;
            if (arrayList2.size() < 5) {
                for (int i27 = 0; i27 < 5; i27++) {
                    q5Var2.notifyItemChanged(q5Var2.f287593g + i27);
                }
            }
            q5Var2.notifyItemInserted(q5Var2.getItemCount());
            this.L.setContentDescription(((q5) this.K.getAdapter()).w().toString());
        }
        RecyclerView recyclerView = this.K;
        int itemCount = recyclerView.getAdapter().getItemCount() - 1;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList3.add(Integer.valueOf(itemCount));
        Collections.reverse(arrayList3);
        ie0.a.d(recyclerView, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/MultiTalkSelectContactUI", "handleItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/multitalk/ui/MultiTalkSelectContactUI", "handleItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "scrollToPosition", "(I)V");
        o4VarS6.notifyDataSetChanged();
        n7();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.I = getIntent().getBooleanExtra("key_need_gallery", false);
        String stringExtra = getIntent().getStringExtra("chatroomName");
        this.D = stringExtra;
        if (!d3.E4(stringExtra)) {
            finish();
        }
        this.G = new HashSet();
        this.F = new HashSet();
        this.H = new ArrayList();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void g7() {
        super.g7();
        hideVKB();
        if (this.E) {
            h0.b();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c3x;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0137  */
    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ui.MultiTalkSelectContactUI.initView():void");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean m5(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.F.contains(str);
    }

    public final void n7() {
        if (this.G.size() > 0) {
            updateOptionMenuText(1, getString(R.string.h2l, Integer.valueOf(this.F.size() + this.G.size())));
            enableOptionMenu(1, true);
        } else {
            updateOptionMenuText(1, getString(R.string.h2m));
            enableOptionMenu(1, false);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ViewTreeObserver.OnDrawListener onDrawListener;
        f1 f1Var = this.N;
        View view = f1Var.f287378c;
        if (view != null && (onDrawListener = f1Var.f287383h) != null) {
            view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
            f1Var.f287376a = null;
        }
        this.Q.dead();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        h0.a(true, false, true);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        String stringExtra = getIntent().getStringExtra("always_select_contact");
        if (!x8.K0(stringExtra)) {
            this.F.addAll(x8.P1(stringExtra.split(",")));
        }
        this.F.add(w1.s());
        this.H.addAll(this.F);
        if (this.I) {
            this.f141441J.a(w1.s());
        }
        this.K = (RecyclerView) findViewById(R.id.n0b);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.Q(0);
        this.K.setLayoutManager(linearLayoutManager);
        this.K.setAdapter(new q5(this));
        ((q5) this.K.getAdapter()).y(this.H, this.P);
        this.Q.alive();
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.n0c);
        this.L = frameLayout;
        frameLayout.setContentDescription(((q5) this.K.getAdapter()).w().toString());
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(q73.e.class);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.G.contains(str);
    }
}
