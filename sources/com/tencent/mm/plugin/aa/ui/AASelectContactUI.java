package com.tencent.mm.plugin.aa.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.xa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import tw4.u7;

/* loaded from: classes7.dex */
public class AASelectContactUI extends MMBaseSelectContactUI {
    public static final /* synthetic */ int W = 0;
    public int D;
    public String E;
    public String F;
    public ArrayList G;
    public ArrayList H;
    public HashSet I;

    /* renamed from: J */
    public HashSet f68290J;
    public long K;
    public CheckBox L;
    public View M;
    public List N;
    public List P;
    public int Q;
    public int R;
    public int S;
    public ArrayList T = new ArrayList();
    public ArrayList U = new ArrayList();
    public HashMap V = new HashMap();

    public static List n7(AASelectContactUI aASelectContactUI) {
        aASelectContactUI.getClass();
        LinkedList linkedList = new LinkedList();
        Iterator it = aASelectContactUI.p7(aASelectContactUI.q7()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (aASelectContactUI.f68290J.contains(str)) {
                linkedList.add(str);
            }
        }
        return linkedList;
    }

    public static void o7(AASelectContactUI aASelectContactUI, List list) {
        HashSet hashSet = aASelectContactUI.f68290J;
        if (hashSet != null) {
            hashSet.clear();
        } else {
            aASelectContactUI.f68290J = new HashSet();
        }
        aASelectContactUI.f68290J.addAll(list);
        aASelectContactUI.L.setChecked(true);
        aASelectContactUI.S6().notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 == 1) {
            this.f68290J.remove(str);
            S6().notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public String P5(com.tencent.mm.ui.contact.item.d dVar) {
        if (!r7() || dVar.f193927r == null || this.V.size() <= 0) {
            return null;
        }
        return iz0.o.j(60, (String) this.V.get(dVar.f193927r));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.z4 Q6() {
        ArrayList arrayList;
        if (this.D == 6) {
            return new t1(this, this.H);
        }
        String str = this.E;
        ArrayList arrayListQ7 = q7();
        if (r7()) {
            arrayList = new ArrayList();
            arrayList.addAll(this.U);
        } else {
            arrayList = new ArrayList();
        }
        return new u1(this, str, arrayListQ7, arrayList, s7());
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.n4 R6() {
        ArrayList arrayList;
        if (this.D == 6) {
            return new v1(this, this.H);
        }
        String str = this.E;
        ArrayList arrayListQ7 = q7();
        if (r7()) {
            arrayList = new ArrayList();
            arrayList.addAll(this.U);
        } else {
            arrayList = new ArrayList();
        }
        return new w1(this, str, arrayListQ7, arrayList, s7());
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return this.F;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        boolean z16;
        com.tencent.mm.ui.contact.o4 o4VarS6 = S6();
        com.tencent.mm.ui.contact.item.d item = o4VarS6.getItem(i16 - this.f193522e.getHeaderViewsCount());
        if (item == null || (str = item.f193927r) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AASelectContactUI", "ClickUser=%s", str);
        String str2 = item.f193927r;
        if (com.tencent.mm.storage.d3.d4(str2)) {
            z16 = true;
        } else {
            if (r7() && s7() && str2.equals(nt0.w1.s())) {
                u7.g(getContext(), getContext().getString(R.string.iep));
            } else if (!r7() || iz0.o.o(this.E, str2)) {
                z16 = false;
            } else {
                u7.g(getContext(), getContext().getString(R.string.ier));
            }
            z16 = true;
        }
        if (z16) {
            return;
        }
        if (str2.equals(nt0.w1.s())) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 2, 4);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 2, 5);
        }
        P6();
        if (this.f68290J.contains(str2)) {
            this.f68290J.remove(str2);
        } else {
            this.f68290J.add(str2);
        }
        if (this.f68290J.size() == (this.D == 6 ? this.H.size() : !nt0.b2.P(this.E) ? p7(q7()).size() : ((ArrayList) this.N).size())) {
            this.L.setChecked(true);
        } else {
            this.L.setChecked(false);
        }
        o4VarS6.notifyDataSetChanged();
        t7();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.D = getIntent().getIntExtra("enter_scene", 1);
        this.H = getIntent().getStringArrayListExtra("third_party_usernamelist");
        this.F = getIntent().getStringExtra("titile");
        this.K = getIntent().getLongExtra("max_select_num", 20L);
        getIntent().getIntExtra("select_type", 1);
        this.E = getIntent().getStringExtra("chatroomName");
        this.Q = getIntent().getIntExtra("enter_mode", 2);
        this.R = getIntent().getIntExtra("enter_sub_mode", 4);
        this.S = getIntent().getIntExtra("group_solitatire_flag", 0);
        if (r7()) {
            this.T = getIntent().getStringArrayListExtra("group_solitatire_username_list");
            this.U = getIntent().getStringArrayListExtra("group_solitatire_desc_list");
            this.V = new HashMap();
            ArrayList arrayList = this.U;
            if (arrayList != null && arrayList.size() > 0 && this.U.size() == this.T.size()) {
                for (int i16 = 0; i16 <= this.T.size() - 1; i16++) {
                    this.V.put((String) this.T.get(i16), (String) this.U.get(i16));
                }
            }
        }
        if (!com.tencent.mm.storage.d3.E4(this.E)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AASelectContactUI", "is single chat", null);
        }
        this.f68290J = new HashSet();
        this.I = new HashSet();
        this.G = new ArrayList();
        this.P = new ArrayList();
        this.N = new ArrayList();
        if (nt0.b2.P(this.E)) {
            ArrayList arrayListQ7 = q7();
            if (arrayListQ7.size() > 0) {
                Iterator it = arrayListQ7.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (com.tencent.mm.storage.d3.d4(str)) {
                        ((ArrayList) this.P).add(str);
                    } else {
                        ((ArrayList) this.N).add(str);
                    }
                }
            }
        }
        String stringExtra = getIntent().getStringExtra("always_select_contact");
        if (!x8.K0(stringExtra)) {
            this.I.addAll(Arrays.asList(stringExtra.split(",")));
        }
        String stringExtra2 = getIntent().getStringExtra("already_select_contact");
        if (!x8.K0(stringExtra2)) {
            ArrayList arrayListP1 = x8.P1(stringExtra2.split(","));
            if (r7()) {
                this.f68290J.addAll(p7(arrayListP1));
            } else {
                this.f68290J.addAll(arrayListP1);
            }
            t7();
        }
        this.G.addAll(this.f68290J);
        this.L = (CheckBox) findViewById(R.id.oen);
        View viewFindViewById = findViewById(R.id.oeo);
        this.M = viewFindViewById;
        viewFindViewById.setOnClickListener(new m1(this));
        int size = this.D == 6 ? this.H.size() : !nt0.b2.P(this.E) ? p7(q7()).size() : ((ArrayList) this.N).size();
        if (this.f68290J.size() == 0 || this.f68290J.size() != size) {
            this.L.setChecked(false);
        } else {
            this.L.setChecked(true);
        }
        this.L.setOnCheckedChangeListener(new n1(this));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ab;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        addTextOptionMenu(1, getString(R.string.x1), new o1(this), null, xa.GREEN);
        t7();
        this.f193526i.setOnContactDeselectListener(this);
        setBackBtn(new r1(this));
        if (nt0.b2.P(this.E)) {
            View viewInflate = ad.b(getContext()).inflate(R.layout.ae, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.b_);
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.height = -2;
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.setMinimumHeight(is4.a.b(getContext(), 44));
            linearLayout.setPadding(is4.a.b(getContext(), 16), is4.a.b(getContext(), 15), 0, is4.a.b(getContext(), 8));
            View viewFindViewById = viewInflate.findViewById(R.id.ba);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/AASelectContactUI", "addOpenIMTipsHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/aa/ui/AASelectContactUI", "addOpenIMTipsHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f193522e.addHeaderView(viewInflate, null, false);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean m5(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.I.contains(str);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("always_select_contact");
        if (!x8.K0(stringExtra)) {
            this.I.addAll(x8.P1(stringExtra.split(",")));
        }
        getContentView().post(new s1(this));
    }

    public ArrayList p7(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (r7()) {
            arrayList2.addAll(iz0.o.k(arrayList, this.E, s7(), true));
        } else {
            arrayList2.addAll(q7());
        }
        return arrayList2;
    }

    public final ArrayList q7() {
        ArrayList arrayList = new ArrayList();
        if (r7()) {
            arrayList.addAll(this.T);
        } else {
            arrayList.addAll(iz0.o.i(this.E));
        }
        return arrayList;
    }

    public final boolean r7() {
        return this.S == 1;
    }

    public final boolean s7() {
        return r7() && this.Q == 3 && this.R == 4;
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(iz0.b.class);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.f68290J.contains(str);
    }

    public final void t7() {
        if (this.f68290J.size() > 0) {
            enableOptionMenu(1, true);
            updateOptionMenuText(1, getString(R.string.z, Integer.valueOf(this.f68290J.size())));
        } else {
            enableOptionMenu(1, false);
            updateOptionMenuText(1, getString(R.string.x1));
        }
        if (this.f68290J.size() == 1 && this.f68290J.contains(nt0.w1.s())) {
            enableOptionMenu(1, false);
        } else if (this.f68290J.size() == 0) {
            enableOptionMenu(1, false);
        } else {
            enableOptionMenu(1, true);
        }
    }
}
