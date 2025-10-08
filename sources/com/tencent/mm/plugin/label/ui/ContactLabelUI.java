package com.tencent.mm.plugin.label.ui;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.h3;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import com.tencent.mm.ui.base.MMTagPanelScrollView;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.xa;
import eo.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import je0.c;
import kz2.b;
import kz2.r;
import nt0.n8;
import nt0.w1;
import nz2.a;
import nz2.e;
import oz2.d4;
import oz2.e4;
import oz2.f4;
import oz2.g4;
import oz2.r2;
import oz2.r3;
import oz2.s3;
import oz2.u3;
import oz2.v3;
import oz2.w0;
import oz2.x3;
import oz2.y3;
import tw4.e1;
import tw4.f3;
import wq4.fj6;
import wq4.yu3;
import yy0.k;

/* loaded from: classes10.dex */
public class ContactLabelUI extends ContactLabelBaseUI implements u0, w3 {
    public static final /* synthetic */ int M = 0;
    public final HashSet G;
    public final HashSet H;
    public final HashSet I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f134809J;
    public boolean K;
    public ObjectAnimator L;

    /* renamed from: f, reason: collision with root package name */
    public f3 f134810f;

    /* renamed from: g, reason: collision with root package name */
    public z3 f134811g;

    /* renamed from: m, reason: collision with root package name */
    public MMTagPanelScrollView f134814m;

    /* renamed from: n, reason: collision with root package name */
    public MMLabelPanel f134815n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f134816o;

    /* renamed from: p, reason: collision with root package name */
    public View f134817p;

    /* renamed from: q, reason: collision with root package name */
    public View f134818q;

    /* renamed from: r, reason: collision with root package name */
    public LinearLayout f134819r;

    /* renamed from: s, reason: collision with root package name */
    public MMLabelPanel f134820s;

    /* renamed from: t, reason: collision with root package name */
    public ListView f134821t;

    /* renamed from: u, reason: collision with root package name */
    public ScrollView f134822u;

    /* renamed from: v, reason: collision with root package name */
    public r2 f134823v;

    /* renamed from: w, reason: collision with root package name */
    public String f134824w;

    /* renamed from: x, reason: collision with root package name */
    public String f134825x;

    /* renamed from: y, reason: collision with root package name */
    public ArrayList f134826y;

    /* renamed from: h, reason: collision with root package name */
    public boolean f134812h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f134813i = false;

    /* renamed from: z, reason: collision with root package name */
    public final HashSet f134827z = new HashSet();
    public final HashSet A = new HashSet();
    public final ArrayList B = new ArrayList();
    public final HashSet C = new HashSet();
    public ArrayList D = new ArrayList();
    public ArrayList E = new ArrayList();
    public boolean F = false;

    public ContactLabelUI() {
        new HashSet();
        this.G = new HashSet();
        this.H = new HashSet();
        this.I = new HashSet();
        this.f134809J = true;
        this.K = false;
        this.L = null;
    }

    public static void M6(ContactLabelUI contactLabelUI, String str) {
        ArrayList arrayList = contactLabelUI.f134826y;
        if (arrayList != null && arrayList.contains(str)) {
            contactLabelUI.f134827z.add(str);
        }
        ArrayList arrayList2 = contactLabelUI.B;
        if (arrayList2 != null && arrayList2.contains(str)) {
            arrayList2.remove(str);
        }
        HashSet hashSet = contactLabelUI.A;
        if (hashSet != null && hashSet.contains(str)) {
            hashSet.remove(str);
        }
        if (contactLabelUI.Q6()) {
            contactLabelUI.enableOptionMenu(true);
        }
    }

