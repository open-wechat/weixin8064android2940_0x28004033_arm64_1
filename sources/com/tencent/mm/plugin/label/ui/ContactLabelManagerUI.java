package com.tencent.mm.plugin.label.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.xa;
import ht4.o0;
import ht4.x0;
import ht4.y0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kz2.n;
import nt0.n8;
import nt0.w1;
import o55.r;
import oy1.e;
import oz2.a2;
import oz2.b2;
import oz2.c2;
import oz2.e2;
import oz2.g2;
import oz2.h2;
import oz2.i2;
import oz2.j2;
import oz2.k2;
import oz2.l2;
import oz2.m2;
import oz2.p1;
import oz2.q1;
import oz2.r1;
import oz2.s1;
import oz2.t1;
import oz2.w0;
import oz2.w4;
import oz2.z1;
import r53.i3;
import rg0.j1;
import sz2.t;
import tw4.e1;
import tw4.t4;
import tz2.a;
import tz2.b;
import tz2.c;
import tz2.p;
import tz2.v;
import wq4.xf;
import x90.x;

/* loaded from: classes10.dex */
public class ContactLabelManagerUI extends ContactLabelBaseUI implements u0, View.OnCreateContextMenuListener, t4 {
    public static final /* synthetic */ int Y = 0;
    public v B;
    public r K;
    public TextView L;

    /* renamed from: g, reason: collision with root package name */
    public View f134765g;

    /* renamed from: h, reason: collision with root package name */
    public View f134766h;

    /* renamed from: i, reason: collision with root package name */
    public View f134767i;

    /* renamed from: m, reason: collision with root package name */
    public WeImageView f134768m;

    /* renamed from: n, reason: collision with root package name */
    public View f134769n;

    /* renamed from: o, reason: collision with root package name */
    public View f134770o;

    /* renamed from: p, reason: collision with root package name */
    public View f134771p;

    /* renamed from: q, reason: collision with root package name */
    public Button f134772q;

    /* renamed from: r, reason: collision with root package name */
    public Button f134773r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f134774s;

    /* renamed from: t, reason: collision with root package name */
    public View f134775t;

    /* renamed from: u, reason: collision with root package name */
    public RecyclerView f134776u;

    /* renamed from: v, reason: collision with root package name */
    public c f134777v;

    /* renamed from: x, reason: collision with root package name */
    public View f134779x;

    /* renamed from: z, reason: collision with root package name */
    public String f134781z;

    /* renamed from: f, reason: collision with root package name */
    public m2 f134764f = m2.Normal;

    /* renamed from: w, reason: collision with root package name */
    public boolean f134778w = false;

    /* renamed from: y, reason: collision with root package name */
    public boolean f134780y = false;
    public boolean A = false;
    public ArrayList C = new ArrayList();
    public final ArrayList D = new ArrayList();
    public final HashMap E = new HashMap();
    public final HashMap F = new HashMap();
    public final HashMap G = new HashMap();
    public final HashSet H = new HashSet();
    public boolean I = true;

    /* renamed from: J, reason: collision with root package name */
    public boolean f134763J = false;
    public int M = 0;
    public int N = 0;
    public boolean P = true;
    public int Q = -1;
    public final q3 R = new c2(this);
    public final a S = new e2(this);
    public g0 T = null;
    public final View.OnClickListener U = new g2(this);
    public final o0 V = new h2(this);
    public final x0 W = new i2(this);
    public final MenuItem.OnMenuItemClickListener X = new j2(this);

