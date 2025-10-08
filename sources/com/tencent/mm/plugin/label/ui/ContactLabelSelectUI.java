package com.tencent.mm.plugin.label.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMTagPanelScrollView;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.i1;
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
import kz2.n;
import nt0.n8;
import o55.r;
import oy1.e;
import oz2.c3;
import oz2.d3;
import oz2.e3;
import oz2.g3;
import oz2.h3;
import oz2.j3;
import oz2.k3;
import oz2.l3;
import oz2.m3;
import oz2.n3;
import oz2.o3;
import oz2.p3;
import oz2.t2;
import oz2.u2;
import oz2.v2;
import oz2.w0;
import oz2.w2;
import oz2.x2;
import oz2.y2;
import oz2.z2;
import rg0.j1;
import s65.x;
import tw4.e1;
import tw4.t4;
import tz2.a;
import tz2.b;
import tz2.c;
import tz2.v;
import wq4.xf;

/* loaded from: classes10.dex */
public class ContactLabelSelectUI extends ContactLabelBaseUI implements u0, View.OnCreateContextMenuListener, t4 {
    public static final /* synthetic */ int Y = 0;
    public String A;
    public v C;
    public final HashMap G;
    public final HashMap H;
    public final HashMap I;

    /* renamed from: J, reason: collision with root package name */
    public final HashSet f134790J;
    public final HashSet K;
    public boolean L;
    public boolean M;
    public r N;
    public int P;
    public int Q;
    public boolean R;
    public int S;
    public final q3 T;
    public final a U;
    public g0 V;
    public final o0 W;
    public final x0 X;

    /* renamed from: m, reason: collision with root package name */
    public View f134795m;

    /* renamed from: n, reason: collision with root package name */
    public View f134796n;

    /* renamed from: o, reason: collision with root package name */
    public View f134797o;

    /* renamed from: p, reason: collision with root package name */
    public Button f134798p;

    /* renamed from: q, reason: collision with root package name */
    public Button f134799q;

    /* renamed from: r, reason: collision with root package name */
    public View f134800r;

    /* renamed from: s, reason: collision with root package name */
    public RecyclerView f134801s;

    /* renamed from: t, reason: collision with root package name */
    public c f134802t;

    /* renamed from: u, reason: collision with root package name */
    public View f134803u;

    /* renamed from: v, reason: collision with root package name */
    public View f134804v;

    /* renamed from: w, reason: collision with root package name */
    public MMTagPanelScrollView f134805w;

    /* renamed from: x, reason: collision with root package name */
    public MMLabelPanel f134806x;

    /* renamed from: f, reason: collision with root package name */
    public final int f134791f = R.string.f46323sk;

    /* renamed from: g, reason: collision with root package name */
    public final int f134792g = R.string.g9p;

    /* renamed from: h, reason: collision with root package name */
    public int f134793h = 0;

    /* renamed from: i, reason: collision with root package name */
    public p3 f134794i = p3.Normal;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f134807y = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f134808z = false;
    public boolean B = false;
    public ArrayList D = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final HashMap F = new HashMap();