    public static void N6(ContactLabelUI contactLabelUI) {
        MMLabelPanel mMLabelPanel = contactLabelUI.f134815n;
        if (mMLabelPanel != null) {
            mMLabelPanel.f();
        }
        Intent intent = new Intent();
        if (contactLabelUI.Q6()) {
            intent.putExtra("hasLableChange", true);
        } else {
            intent.putExtra("hasLableChange", false);
        }
        ArrayList<String> stringArrayListExtra = contactLabelUI.getIntent().getStringArrayListExtra("label_str_list");
        ArrayList arrayListV1 = r.aa().v1();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = stringArrayListExtra.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!arrayListV1.contains(next)) {
                arrayList.add(next);
            }
        }
        stringArrayListExtra.removeAll(arrayList);
        intent.putExtra("result_label_id_list", stringArrayListExtra);
        intent.putExtra("contact_search_label_new_list", new ArrayList());
        intent.putExtra("contact_search_label_add_list", new ArrayList());
        intent.putExtra("contact_select_label_add_list", new ArrayList());
        intent.putExtra("contact_select_label_new_list", new ArrayList());
        contactLabelUI.setResult(-1, intent);
        super.finish();
    }

    public static void O6(ContactLabelUI contactLabelUI) throws Throwable {
        contactLabelUI.getClass();
        m2.j("MicroMsg.Label.ContactLabelUI", "cpan[save]", null);
        if (contactLabelUI.f134815n == null) {
            m2.s("MicroMsg.Label.ContactLabelUI", "save fail. input view is null.", null);
            return;
        }
        contactLabelUI.L6(contactLabelUI.getString(R.string.g9k));
        boolean z16 = contactLabelUI.F;
        HashSet hashSet = contactLabelUI.C;
        HashSet hashSet2 = contactLabelUI.A;
        if (!z16) {
            m2.j("MicroMsg.Label.ContactLabelUI", "cpan[saveLabel]", null);
            MMLabelPanel mMLabelPanel = contactLabelUI.f134815n;
            if (mMLabelPanel != null) {
                String editText = mMLabelPanel.getEditText();
                if (!x8.K0(editText)) {
                    String strTrim = editText.trim();
                    contactLabelUI.f134815n.d(strTrim, true);
                    contactLabelUI.f134815n.g();
                    contactLabelUI.P6(strTrim, contactLabelUI.F);
                }
            }
            ArrayList arrayList = new ArrayList();
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!hashSet.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                if (hashSet2 != null && !hashSet2.isEmpty()) {
                    if (contactLabelUI.D == null || hashSet2.isEmpty()) {
                        g0.INSTANCE.c(11347, 0, 0);
                    } else {
                        g0.INSTANCE.c(11347, 0, 1);
                    }
                }
                m2.j("MicroMsg.Label.ContactLabelUI", "cpan[saveLable] doSaveContact", null);
                contactLabelUI.S6();
                return;
            }
            m2.j("MicroMsg.Label.ContactLabelUI", "cpan[saveLable] doScene: %s", arrayList.toString());
            n8.e().g(new a(arrayList));
            if (contactLabelUI.D == null || hashSet2.isEmpty()) {
                g0.INSTANCE.c(11347, 0, 0);
                return;
            } else {
                g0.INSTANCE.c(11347, 0, 1);
                return;
            }
        }
        m2.j("MicroMsg.Label.ContactLabelUI", "cpan[saveLabelStranger]", null);
        MMLabelPanel mMLabelPanel2 = contactLabelUI.f134815n;
        if (mMLabelPanel2 != null) {
            String editText2 = mMLabelPanel2.getEditText();
            if (!x8.K0(editText2)) {
                contactLabelUI.f134815n.d(editText2, true);
                contactLabelUI.f134815n.g();
                contactLabelUI.P6(editText2, contactLabelUI.F);
            }
        }
        if (hashSet2 != null && hashSet2.size() > 0) {
            m2.j("MicroMsg.Label.ContactLabelUI", "cpan[saveLabelStranger] save local", null);
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = hashSet2.iterator();
            while (it5.hasNext()) {
                String str2 = (String) it5.next();
                if (!hashSet.contains(str2)) {
                    arrayList2.add(str2);
                }
            }
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                ArrayList arrayList3 = new ArrayList();
                for (int i16 = 0; i16 < size; i16++) {
                    h3 h3Var = new h3();
                    String str3 = (String) arrayList2.get(i16);
                    h3Var.field_isTemporary = true;
                    h3Var.field_labelName = str3;
                    h3Var.field_labelPYFull = k.a(str3);
                    h3Var.field_labelPYShort = k.b(str3);
                    int i17 = -((int) System.nanoTime());
                    h3Var.field_labelID = i17;
                    m2.j("MicroMsg.Label.ContactLabelUI", "cpan[saveLabelStranger]field_labelID:%s field_labelName:%s", Integer.valueOf(i17), h3Var.field_labelName);
                    arrayList3.add(h3Var);
                }
                r.aa().D2(arrayList3);
            }
        }
        m2.j("MicroMsg.Label.ContactLabelUI", "cpan[saveStranger]", null);
        v9 v9VarG0 = ((x9) n8.b().C()).G0(contactLabelUI.f134824w);
        MMLabelPanel mMLabelPanel3 = contactLabelUI.f134815n;
        if (mMLabelPanel3 != null) {
            String strH = ((b) lz2.a.a()).h(mMLabelPanel3.getTagList());
            if (x8.K0(strH)) {
                v9VarG0.field_contactLabels = "";
                ((x9) n8.b().C()).replace(v9VarG0);
            } else {
                v9VarG0.field_contactLabels = strH;
                if (x8.K0(v9VarG0.field_encryptUsername)) {
                    v9VarG0.field_encryptUsername = contactLabelUI.f134824w;
                }
                ((x9) n8.b().C()).replace(v9VarG0);
            }
        }
        contactLabelUI.T6();
    }

    public final void P6(String str, boolean z16) throws Throwable {
        if (x8.K0(str)) {
            m2.s("MicroMsg.Label.ContactLabelUI", "tag is empty", null);
            return;
        }
        String strTrim = str.trim();
        if (x8.K0(strTrim)) {
            m2.s("MicroMsg.Label.ContactLabelUI", "new tag is empty", null);
            return;
        }
        h3 h3VarJ1 = r.aa().J1(strTrim);
        HashSet hashSet = this.A;
        if (z16) {
            ArrayList arrayList = this.D;
            if (arrayList == null || !arrayList.contains(strTrim) || h3VarJ1 == null) {
                hashSet.add(strTrim);
            }
        } else {
            ArrayList arrayList2 = this.D;
            if (arrayList2 == null || !arrayList2.contains(strTrim) || (h3VarJ1 != null && h3VarJ1.field_isTemporary)) {
                hashSet.add(strTrim);
            }
        }
        ArrayList arrayList3 = this.B;
        if (arrayList3 != null && !arrayList3.contains(strTrim)) {
            arrayList3.add(strTrim);
        }
        HashSet hashSet2 = this.f134827z;
        if (hashSet2 != null && hashSet2.contains(strTrim)) {
            hashSet2.remove(strTrim);
        }
        if (Q6()) {
            enableOptionMenu(true);
        }
    }

    public final boolean Q6() {
        if (this.f134815n == null) {
            return false;
        }
        ArrayList arrayList = this.f134826y;
        if (arrayList == null || arrayList.size() <= 0) {
            return this.f134815n.getTagList() != null && this.f134815n.getTagList().size() > 0;
        }
        if (this.f134815n.getTagList() == null && this.f134815n.getTagList().size() <= 0) {
            return true;
        }
        ArrayList<String> tagList = this.f134815n.getTagList();
        Collections.sort(this.f134826y);
        Collections.sort(tagList);
        return !this.f134826y.equals(tagList);
    }

    public final void R6(HashSet hashSet, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!arrayList.contains(str)) {
                arrayList2.add(str);
            }
        }
        hashSet.removeAll(arrayList2);
    }

    public final void S6() {
        m2.j("MicroMsg.Label.ContactLabelUI", "cpan[saveContact]", null);
        if (this.f134815n != null) {
            m2.j("MicroMsg.Label.ContactLabelUI", "cpan[saveContact] doScene", null);
            ArrayList<String> tagList = this.f134815n.getTagList();
            String strM1 = (tagList == null || tagList.size() <= 0) ? "" : r.aa().M1(tagList);
            LinkedList linkedList = new LinkedList();
            fj6 fj6Var = new fj6();
            fj6Var.f399125e = strM1;
            fj6Var.f399124d = this.f134824w;
            linkedList.add(fj6Var);
            n8.e().g(new e(linkedList));
            HashSet hashSet = this.A;
            int size = hashSet != null ? hashSet.size() : 0;
            ArrayList arrayList = this.f134826y;
            int size2 = arrayList != null ? arrayList.size() : 0;
            HashSet hashSet2 = this.f134827z;
            int size3 = ((this.f134815n.getTagList().size() + (hashSet2 != null ? hashSet2.size() : 0)) - size2) - size;
            if (size > 0 || size3 > 0) {
                g0.INSTANCE.c(11220, w1.s(), Integer.valueOf(size), Integer.valueOf(size3), 0, 0);
            }
            if (size > 0) {
                g0.INSTANCE.c(16097, 2, 1, 1);
            }
        }
    }

    public final void T6() {
        hideLoading();
        this.A.clear();
        this.f134827z.clear();
        finish();
    }

    public final void U6(g4 g4Var) {
        int iOrdinal = g4Var.ordinal();
        if (iOrdinal == 0) {
            this.f134821t.setVisibility(8);
            View view = this.f134817p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/label/ui/ContactLabelUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f134822u.setVisibility(0);
            this.f134816o.setVisibility(8);
            return;
        }
        if (iOrdinal == 1) {
            this.f134822u.setVisibility(8);
            this.f134821t.setVisibility(0);
            View view2 = this.f134817p;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/label/ui/ContactLabelUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f134816o.setVisibility(8);
            return;
        }
        if (iOrdinal == 2) {
            this.f134821t.setVisibility(8);
            this.f134822u.setVisibility(8);
            View view3 = this.f134817p;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/label/ui/ContactLabelUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f134816o.setVisibility(0);
            this.f134816o.setText(R.string.g9g);
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        this.f134821t.setVisibility(8);
        this.f134822u.setVisibility(8);
        View view4 = this.f134817p;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/label/ui/ContactLabelUI", "updateMode", "(Lcom/tencent/mm/plugin/label/ui/ContactLabelUI$Mode;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f134816o.setVisibility(0);
        this.f134816o.setText(R.string.g9g);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        MMLabelPanel mMLabelPanel = this.f134815n;
        if (mMLabelPanel != null) {
            mMLabelPanel.f();
        }
        Intent intent = new Intent();
        if (Q6()) {
            intent.putExtra("hasLableChange", true);
        } else {
            intent.putExtra("hasLableChange", false);
        }
        intent.putExtra("result_label_id_list", this.f134815n.getSelectTagList());
        ArrayList<String> selectTagList = this.f134815n.getSelectTagList();
        ArrayList<String> selectTagList2 = this.f134820s.getSelectTagList();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = selectTagList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!selectTagList2.contains(next)) {
                arrayList.add(next);
            }
        }
        if (getIntent().getStringArrayExtra("contact_search_label_new_list") != null) {
            for (String str : getIntent().getStringArrayExtra("contact_search_label_new_list")) {
                arrayList.add(str);
            }
        }
        intent.putExtra("contact_search_label_new_list", arrayList);
        ArrayList arrayListV1 = r.aa().v1();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = this.G;
        R6(hashSet, arrayListV1);
        arrayList2.addAll(hashSet);
        intent.putExtra("contact_search_label_add_list", arrayList2);
        ArrayList arrayList3 = new ArrayList();
        HashSet hashSet2 = this.I;
        R6(hashSet2, arrayListV1);
        arrayList3.addAll(hashSet2);
        intent.putExtra("contact_select_label_add_list", arrayList3);
        ArrayList arrayList4 = new ArrayList();
        HashSet hashSet3 = this.H;
        R6(hashSet3, arrayListV1);
        arrayList4.addAll(hashSet3);
        intent.putExtra("contact_select_label_new_list", arrayList4);
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.tencent.mm.plugin.label.ui.ContactLabelBaseUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a2j;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(getString(R.string.f45804cz));
        getController().y0(getString(R.string.f46319sg), new Runnable() { // from class: oz2.q3$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f323409d.onBackPressed();
            }
        });
        setBackBtnVisible(false);
        addTextOptionMenu(0, getString(this.f134812h ? R.string.f46478x1 : R.string.f46519y6), new x3(this), null, xa.GREEN);
        MMTagPanelScrollView mMTagPanelScrollView = (MMTagPanelScrollView) findViewById(R.id.hsj);
        this.f134814m = mMTagPanelScrollView;
        mMTagPanelScrollView.setMaxLine(3);
        this.f134815n = (MMLabelPanel) findViewById(R.id.hsh);
        this.f134816o = (TextView) findViewById(R.id.hsl);
        this.f134814m.setBackgroundColor(getResources().getColor(R.color.aaw));
        this.f134817p = findViewById(R.id.hsg);
        View viewFindViewById = findViewById(R.id.hsf);
        this.f134818q = viewFindViewById;
        viewFindViewById.setBackgroundDrawable(null);
        ((TextView) this.f134818q.findViewById(android.R.id.title)).setText(R.string.g9j);
        LinearLayout linearLayout = (LinearLayout) this.f134818q.findViewById(R.id.d6e);
        this.f134819r = linearLayout;
        linearLayout.setVisibility(0);
        this.f134819r.setOnClickListener(new y3(this));
        MMLabelPanel mMLabelPanel = (MMLabelPanel) findViewById(R.id.hsd);
        this.f134820s = mMLabelPanel;
        mMLabelPanel.setNeedNewLebal(true);
        MMLabelPanel mMLabelPanel2 = this.f134820s;
        int iA = is4.a.a(mMLabelPanel2.M, 12.0f);
        int iA2 = is4.a.a(mMLabelPanel2.M, 5.0f);
        int iA3 = is4.a.a(mMLabelPanel2.M, 12.0f);
        int iA4 = is4.a.a(mMLabelPanel2.M, 6.0f);
        MMEditText mMEditText = mMLabelPanel2.F;
        if (mMEditText != null) {
            mMEditText.setPadding(iA, iA2, iA3, iA4);
        }
        this.f134820s.setClickNewLebalCallBack(new oz2.z3(this));
        this.f134821t = (ListView) findViewById(R.id.hsk);
        ScrollView scrollView = (ScrollView) findViewById(R.id.hso);
        this.f134822u = scrollView;
        if (scrollView != null) {
            scrollView.setOnTouchListener(new d4(this));
        }
        MMLabelPanel mMLabelPanel3 = this.f134815n;
        mMLabelPanel3.f185987q = true;
        mMLabelPanel3.k(true);
        this.f134815n.setEdittextMaxSize(36);
        this.f134815n.setCallBack(new f4(this));
        if (getIntent().getStringArrayExtra("contact_search_label_add_list") != null) {
            for (String str : getIntent().getStringArrayExtra("contact_search_label_add_list")) {
                this.G.add(str);
            }
        }
        if (getIntent().getStringArrayExtra("contact_select_label_add_list") != null) {
            for (String str2 : getIntent().getStringArrayExtra("contact_select_label_add_list")) {
                this.I.add(str2);
            }
        }
        if (getIntent().getStringArrayExtra("contact_select_label_new_list") != null) {
            for (String str3 : getIntent().getStringArrayExtra("contact_select_label_new_list")) {
                this.H.add(str3);
            }
        }
        this.f134820s.k(false);
        this.f134820s.setNeedNewLebal(true);
        this.f134820s.setCallBack(new r3(this));
        this.f134821t.setAdapter((ListAdapter) this.f134823v);
        this.f134821t.setOnItemClickListener(new s3(this));
        enableOptionMenu(false);
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        View view;
        m2.j("MicroMsg.Label.ContactLabelUI", "onKeyboardHeightChanged, height:%s", Integer.valueOf(i16));
        if (h.c(30)) {
            m2.j("MicroMsg.Label.ContactLabelUI", "onKeyboardHeightChanged: return", null);
            return;
        }
        ObjectAnimator objectAnimator = this.L;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.L.cancel();
        }
        f3 f3Var = this.f134810f;
        if (f3Var == null || (view = f3Var.f198538g) == null || view.getParent() == null) {
            m2.j("MicroMsg.Label.ContactLabelUI", "onKeyboardHeightChanged, mAddLebalTipsDialog: isNull", null);
            return;
        }
        View view2 = this.f134810f.f198538g.getParent() instanceof View ? (View) this.f134810f.f198538g.getParent() : null;
        if (view2 == null) {
            return;
        }
        if (i16 > 0) {
            if (view2.getTranslationY() != 0.0f) {
                view2.setTranslationY(0.0f);
            }
            this.L = ObjectAnimator.ofFloat(view2, "translationY", 0.0f, -i16);
        } else {
            this.L = ObjectAnimator.ofFloat(view2, "translationY", view2.getTranslationY(), 0.0f);
        }
        this.L.setDuration(200L);
        this.L.setInterpolator(new r4.b());
        this.L.addUpdateListener(new e4(this));
        this.L.start();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (Q6()) {
            e1.z(this, getString(R.string.i8_), "", getString(R.string.apf), getString(R.string.api), new u3(this), new v3(this));
            return;
        }
        try {
            super.onBackPressed();
        } catch (Exception e16) {
            m2.n("MicroMsg.Label.ContactLabelUI", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        this.f134825x = getIntent().getStringExtra("label_id_list");
        this.f134826y = getIntent().getStringArrayListExtra("label_str_list");
        this.f134824w = getIntent().getStringExtra("label_username");
        this.F = getIntent().getBooleanExtra("is_stranger", false);
        this.f134812h = getIntent().getBooleanExtra("save_label_to_contact_on_prepage", false);
        this.f134823v = new r2(this);
        initView();
        if (!x8.K0(this.f134825x) && (arrayList = this.f134826y) != null && arrayList.size() > 0) {
            MMLabelPanel mMLabelPanel = this.f134815n;
            ArrayList arrayList2 = this.f134826y;
            mMLabelPanel.r(arrayList2, arrayList2);
        }
        if (this.F) {
            ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("label_str_list");
            this.f134815n.r(stringArrayListExtra, stringArrayListExtra);
        }
        this.E = r.aa().v1();
        g0.INSTANCE.c(16097, 1, 0, 1);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        n8.e().s(g61.c.CTRL_INDEX, this);
        n8.e().s(638, this);
        z3 z3Var = this.f134811g;
        if (z3Var != null) {
            z3Var.d();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        n8.e().a(g61.c.CTRL_INDEX, this);
        n8.e().a(638, this);
        com.tencent.mm.sdk.platformtools.x3.h(new oz2.w3(this));
        z3 z3Var = this.f134811g;
        if (z3Var != null) {
            z3Var.e();
        }
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Throwable {
        m2.j("MicroMsg.Label.ContactLabelUI", "cpan[onSceneEnd]errType:%d errCode:%d errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        int type = n1Var.getType();
        if (type != 635) {
            if (type != 638) {
                m2.s("MicroMsg.Label.ContactLabelUI", "unknow type.", null);
                return;
            }
            if (i16 == 0 && i17 == 0) {
                m2.j("MicroMsg.Label.ContactLabelUI", "cpan[onSceneEnd] success.", null);
                T6();
                return;
            } else {
                hideLoading();
                e1.s(this, getString(R.string.f45800cv), "", new w0(this));
                return;
            }
        }
        if (i16 != 0 || i17 != 0) {
            hideLoading();
            e1.s(this, getString(R.string.f45800cv), "", new w0(this));
            return;
        }
        if (!this.f134813i || !(n1Var instanceof a)) {
            if (this.f134812h) {
                T6();
                return;
            } else {
                m2.j("MicroMsg.Label.ContactLabelUI", "cpan[onSceneEnd] success.asd", null);
                S6();
                return;
            }
        }
        this.f134813i = false;
        hideLoading();
        LinkedList linkedList = ((wq4.u3) ((a) n1Var).f315581d.f66621b.f66604a).f411271e;
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        for (int i18 = 0; i18 < linkedList.size(); i18++) {
            if (linkedList.get(i18) != null) {
                String str2 = ((yu3) linkedList.get(i18)).f415538d;
                if (x8.K0(str2)) {
                    return;
                }
                MMLabelPanel mMLabelPanel = this.f134815n;
                mMLabelPanel.w(str2, true, mMLabelPanel.getChildCount() - 1);
                MMLabelPanel mMLabelPanel2 = this.f134820s;
                mMLabelPanel2.w(str2, true, mMLabelPanel2.getChildCount() - 1);
                P6(str2, this.F);
                this.H.add(str2);
                this.C.add(str2);
                this.E.add(str2);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        z3 z3Var = this.f134811g;
        if (z3Var == null || !z16) {
            return;
        }
        z3Var.e();
    }
}