    public static void M6(ContactLabelManagerUI contactLabelManagerUI, View view, h3 h3Var) throws Resources.NotFoundException {
        contactLabelManagerUI.getClass();
        if (!(view.getTag() instanceof w4) || ((w4) view.getTag()).f323466g == null) {
            return;
        }
        CheckBox checkBox = ((w4) view.getTag()).f323466g;
        if (!contactLabelManagerUI.f134780y && !checkBox.isChecked() && contactLabelManagerUI.B.f368291f.size() >= 50) {
            v vVar = contactLabelManagerUI.B;
            boolean z16 = !vVar.f368302t;
            vVar.f368302t = true;
            if (z16) {
                vVar.notifyDataSetChanged();
            }
            Toast.makeText(contactLabelManagerUI, contactLabelManagerUI.getResources().getString(R.string.g9x), 0).show();
            return;
        }
        v vVar2 = contactLabelManagerUI.B;
        boolean z17 = vVar2.f368302t;
        vVar2.f368302t = false;
        if (z17) {
            vVar2.notifyDataSetChanged();
        }
        checkBox.setChecked(!checkBox.isChecked());
        if (checkBox.isChecked()) {
            contactLabelManagerUI.B.f368291f.add(String.valueOf(h3Var.field_labelID));
        } else {
            contactLabelManagerUI.B.f368291f.remove(String.valueOf(h3Var.field_labelID));
        }
        if (contactLabelManagerUI.f134780y) {
            contactLabelManagerUI.X6();
        }
        contactLabelManagerUI.V6();
    }

    public static void N6(ContactLabelManagerUI contactLabelManagerUI) {
        if (contactLabelManagerUI.f134780y || contactLabelManagerUI.f134778w) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = contactLabelManagerUI.H;
        if (hashSet != null && hashSet.size() > 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
        }
        HashMap mapS6 = contactLabelManagerUI.S6(arrayList, true);
        if (mapS6.size() <= 0) {
            contactLabelManagerUI.B.f368294i = null;
            return;
        }
        p pVar = new p();
        pVar.field_labelName = contactLabelManagerUI.getResources().getString(R.string.g9c);
        pVar.field_labelID = -1000000;
        pVar.field_isTemporary = true;
        Iterator it5 = mapS6.keySet().iterator();
        if (it5.hasNext()) {
            Integer num = (Integer) it5.next();
            pVar.G = num.intValue();
            pVar.F = (List) mapS6.get(num);
        }
        contactLabelManagerUI.B.f368294i = pVar;
    }