    public ContactLabelSelectUI() {
        new HashMap();
        this.G = new HashMap();
        this.H = new HashMap();
        this.I = new HashMap();
        this.f134790J = new HashSet();
        this.K = new HashSet();
        this.L = true;
        this.M = false;
        this.P = 0;
        this.Q = 0;
        this.R = true;
        this.S = -1;
        this.T = new e3(this);
        this.U = new h3(this);
        this.V = null;
        this.W = new j3(this);
        this.X = new k3(this);
        new l3(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void M6(com.tencent.mm.plugin.label.ui.ContactLabelSelectUI r5, java.lang.String r6, boolean r7) throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            r5.getClass()
            java.lang.Object[] r0 = new java.lang.Object[]{r6}
            java.lang.String r1 = "MicroMsg.Label.ContactLabelSelectUI"
            java.lang.String r2 = "unselectLabel: id = %s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r0 != 0) goto Lc7
            tz2.v r0 = r5.C
            java.util.ArrayList r0 = r0.f368291f
            boolean r0 = r0.contains(r6)
            if (r0 == 0) goto Lc7
            tz2.v r0 = r5.C
            java.util.ArrayList r0 = r0.f368291f
            r0.remove(r6)
            java.util.HashSet r0 = r5.K
            r0.remove(r6)
            if (r7 == 0) goto L8f
            tz2.v r7 = r5.C
            int r0 = java.lang.Integer.parseInt(r6)
            java.util.ArrayList r2 = r7.f368290e
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.L0(r2)
            if (r2 != 0) goto L54
            r2 = 0
        L3c:
            java.util.ArrayList r3 = r7.f368290e
            int r3 = r3.size()
            if (r2 >= r3) goto L54
            java.util.ArrayList r3 = r7.f368290e
            java.lang.Object r3 = r3.get(r2)
            com.tencent.mm.storage.h3 r3 = (com.tencent.mm.storage.h3) r3
            int r3 = r3.field_labelID
            if (r3 != r0) goto L51
            goto L55
        L51:
            int r2 = r2 + 1
            goto L3c
        L54:
            r2 = -1
        L55:
            java.util.ArrayList r3 = r7.f368290e
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.L0(r3)
            java.lang.String r4 = "MicroMsg.LabelAdapter"
            if (r3 != 0) goto L7e
            if (r2 < 0) goto L7e
            java.util.ArrayList r3 = r7.f368290e
            int r3 = r3.size()
            if (r2 >= r3) goto L7e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r3}
            java.lang.String r3 = "notifyTargetItemByLabelId: labelId:%d, pos:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r0)
            r7.notifyItemChanged(r2)
            goto L8f
        L7e:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r0}
            java.lang.String r0 = "notifyTargetItemByLabelId: failed, labelId:%d, pos:%d"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r7)
        L8f:
            java.util.HashMap r7 = r5.H
            java.lang.Object r7 = r7.get(r6)
            java.lang.String r7 = (java.lang.String) r7
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r0 == 0) goto Lc2
            java.lang.String r7 = "unselectLabel failed, get name cache failed, try read db, labelId:%s"
            java.lang.Object[] r0 = new java.lang.Object[]{r6}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r7, r0)
            java.lang.String r7 = r5.R6(r6)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r0 == 0) goto Lbc
            java.lang.String r7 = "unselectLabel failed again, read name failed, labelId:%s"
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r7, r6)
            goto Lc7
        Lbc:
            com.tencent.mm.plugin.label.ui.widget.MMLabelPanel r6 = r5.f134806x
            r6.p(r7)
            goto Lc7
        Lc2:
            com.tencent.mm.plugin.label.ui.widget.MMLabelPanel r6 = r5.f134806x
            r6.p(r7)
        Lc7:
            tz2.v r6 = r5.C
            java.util.ArrayList r6 = r6.f368291f
            int r6 = r6.size()
            r5.P6(r6)
            tz2.v r6 = r5.C
            java.util.ArrayList r6 = r6.f368291f
            int r6 = r6.size()
            r5.Y6(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.label.ui.ContactLabelSelectUI.M6(com.tencent.mm.plugin.label.ui.ContactLabelSelectUI, java.lang.String, boolean):void");
    }

    public static void N6(ContactLabelSelectUI contactLabelSelectUI) throws Resources.NotFoundException {
        int i16;
        HashMap map;
        contactLabelSelectUI.getClass();
        m2.j("MicroMsg.Label.ContactLabelSelectUI", "freshAdapter: ", null);
        contactLabelSelectUI.X6(p3.Normal);
        contactLabelSelectUI.U6(contactLabelSelectUI.D);
        ArrayList arrayList = contactLabelSelectUI.E;
        arrayList.clear();
        arrayList.addAll(contactLabelSelectUI.D);
        HashMap map2 = contactLabelSelectUI.F;
        map2.clear();
        Iterator it = contactLabelSelectUI.C.f368291f.iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            Iterator it5 = contactLabelSelectUI.D.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                com.tencent.mm.storage.h3 h3Var = (com.tencent.mm.storage.h3) it5.next();
                if (str.equals(h3Var.field_labelID + "") && (map = contactLabelSelectUI.G) != null && map.containsKey(Integer.valueOf(h3Var.field_labelID)) && ((Integer) map.get(Integer.valueOf(h3Var.field_labelID))).intValue() > 0) {
                    i16 = 1;
                    break;
                }
            }
            if (i16 == 0) {
                it.remove();
                m2.e("MicroMsg.Label.ContactLabelSelectUI", "can not found lable id:%s", str);
            }
        }
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            com.tencent.mm.storage.h3 h3Var2 = (com.tencent.mm.storage.h3) it6.next();
            if (!h3Var2.field_isTemporary) {
                map2.put(Integer.valueOf(h3Var2.field_labelID), Long.valueOf(h3Var2.field_createTime));
            }
        }
        contactLabelSelectUI.C.notifyDataSetChanged();
        ArrayList arrayList2 = contactLabelSelectUI.C.f368291f;
        if (x8.L0(arrayList2)) {
            m2.e("MicroMsg.Label.ContactLabelSelectUI", "updateLabelPanelBySelectedIdList: failed idList nil", null);
            contactLabelSelectUI.P6(0);
        } else {
            m2.j("MicroMsg.Label.ContactLabelSelectUI", "updateLabelPanelBySelectedIdList: size:%d", Integer.valueOf(arrayList2.size()));
            ArrayList arrayList3 = new ArrayList();
            while (i16 < arrayList2.size()) {
                String str2 = (String) arrayList2.get(i16);
                String str3 = (String) contactLabelSelectUI.H.get(str2);
                if (x8.K0(str3)) {
                    m2.e("MicroMsg.Label.ContactLabelSelectUI", "updateLabelPanelWithSelectIdList: get name failed, labelId:%s", str2);
                } else {
                    arrayList3.add(str3);
                }
                i16++;
            }
            contactLabelSelectUI.f134806x.r(arrayList3, arrayList3);
            contactLabelSelectUI.P6(contactLabelSelectUI.C.f368291f.size());
        }
        contactLabelSelectUI.Y6(contactLabelSelectUI.C.f368291f.size());
        contactLabelSelectUI.V6();
    }

    public static void O6(ContactLabelSelectUI contactLabelSelectUI, ArrayList arrayList, ArrayList arrayList2) {
        contactLabelSelectUI.getClass();
        if (arrayList == null || arrayList.isEmpty()) {
            m2.s("MicroMsg.Label.ContactLabelSelectUI", "cpan[doDeleteScene] can not do scene. lable is null", null);
            return;
        }
        contactLabelSelectUI.L6(contactLabelSelectUI.getString(R.string.g8w));
        nz2.c cVar = new nz2.c(x8.c1(arrayList, ","));
        cVar.f315591g = arrayList2;
        n8.e().g(cVar);
    }

    public final void P6(int i16) {
        boolean z16 = i16 > 0;
        m2.j("MicroMsg.Label.ContactLabelSelectUI", "checkLabelSearchBarLayoutVisibility: show=[%b]", Boolean.valueOf(z16));
        if (z16) {
            View view = this.f134803u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "checkLabelSearchBarLayoutVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "checkLabelSearchBarLayoutVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f134804v;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "checkLabelSearchBarLayoutVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "checkLabelSearchBarLayoutVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f134803u;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "checkLabelSearchBarLayoutVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "checkLabelSearchBarLayoutVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f134804v;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "checkLabelSearchBarLayoutVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "checkLabelSearchBarLayoutVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void Q6(ArrayList arrayList) {
        i1 i1Var = new i1((Context) this, 1, true);
        i1Var.f198461i = new d3(this);
        i1Var.q(getString(R.string.g9v), 17, is4.a.b(this, 14));
        i1Var.f198469q = new g3(this, arrayList);
        i1Var.u();
    }

    public final String R6(String str) {
        String str2;
        com.tencent.mm.storage.h3 h3VarG1;
        if (x8.K0(str) || (h3VarG1 = kz2.r.aa().G1(str)) == null || x8.K0(h3VarG1.field_labelName)) {
            str2 = "";
        } else {
            str2 = h3VarG1.field_labelName;
            HashMap map = this.H;
            map.put(str, str2);
            map.put(str2, str);
        }
        m2.j("MicroMsg.Label.ContactLabelSelectUI", "getLabelNameByIdFromStorage: labelId:%s", str);
        return str2;
    }

    public final String S6(int i16) throws Resources.NotFoundException {
        if (this.f134793h != 0) {
            return getContext().getResources().getString(this.f134793h);
        }
        if (i16 <= 0) {
            return getContext().getResources().getString(this.f134791f);
        }
        return getContext().getResources().getString(this.f134792g, Integer.valueOf(i16));
    }

    public final void T6(String str) throws Resources.NotFoundException {
        m2.j("MicroMsg.Label.ContactLabelSelectUI", "selectLabel: id = %s", str);
        if (!x8.K0(str) && !this.C.f368291f.contains(str)) {
            this.C.f368291f.add(str);
            String str2 = (String) this.H.get(str);
            if (x8.K0(str2)) {
                m2.e("MicroMsg.Label.ContactLabelSelectUI", "selectLabel failed, get name cache failed,try read db, labelId:%s", str);
                String strR6 = R6(str);
                if (x8.K0(strR6)) {
                    m2.e("MicroMsg.Label.ContactLabelSelectUI", "selectLabel failed again, read name failed, labelId:%s", str);
                } else {
                    this.f134806x.d(strR6, true);
                }
            } else {
                this.f134806x.d(str2, true);
            }
        }
        P6(this.C.f368291f.size());
        Y6(this.C.f368291f.size());
    }

    public final void U6(ArrayList arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        v vVar = this.C;
        vVar.getClass();
        if (arrayList.size() != 0) {
            vVar.f368290e = arrayList;
            vVar.notifyDataSetChanged();
        }
        v vVar2 = this.C;
        vVar2.f368289d = vVar2.getItemCount() > (this.C.f368305w ? 2 : 0);
        vVar2.notifyDataSetChanged();
        this.f134802t.I.f368266d = false;
    }

    public void V6() {
    }

    public final synchronized void W6(boolean z16) {
        q3 q3Var;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(z16);
        sb6.append("");
        if (z16 && (q3Var = this.T) != null) {
            q3Var.sendEmptyMessageDelayed(5002, 400L);
        }
        j1.e().j(new c3(this, z16));
    }

    public final void X6(p3 p3Var) {
        this.f134794i = p3Var;
        int iOrdinal = p3Var.ordinal();
        if (iOrdinal == 0) {
            View view = this.f134795m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelSelectUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelSelectUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f134800r;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelSelectUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelSelectUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iOrdinal != 1) {
            m2.s("MicroMsg.Label.ContactLabelSelectUI", "unkonw mode:%s", this.f134794i + "");
            return;
        }
        View view3 = this.f134795m;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelSelectUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelSelectUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f134800r;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelSelectUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelSelectUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        enableOptionMenu(false);
    }

    public final void Y6(int i16) throws Resources.NotFoundException {
        m2.j("MicroMsg.Label.ContactLabelSelectUI", "updateOpButtonTextOnSelectChange: selectedCount:%d", Integer.valueOf(i16));
        updateOptionMenuText(0, S6(i16));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        return R.id.hsa;
    }

    @Override // com.tencent.mm.plugin.label.ui.ContactLabelBaseUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a2i;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        this.A = getIntent().getStringExtra("privacy_source_type");
        this.f134808z = getIntent().getBooleanExtra("privacy_from_select_contact_ui", false);
        this.B = getIntent().getBooleanExtra("intent_status_from_privacy_setting", false);
        this.f134793h = getIntent().getIntExtra("option_button_wording_res_id", 0);
        hideActionbarLine();
        if (this.f134808z) {
            setMMTitle(getString(R.string.jbu));
        } else {
            setMMTitle(getString(R.string.g9o));
        }
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: oz2.s2$$a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                int i16 = ContactLabelSelectUI.Y;
                ContactLabelSelectUI contactLabelSelectUI = this.f323434d;
                contactLabelSelectUI.setResult(0);
                contactLabelSelectUI.finish();
                return true;
            }
        });
        String strS6 = S6(0);
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = new MenuItem.OnMenuItemClickListener() { // from class: oz2.s2$$b
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                int i16 = ContactLabelSelectUI.Y;
                ContactLabelSelectUI contactLabelSelectUI = this.f323435d;
                contactLabelSelectUI.getClass();
                Intent intent = new Intent();
                intent.putStringArrayListExtra("label_id", contactLabelSelectUI.C.f368291f);
                HashSet hashSet = contactLabelSelectUI.K;
                intent.putExtra("contact_select_label_id_list_from_search", new ArrayList(hashSet));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelSelectUI", "opBtn: click, selected label size:%d, count from search:%d", Integer.valueOf(contactLabelSelectUI.C.f368291f.size()), Integer.valueOf(hashSet.size()));
                contactLabelSelectUI.setResult(-1, intent);
                contactLabelSelectUI.finish();
                return true;
            }
        };
        xa xaVar = xa.GREEN;
        addTextOptionMenu(0, strS6, onMenuItemClickListener, null, xaVar);
        this.C = new v(this);
        this.f134795m = findViewById(R.id.hsc);
        this.f134800r = findViewById(R.id.f41898hs4);
        View viewFindViewById = findViewById(R.id.hsg);
        this.f134804v = viewFindViewById;
        this.f134805w = (MMTagPanelScrollView) viewFindViewById.findViewById(R.id.hsj);
        this.f134806x = (MMLabelPanel) this.f134804v.findViewById(R.id.hsh);
        this.f134805w.setMaxLine(3);
        this.f134805w.setBackground(getResources().getDrawable(R.drawable.aij));
        MMLabelPanel mMLabelPanel = this.f134806x;
        mMLabelPanel.f185987q = true;
        mMLabelPanel.k(true);
        this.f134806x.setEditTextEnableEdit(false);
        this.f134806x.setEditTextOnClickListener(new w2(this));
        this.f134806x.setEditHint(getContext().getResources().getString(R.string.g9m));
        this.f134806x.setEditTextSize(x.a(getContext(), 17.0f));
        MMLabelPanel mMLabelPanel2 = this.f134806x;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.f36464bn);
        MMEditText mMEditText = mMLabelPanel2.F;
        if (mMEditText != null) {
            mMEditText.setPadding(dimensionPixelSize, 0, 0, 0);
        }
        this.f134806x.setOnClickListener(new x2(this));
        this.f134806x.setCallBack(new y2(this));
        this.f134801s = (RecyclerView) findViewById(R.id.hsa);
        this.f134801s.setLayoutManager(new LinearLayoutManager(this));
        this.f134801s.setHasFixedSize(true);
        c cVar = new c(new b(this.U));
        this.f134802t = cVar;
        cVar.h(this.f134801s);
        c cVar2 = this.f134802t;
        cVar2.I.f368266d = false;
        this.C.f368295m = cVar2;
        this.f134797o = findViewById(R.id.f40748d61);
        this.f134798p = (Button) findViewById(R.id.f42359js4);
        this.f134799q = (Button) findViewById(R.id.ctd);
        this.f134798p.setOnClickListener(new m3(this));
        this.f134799q.setOnClickListener(new n3(this));
        this.N = new r(this);
        v vVar = this.C;
        vVar.f368304v = new o3(this);
        this.f134801s.setAdapter(vVar);
        v vVar2 = this.C;
        vVar2.f368296n = 3;
        vVar2.f368300r = this.G;
        vVar2.A = new t2(this);
        boolean z16 = this.B;
        boolean z17 = this.f134807y;
        if (z16 && z17) {
            addTextOptionMenu(1, getString(R.string.f46473ww), new u2(this), null, xaVar);
            if (this.B) {
                v vVar3 = this.C;
                if (vVar3 == null || vVar3.f368291f.size() <= 0) {
                    enableOptionMenu(1, false);
                } else {
                    enableOptionMenu(1, true);
                }
                updateOptionMenuText(1, getString(R.string.f46473ww) + "(" + this.C.f368291f.size() + ")");
            }
        }
        this.f134799q.setEnabled(false);
        n.a(getIntent().getIntExtra("key_label_click_source", 0), 1L, 0L, 0L, 0L);
        this.C.f368308z = !z17;
        View viewFindViewById2 = findViewById(R.id.hsq);
        this.f134803u = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new v2(this));
        }
        View viewFindViewById3 = findViewById(R.id.i3c);
        this.f134796n = viewFindViewById3;
        if (z17 && (viewFindViewById3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f134796n.getLayoutParams();
            marginLayoutParams.bottomMargin = 0;
            this.f134796n.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.Label.ContactLabelSelectUI", "dz[onActivityResult] requestCode:%d resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 != -1) {
            return;
        }
        if (i16 != 7001) {
            if (i16 == 8001) {
                String stringExtra = intent.getStringExtra("contact_choose_label_list");
                m2.j("MicroMsg.Label.ContactLabelSelectUI", "dz[onActivityResult] %s", stringExtra + "");
                if (!x8.K0(stringExtra)) {
                    try {
                        for (String str : x8.O1(stringExtra, ",")) {
                            if (!x8.K0(str) && !this.C.f368291f.contains(str)) {
                                T6(str);
                                this.K.add(str);
                            }
                        }
                        n.a(getIntent().getIntExtra("key_label_click_source", 0), 11L, r0.size(), 0L, 0L);
                        this.C.notifyDataSetChanged();
                        V6();
                    } catch (Exception unused) {
                    }
                }
            }
        } else if (this.f134807y && this.B) {
            String stringExtra2 = intent.getStringExtra("Select_Contact");
            m2.j("MicroMsg.Label.ContactLabelSelectUI", "dz[onActivityResult] %s", stringExtra2 + "");
            Intent intent2 = new Intent();
            intent2.putExtra("Select_Contact", stringExtra2);
            setResult(-1, intent2);
            finish();
        } else {
            String stringExtra3 = intent.getStringExtra("Select_Contact");
            m2.j("MicroMsg.Label.ContactLabelSelectUI", "dz[onActivityResult] %s", stringExtra3 + "");
            if (!x8.K0(stringExtra3)) {
                Intent intent3 = new Intent(intent);
                intent3.putExtra("label_source", "label_source_SNS");
                intent3.putExtra("last_page_source_type", 1);
                if (((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_enable_new_contact_label_ui, 1) == 1) {
                    m2.j("MicroMsg.Label.ContactLabelSelectUI", "startActivity ContactEditLabel ", null);
                    intent3.setClass(this, ContactEditLabel.class);
                } else {
                    m2.j("MicroMsg.Label.ContactLabelSelectUI", "startActivity ContactLabelEditUI ", null);
                    intent3.setClass(this, ContactLabelEditUI.class);
                }
                intent3.putExtra("Select_Contact", stringExtra3);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent3);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        Intent intent = getIntent();
        initView();
        if (intent.hasExtra("label_id")) {
            ArrayList arrayList = new ArrayList(new HashSet(intent.getStringArrayListExtra("label_id")));
            this.C.f368291f.clear();
            this.C.f368291f.addAll(arrayList);
        }
        j1.e().j(new z2(this));
        kz2.r.aa().add(this.W);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16097, 2, 0, 2);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        com.tencent.mm.storage.h3 h3VarV;
        int i16 = ((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position;
        v vVar = this.C;
        if (vVar != null && i16 >= 0 && (h3VarV = vVar.v(i16)) != null) {
            x90.x xVar = (x90.x) n0.c(x90.x.class);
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
        kz2.r.aa().remove(this.W);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            keyEvent.getAction();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int i17 = ((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position;
        v vVar = this.C;
        if (vVar == null || i17 < 0) {
            return;
        }
        com.tencent.mm.storage.h3 h3VarV = vVar.v(i17);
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
        ((y0) n8.b().r()).e(this.X);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        n8.e().a(636, this);
        n8.e().a(5882, this);
        ((y0) n8.b().r()).a(this.X);
        if (this.R) {
            W6(true);
        } else {
            this.R = true;
        }
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int iIntValue;
        m2.j("MicroMsg.Label.ContactLabelSelectUI", "cpan[onSceneEnd]errType:%d errCode:%d errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        int type = n1Var.getType();
        if (type != 636) {
            if (type != 5882) {
                m2.s("MicroMsg.Label.ContactLabelSelectUI", "unknow type.", null);
                return;
            }
            if (i16 != 0 || i17 != 0) {
                m2.s("MicroMsg.Label.ContactLabelSelectUI", "[onSceneEnd] sort fail.", null);
                return;
            } else if (((xf) ((nz2.b) n1Var).f315585d.f66621b.f66604a).f414250d == 0) {
                m2.j("MicroMsg.Label.ContactLabelSelectUI", "[onSceneEnd] sort success is this type.", null);
                return;
            } else {
                m2.j("MicroMsg.Label.ContactLabelSelectUI", "[onSceneEnd] sort success no this type.", null);
                return;
            }
        }
        if (i16 != 0 || i17 != 0) {
            m2.s("MicroMsg.Label.ContactLabelSelectUI", "cpan[onSceneEnd] delete fail.", null);
            hideLoading();
            e1.s(this, getString(R.string.f47006bo5), "", new w0(this));
            return;
        }
        ArrayList arrayList = ((nz2.c) n1Var).f315591g;
        if (!kz2.r.aa().S0(arrayList)) {
            m2.s("MicroMsg.Label.ContactLabelSelectUI", "cpan[doDeleteContactLabel] fail.", null);
            hideLoading();
            e1.s(this, getString(R.string.f47006bo5), "", new w0(this));
            return;
        }
        hideLoading();
        W6(false);
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        if (this.C != null) {
            Iterator it = arrayList.iterator();
            iIntValue = 0;
            while (it.hasNext()) {
                iIntValue += ((Integer) this.C.f368300r.get(Integer.valueOf(((com.tencent.mm.storage.h3) it.next()).field_labelID))).intValue();
            }
        } else {
            iIntValue = 0;
        }
        n.a(getIntent().getIntExtra("key_label_click_source", 0), this.S == 2 ? 7L : 12L, arrayList.size(), 0L, iIntValue);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setScreenEnable(boolean z16) {
        super.setScreenEnable(z16);
    }
}