    public static void O6(ContactLabelManagerUI contactLabelManagerUI) throws Resources.NotFoundException {
        contactLabelManagerUI.Y6(m2.Normal);
        contactLabelManagerUI.U6(contactLabelManagerUI.C);
        ArrayList arrayList = contactLabelManagerUI.D;
        arrayList.clear();
        arrayList.addAll(contactLabelManagerUI.C);
        HashMap map = contactLabelManagerUI.E;
        map.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h3 h3Var = (h3) it.next();
            if (!h3Var.field_isTemporary) {
                map.put(Integer.valueOf(h3Var.field_labelID), Long.valueOf(h3Var.field_createTime));
            }
        }
        contactLabelManagerUI.B.notifyDataSetChanged();
        v vVar = contactLabelManagerUI.B;
        if (vVar.f368306x) {
            contactLabelManagerUI.f134774s.setEnabled(vVar.getItemCount() > 1);
        } else {
            contactLabelManagerUI.f134774s.setEnabled(vVar.getItemCount() > 0);
        }
        contactLabelManagerUI.f134774s.setTextColor(contactLabelManagerUI.getResources().getColor(contactLabelManagerUI.f134774s.isEnabled() ? R.color.f36141vs : R.color.f35558fb));
        contactLabelManagerUI.V6();
    }

    public static void P6(ContactLabelManagerUI contactLabelManagerUI, ArrayList arrayList, ArrayList arrayList2) {
        contactLabelManagerUI.getClass();
        if (arrayList == null || arrayList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Label.ContactLabelManagerUI", "cpan[doDeleteScene] can not do scene. lable is null", null);
            return;
        }
        contactLabelManagerUI.L6(contactLabelManagerUI.getString(R.string.g8w));
        nz2.c cVar = new nz2.c(x8.c1(arrayList, ","));
        cVar.f315591g = arrayList2;
        n8.e().g(cVar);
    }

    public final void Q6(ArrayList arrayList) {
        i1 i1Var = new i1((Context) this, 1, true);
        i1Var.f198461i = new a2(this);
        i1Var.q(getString(R.string.g9v), 17, is4.a.b(this, 14));
        i1Var.f198469q = new b2(this, arrayList);
        i1Var.u();
    }

    public final void R6() throws Resources.NotFoundException {
        removeAllOptionMenu();
        this.f134778w = false;
        if (this.B.f368297o > 0) {
            n.a(getIntent().getIntExtra("key_label_click_source", 0), 8L, this.B.f368297o, 0L, 0L);
        }
        v vVar = this.B;
        vVar.f368296n = 0;
        vVar.x();
        U6(this.C);
        this.f134777v.I.f368266d = false;
        View view = this.f134766h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "exitEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "exitEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f134769n;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "exitEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "exitEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f134771p;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "exitEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "exitEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        setMMTitle(getString(R.string.g8t));
        setBackBtn(this.X, R.raw.actionbar_icon_dark_back);
        View view4 = this.f134779x;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "exitEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "exitEditLabelMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final HashMap S6(List list, boolean z16) {
        String strS = w1.s();
        if (list != null) {
            if (!list.contains("filehelper")) {
                list.add("filehelper");
            }
            if (!list.contains(strS)) {
                list.add(strS);
            }
        }
        j1.i();
        Cursor cursorU = ((u1) ((i3) j1.s(i3.class))).fa().U(null, "", "@all.contact.without.chatroom.without.openim.without.openimfavour", "", list);
        HashMap map = new HashMap();
        if (cursorU.getCount() == 0) {
            return map;
        }
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (cursorU.moveToPosition(i16)) {
            i16++;
            d3 d3Var = new d3();
            d3Var.convertFrom(cursorU);
            if (!d3.G3(d3Var.h1())) {
                arrayList.add(d3Var.h1());
            }
            if (z16 && arrayList.size() > 10) {
                break;
            }
        }
        if (arrayList.size() > 0) {
            map.put(Integer.valueOf(arrayList.size()), arrayList);
        }
        cursorU.close();
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean T6() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.label.ui.ContactLabelManagerUI.T6():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00c9  */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U6(java.util.ArrayList r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.label.ui.ContactLabelManagerUI.U6(java.util.ArrayList):void");
    }

    public void V6() throws Resources.NotFoundException {
        if (this.f134778w) {
            this.f134773r.setEnabled(this.B.f368291f.size() > 0);
            if (this.B.f368291f.size() > 0) {
                this.L.setVisibility(8);
                this.f134773r.setTextColor(getResources().getColor(R.color.f36120v7));
            } else {
                this.L.setVisibility(8);
                this.f134773r.setTextColor(getResources().getColor(R.color.f35558fb));
            }
            if (this.B.f368291f.size() <= 0) {
                this.f134773r.setText(getResources().getString(R.string.bod));
                return;
            }
            this.f134773r.setText(getResources().getString(R.string.bod) + " (" + this.B.f368291f.size() + ")");
        }
    }

    public final synchronized void W6(boolean z16) {
        q3 q3Var;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(z16);
        sb6.append("");
        if (z16 && (q3Var = this.R) != null) {
            q3Var.sendEmptyMessageDelayed(5002, 400L);
        }
        j1.e().j(new z1(this, z16));
    }

    public final void X6() {
        if (this.A) {
            v vVar = this.B;
            if (vVar == null || vVar.f368291f.size() <= 0) {
                enableOptionMenu(1, false);
            } else {
                enableOptionMenu(1, true);
            }
            updateOptionMenuText(1, getString(R.string.f46473ww) + "(" + this.B.f368291f.size() + ")");
        }
    }

    public final void Y6(m2 m2Var) {
        this.f134764f = m2Var;
        int iOrdinal = m2Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Label.ContactLabelManagerUI", "unkonw mode:%s", this.f134764f + "");
                return;
            }
            View view = this.f134765g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f134775t;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f134769n;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view4 = this.f134765g;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f134775t;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f134780y) {
            View view6 = this.f134769n;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view7 = this.f134769n;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(0);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelManagerUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        return R.id.hsa;
    }

    @Override // com.tencent.mm.plugin.label.ui.ContactLabelBaseUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a2g;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f134780y = getIntent().getBooleanExtra("select_label", false);
        this.f134781z = getIntent().getStringExtra("privacy_source_type");
        this.A = getIntent().getBooleanExtra("intent_status_from_privacy_setting", false);
        setMMTitle(getString(R.string.g8t));
        setBackBtn(this.X, R.raw.actionbar_icon_dark_back);
        this.B = new v(this);
        this.f134765g = findViewById(R.id.hsc);
        this.f134775t = findViewById(R.id.f41898hs4);
        this.f134776u = (RecyclerView) findViewById(R.id.hsa);
        this.f134776u.setLayoutManager(new LinearLayoutManager(this));
        this.f134776u.setHasFixedSize(true);
        c cVar = new c(new b(this.S));
        this.f134777v = cVar;
        cVar.h(this.f134776u);
        c cVar2 = this.f134777v;
        cVar2.I.f368266d = false;
        this.B.f368295m = cVar2;
        this.f134769n = findViewById(R.id.jiq);
        this.f134771p = findViewById(R.id.f40748d61);
        this.f134772q = (Button) findViewById(R.id.f42359js4);
        this.f134773r = (Button) findViewById(R.id.ctd);
        this.f134766h = findViewById(R.id.auk);
        TextView textView = (TextView) findViewById(R.id.k9k);
        View.OnClickListener onClickListener = this.U;
        textView.setOnClickListener(onClickListener);
        this.f134774s = (TextView) findViewById(R.id.d5y);
        this.L = (TextView) findViewById(R.id.f41683gx0);
        this.f134772q.setOnClickListener(new k2(this));
        this.f134773r.setOnClickListener(new l2(this));
        this.f134774s.setOnClickListener(new p1(this));
        this.K = new r(this);
        v vVar = this.B;
        vVar.f368304v = new q1(this);
        this.f134776u.setAdapter(vVar);
        boolean z16 = this.A;
        if (z16 && this.f134780y) {
            this.B.f368296n = 2;
        }
        v vVar2 = this.B;
        vVar2.f368300r = this.G;
        vVar2.A = new r1(this);
        if (z16 && this.f134780y) {
            addTextOptionMenu(1, getString(R.string.f46473ww), new s1(this), null, xa.GREEN);
            X6();
        }
        View view = this.f134769n;
        int i16 = !this.f134780y ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById = findViewById(R.id.k9l);
        this.f134767i = viewFindViewById;
        viewFindViewById.setOnClickListener(onClickListener);
        WeImageView weImageView = (WeImageView) findViewById(R.id.k9m);
        this.f134768m = weImageView;
        weImageView.setImageDrawable(gk.e(this, R.raw.icons_outlined_add, is4.a.d(this, R.color.f35365a5)));
        this.f134768m.setIconColor(getResources().getColor(R.color.f35365a5));
        this.f134773r.setEnabled(false);
        n.a(getIntent().getIntExtra("key_label_click_source", 0), 1L, 0L, 0L, 0L);
        this.B.f368308z = !this.f134780y;
        View viewFindViewById2 = findViewById(R.id.hsq);
        this.f134779x = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new t1(this));
        }
        View viewFindViewById3 = findViewById(R.id.i3c);
        this.f134770o = viewFindViewById3;
        if (this.f134780y && (viewFindViewById3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f134770o.getLayoutParams();
            marginLayoutParams.bottomMargin = 0;
            this.f134770o.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "dz[onActivityResult] requestCode:%d resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 != -1) {
            return;
        }
        if (i16 != 7001) {
            if (i16 == 8001) {
                String stringExtra = intent.getStringExtra("contact_choose_label_list");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "dz[onActivityResult] %s", stringExtra + "");
                if (!x8.K0(stringExtra)) {
                    try {
                        for (String str : x8.O1(stringExtra, ",")) {
                            if (!x8.K0(str) && !this.B.f368291f.contains(str)) {
                                this.B.f368291f.add(str);
                            }
                        }
                        n.a(getIntent().getIntExtra("key_label_click_source", 0), 11L, r0.size(), 0L, 0L);
                        this.B.notifyDataSetChanged();
                        V6();
                    } catch (Exception unused) {
                    }
                }
            }
        } else if (this.f134780y && this.A) {
            String stringExtra2 = intent.getStringExtra("Select_Contact");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "dz[onActivityResult] %s", stringExtra2 + "");
            Intent intent2 = new Intent();
            intent2.putExtra("Select_Contact", stringExtra2);
            setResult(-1, intent2);
            finish();
        } else {
            String stringExtra3 = intent.getStringExtra("Select_Contact");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "dz[onActivityResult] %s", stringExtra3 + "");
            if (!x8.K0(stringExtra3)) {
                Intent intent3 = new Intent(intent);
                intent3.putExtra("label_source", "label_source_Address");
                intent3.putExtra("last_page_source_type", 1);
                if (((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_enable_new_contact_label_ui, 1) == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "startActivity ContactEditLabel ", null);
                    intent3.setClass(this, ContactEditLabel.class);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "startActivity ContactLabelEditUI ", null);
                    intent3.setClass(this, ContactLabelEditUI.class);
                }
                intent3.putExtra("Select_Contact", stringExtra3);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent3);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        j1.e().j(new oz2.u1(this));
        kz2.r.aa().add(this.V);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16097, 2, 0, 2);
        ((kq1.a) ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Ld(this, qq1.c.ContactLabelManagerUI)).sd(this, qq1.a.Tags);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        h3 h3VarV;
        int i16 = ((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position;
        v vVar = this.B;
        if (vVar != null && i16 >= 0 && (h3VarV = vVar.v(i16)) != null) {
            x xVar = (x) n0.c(x.class);
            Context context = view.getContext();
            String str = h3VarV.field_labelName;
            ((w90.e) xVar).getClass();
            contextMenu.setHeaderTitle(a0.i(context, str));
            contextMenu.add(0, 0, 0, getString(R.string.f46338t0));
        }
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        kz2.r.aa().remove(this.V);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) throws Resources.NotFoundException {
        if (i16 != 4 || keyEvent.getAction() != 0 || !this.f134778w) {
            return super.onKeyDown(i16, keyEvent);
        }
        T6();
        return true;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int i17 = ((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position;
        v vVar = this.B;
        if (vVar == null || i17 < 0) {
            return;
        }
        h3 h3VarV = vVar.v(i17);
        if (i16 != 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(h3VarV);
        Q6(arrayList);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        n8.e().s(636, this);
        n8.e().s(5882, this);
        ((y0) n8.b().r()).e(this.W);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        n8.e().a(636, this);
        n8.e().a(5882, this);
        ((y0) n8.b().r()).a(this.W);
        if (this.P) {
            W6(true);
        } else {
            this.P = true;
        }
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int iIntValue;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "cpan[onSceneEnd]errType:%d errCode:%d errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        int type = n1Var.getType();
        if (type != 636) {
            if (type != 5882) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Label.ContactLabelManagerUI", "unknow type.", null);
                return;
            }
            if (i16 != 0 || i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Label.ContactLabelManagerUI", "[onSceneEnd] sort fail.", null);
                return;
            } else if (((xf) ((nz2.b) n1Var).f315585d.f66621b.f66604a).f414250d == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "[onSceneEnd] sort success is this type.", null);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "[onSceneEnd] sort success no this type.", null);
                return;
            }
        }
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Label.ContactLabelManagerUI", "cpan[onSceneEnd] delete fail.", null);
            hideLoading();
            e1.s(this, getString(R.string.f47006bo5), "", new w0(this));
            return;
        }
        ArrayList arrayList = ((nz2.c) n1Var).f315591g;
        if (!kz2.r.aa().S0(arrayList)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Label.ContactLabelManagerUI", "cpan[doDeleteContactLabel] fail.", null);
            hideLoading();
            e1.s(this, getString(R.string.f47006bo5), "", new w0(this));
            return;
        }
        hideLoading();
        W6(false);
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        if (this.B != null) {
            Iterator it = arrayList.iterator();
            iIntValue = 0;
            while (it.hasNext()) {
                iIntValue += ((Integer) this.B.f368300r.get(Integer.valueOf(((h3) it.next()).field_labelID))).intValue();
            }
        } else {
            iIntValue = 0;
        }
        n.a(getIntent().getIntExtra("key_label_click_source", 0), this.Q == 2 ? 7L : 12L, arrayList.size(), 0L, iIntValue);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(t.class);
    }
}
