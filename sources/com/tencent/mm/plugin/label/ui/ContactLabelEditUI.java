package com.tencent.mm.plugin.label.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.widget.TextView;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ContactLabelEditStruct;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.label.ui.widget.InputClearablePreference;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h3;
import com.tencent.mm.storage.l3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.xa;
import g61.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import kz2.n;
import nt0.b2;
import nt0.n8;
import nt0.w1;
import nz2.a;
import nz2.e;
import nz2.f;
import ot4.b;
import oz2.b1;
import oz2.c1;
import oz2.d1;
import oz2.f1;
import oz2.g1;
import oz2.h1;
import oz2.i1;
import oz2.j1;
import oz2.k1;
import oz2.l1;
import oz2.m1;
import oz2.n1;
import oz2.o1;
import rd5.t0;
import tw4.e1;
import wq4.fj6;
import wq4.u3;
import wq4.yu3;
import xp4.t1;
import xp4.u1;
import yy0.k;

/* loaded from: classes7.dex */
public class ContactLabelEditUI extends MMPreference implements u0 {
    public static final /* synthetic */ int H = 0;
    public ProgressDialog B;
    public String C;
    public String D;
    public boolean E;

    /* renamed from: e */
    public String f134744e;

    /* renamed from: f */
    public String f134745f;

    /* renamed from: g */
    public String f134746g;

    /* renamed from: h */
    public h3 f134747h;

    /* renamed from: i */
    public boolean f134748i;

    /* renamed from: m */
    public boolean f134749m;

    /* renamed from: o */
    public String f134751o;

    /* renamed from: p */
    public r f134752p;

    /* renamed from: q */
    public ContactListExpandPreference f134753q;

    /* renamed from: r */
    public InputClearablePreference f134754r;

    /* renamed from: s */
    public Preference f134755s;

    /* renamed from: t */
    public PreferenceTitleCategory f134756t;

    /* renamed from: n */
    public boolean f134750n = false;

    /* renamed from: u */
    public boolean f134757u = true;

    /* renamed from: v */
    public boolean f134758v = true;

    /* renamed from: w */
    public ArrayList f134759w = new ArrayList();

    /* renamed from: x */
    public ArrayList f134760x = new ArrayList();

    /* renamed from: y */
    public final HashSet f134761y = new HashSet();

    /* renamed from: z */
    public final HashSet f134762z = new HashSet();
    public final HashSet A = new HashSet();
    public final ContactLabelEditStruct F = new ContactLabelEditStruct();
    public final q3 G = new g1(this, Looper.getMainLooper());

    public static void M6(ContactLabelEditUI contactLabelEditUI) {
        contactLabelEditUI.getClass();
        m2.j("MicroMsg.Label.ContactLabelEditUI", "cpan[saveLabelChange]", null);
        contactLabelEditUI.B = e1.P(contactLabelEditUI, contactLabelEditUI.getString(R.string.yv), contactLabelEditUI.getString(R.string.g9k), true, true, new c1(contactLabelEditUI));
        String str = contactLabelEditUI.f134745f;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        contactLabelEditUI.f134745f = str;
        String strTrim = str.trim();
        contactLabelEditUI.f134745f = strTrim;
        if (x8.K0(strTrim)) {
            contactLabelEditUI.hideLoading();
            contactLabelEditUI.R6(contactLabelEditUI.getString(R.string.g96));
            return;
        }
        if (com.tencent.mm.ui.tools.q3.f(contactLabelEditUI.f134745f) > 36) {
            contactLabelEditUI.hideLoading();
            contactLabelEditUI.R6(String.format(contactLabelEditUI.getString(R.string.cy), Integer.valueOf(com.tencent.mm.ui.tools.q3.b(36, ""))));
            return;
        }
        if (!(!x8.K0(kz2.r.aa().K1(contactLabelEditUI.f134745f))) || !contactLabelEditUI.f134757u) {
            if (!(!x8.K0(kz2.r.aa().K1(contactLabelEditUI.f134745f))) || x8.K0(contactLabelEditUI.f134744e) || contactLabelEditUI.f134744e.equals(contactLabelEditUI.f134745f)) {
                h3 h3VarG1 = kz2.r.aa().G1(contactLabelEditUI.f134746g);
                if (contactLabelEditUI.f134757u || h3VarG1.field_isTemporary) {
                    n8.e().g(new a(contactLabelEditUI.f134745f));
                    return;
                } else {
                    n8.e().g(new f(x8.O(contactLabelEditUI.f134746g, 0), contactLabelEditUI.f134745f));
                    return;
                }
            }
        }
        contactLabelEditUI.hideLoading();
        contactLabelEditUI.R6(contactLabelEditUI.getString(R.string.cu));
    }

    public final void N6(h3 h3Var) {
        if (kz2.r.aa().delete(h3Var, "labelID")) {
            setResult(-1);
            finish();
        } else {
            m2.s("MicroMsg.Label.ContactLabelEditUI", "cpan[doDeleteContactLabel] fail.", null);
            R6(getString(R.string.bo5));
        }
    }

    public final void O6() {
        Object[] objArr = new Object[2];
        HashSet hashSet = this.f134761y;
        objArr[0] = Integer.valueOf(hashSet == null ? 0 : hashSet.size());
        HashSet hashSet2 = this.A;
        objArr[1] = Integer.valueOf(hashSet2 != null ? hashSet2.size() : 0);
        m2.j("MicroMsg.Label.ContactLabelEditUI", "cpan[doUpdateContactList] addcount:%d,delcount:%d", objArr);
        LinkedList linkedList = new LinkedList();
        if (hashSet != null && hashSet.size() > 0) {
            hashSet.size();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                d3 d3VarN = ((o3) n8.b().r()).n((String) it.next(), true);
                String strK0 = d3VarN.K0();
                String strB = n.b(strK0, this.f134746g);
                m2.j("MicroMsg.Label.ContactLabelEditUI", "labels:%s mixLabelIds:%s", strK0, strB);
                if (!strB.equalsIgnoreCase(strK0)) {
                    fj6 fj6Var = new fj6();
                    fj6Var.f399124d = d3VarN.h1();
                    fj6Var.f399125e = strB;
                    linkedList.add(fj6Var);
                }
            }
        }
        if (hashSet2 != null && hashSet2.size() > 0) {
            hashSet2.size();
            Iterator it5 = hashSet2.iterator();
            while (it5.hasNext()) {
                String str = (String) it5.next();
                String strK02 = ((o3) n8.b().r()).n(str, true).K0();
                String strC = n.c(strK02, this.f134746g);
                m2.j("MicroMsg.Label.ContactLabelEditUI", "username:%s labels:%s mixLabelIds:%s", str, strK02, strC);
                if (!strC.equalsIgnoreCase(strK02)) {
                    fj6 fj6Var2 = new fj6();
                    fj6Var2.f399124d = str;
                    fj6Var2.f399125e = strC;
                    linkedList.add(fj6Var2);
                }
            }
        }
        if (linkedList.size() > 0) {
            n8.e().g(new e(linkedList));
        } else {
            P6();
        }
    }

    public final void P6() {
        int i16;
        m2.j("MicroMsg.Label.ContactLabelEditUI", "cpan[savaSuccess]", null);
        hideLoading();
        HashSet hashSet = this.f134761y;
        int size = hashSet != null ? hashSet.size() : 0;
        HashSet hashSet2 = this.A;
        int size2 = hashSet2 != null ? hashSet2.size() : 0;
        if (!this.f134749m) {
            i16 = size;
        } else if (this.f134757u) {
            n.a(getIntent().getIntExtra("key_label_click_source", 0), 10L, 1L, size, 0L);
            i16 = size;
        } else {
            i16 = size;
            n.a(getIntent().getIntExtra("key_label_click_source", 0), 6L, 1L, size, size2);
        }
        m2.j("MicroMsg.Label.ContactLabelEditUI", "cpan[doUpdateContactList]addnum:%d", Integer.valueOf(i16));
        if (i16 > 0) {
            int size3 = this.f134762z.size();
            int iMax = Math.max(0, i16 - size3);
            g0 g0Var = g0.INSTANCE;
            Object[] objArr = new Object[7];
            objArr[0] = w1.s();
            objArr[1] = 0;
            objArr[2] = 0;
            objArr[3] = Integer.valueOf(i16);
            objArr[4] = Integer.valueOf(this.f134748i ? 1 : 2);
            objArr[5] = Integer.valueOf(size3);
            objArr[6] = Integer.valueOf(iMax);
            g0Var.c(11220, objArr);
        }
        if (this.f134757u) {
            Intent intent = getIntent();
            intent.putExtra("k_sns_label_add_label", this.f134745f);
            intent.putStringArrayListExtra("k_sns_label_add_label_usernames", new ArrayList<>(hashSet));
            setResult(0, intent);
            if (this.E) {
                g0.INSTANCE.c(16097, 1, 1, 2);
            } else {
                g0.INSTANCE.c(16097, 1, 1, 3);
            }
        } else {
            if (i16 > 0) {
                if (this.E) {
                    g0.INSTANCE.c(16097, 1, 3, 2);
                } else {
                    g0.INSTANCE.c(16097, 1, 3, 3);
                }
            }
            if (size2 > 0) {
                if (this.E) {
                    g0.INSTANCE.c(16097, 1, 4, 2);
                } else {
                    g0.INSTANCE.c(16097, 1, 4, 3);
                }
            }
            setResult(0);
        }
        finish();
    }

    public final void Q6() {
        m2.j("MicroMsg.Label.ContactLabelEditUI", "cpan[saveFailed]", null);
        hideLoading();
        R6(getString(R.string.cv));
    }

    public void R6(String str) {
        e1.s(this, str, "", new d1(this));
    }

    public final void S6() {
        ContactListExpandPreference contactListExpandPreference = this.f134753q;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.X(this.f134759w);
            ArrayList arrayList = this.f134759w;
            if (arrayList == null || arrayList.size() <= 0) {
                this.f134753q.V();
            }
        }
        InputClearablePreference inputClearablePreference = this.f134754r;
        if (inputClearablePreference != null) {
            inputClearablePreference.V(this.f134745f);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public b getIdentString() {
        return new b(this.f134757u ? "_New" : "_Edit");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.ay;
    }

    public final void hideLoading() {
        ProgressDialog progressDialog = this.B;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.B.dismiss();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (this.E) {
            g0.INSTANCE.c(16097, 1, 0, 2);
        } else {
            g0.INSTANCE.c(16097, 1, 0, 3);
        }
        if (x8.K0(this.f134746g)) {
            this.f134757u = true;
            this.f134751o = getString(R.string.hl2);
        } else {
            this.f134757u = false;
            this.f134747h = kz2.r.aa().G1(this.f134746g);
            this.f134751o = getString(R.string.hl1);
        }
        setMMTitle(this.f134751o);
        setBackBtn(new h1(this));
        addTextOptionMenu(0, getString(R.string.y6), new i1(this), null, xa.GREEN);
        r preferenceScreen = getPreferenceScreen();
        this.f134752p = preferenceScreen;
        ContactListExpandPreference contactListExpandPreference = (ContactListExpandPreference) ((h0) preferenceScreen).h("contact_label_contact_list");
        this.f134753q = contactListExpandPreference;
        contactListExpandPreference.Y(this.f134752p, contactListExpandPreference.f186190q);
        this.f134753q.a0(true);
        this.f134753q.b0(true);
        zw.f fVar = this.f134753q.L;
        if (fVar != null) {
            ((t1) fVar).f426119f.getClass();
        }
        ContactListExpandPreference contactListExpandPreference2 = this.f134753q;
        zw.f fVar2 = contactListExpandPreference2.L;
        if (fVar2 != null) {
            ((t1) fVar2).f426118e = false;
        }
        j1 j1Var = new j1(this);
        if (fVar2 != null) {
            ((t1) fVar2).f426120g = j1Var;
        }
        contactListExpandPreference2.f0(new k1(this));
        InputClearablePreference inputClearablePreference = (InputClearablePreference) ((h0) this.f134752p).h("contact_label_name");
        this.f134754r = inputClearablePreference;
        String string = getString(R.string.g8z);
        inputClearablePreference.L = string;
        MMEditText mMEditText = inputClearablePreference.R;
        if (mMEditText != null) {
            mMEditText.setHint(string);
        }
        this.f134754r.M = getString(R.string.g9g);
        InputClearablePreference inputClearablePreference2 = this.f134754r;
        String string2 = getString(R.string.cw);
        inputClearablePreference2.N = string2;
        TextView textView = inputClearablePreference2.T;
        if (textView != null) {
            textView.setText(string2);
        }
        InputClearablePreference inputClearablePreference3 = this.f134754r;
        inputClearablePreference3.P = 36;
        inputClearablePreference3.Q = this.f134757u;
        inputClearablePreference3.V = new l1(this);
        inputClearablePreference3.V(this.f134745f);
        q3 q3Var = this.G;
        if (q3Var != null) {
            q3Var.sendEmptyMessage(TXLiteAVCode.WARNING_IGNORE_UPSTREAM_FOR_AUDIENCE);
        }
        if (this.f134757u) {
            ArrayList arrayList = this.f134759w;
            if (arrayList == null || arrayList.size() <= 0) {
                zw.f fVar3 = this.f134753q.L;
                if (fVar3 != null) {
                    t1 t1Var = (t1) fVar3;
                    ArrayList arrayList2 = new ArrayList(0);
                    u1 u1Var = t1Var.f426119f;
                    u1Var.f426152z = false;
                    u1Var.f426136g = arrayList2;
                    t1Var.a(null);
                }
            } else {
                this.f134753q.X(this.f134759w);
            }
        } else {
            ((t0) t0.f344539d).g(new m1(this));
        }
        if (getListView() != null) {
            getListView().setOnScrollListener(new n1(this));
        }
        this.f134755s = ((h0) this.f134752p).h("contact_label_delete");
        this.f134756t = (PreferenceTitleCategory) ((h0) this.f134752p).h("contact_label_empty_category");
        if (!this.f134757u) {
            if (this.f134750n) {
                return;
            }
            ((h0) this.f134752p).v(this.f134755s);
            return;
        }
        ((h0) this.f134752p).v(this.f134755s);
        ((h0) this.f134752p).v(this.f134756t);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.Label.ContactLabelEditUI", "cpan[onActivityResult] requestCode:%d resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 == -1 && i16 == 7001) {
            String stringExtra = intent.getStringExtra("Select_Contact");
            boolean booleanExtra = intent.getBooleanExtra("Is_Chatroom", false);
            m2.j("MicroMsg.Label.ContactLabelEditUI", "cpan[onActivityResult] %s", stringExtra + "");
            if (x8.K0(stringExtra)) {
                return;
            }
            ArrayList arrayListP1 = x8.P1(stringExtra.split(","));
            if (arrayListP1 != null && arrayListP1.size() > 0) {
                int size = arrayListP1.size();
                for (int i18 = 0; i18 < size; i18++) {
                    String str = (String) arrayListP1.get(i18);
                    if (!x8.K0(str)) {
                        if (!b2.H(str) || this.f134759w.contains(str) || str.equals(this.C)) {
                            m2.j("MicroMsg.Label.ContactLabelEditUI", "dz[getIntent] %s is no friend or is user self and just filter", str);
                        } else {
                            this.f134759w.add(str);
                            ArrayList arrayList = this.f134760x;
                            if (arrayList != null && !arrayList.contains(arrayListP1.get(i18))) {
                                this.f134761y.add(str);
                                ContactLabelEditStruct contactLabelEditStruct = this.F;
                                contactLabelEditStruct.f53014l++;
                                contactLabelEditStruct.f53015m = contactLabelEditStruct.b("TotoalAddUinList", contactLabelEditStruct.f53015m + ";" + str, true);
                            }
                            if (booleanExtra) {
                                this.f134762z.add(str);
                            }
                            HashSet hashSet = this.A;
                            if (hashSet != null && hashSet.contains(str)) {
                                hashSet.remove(str);
                            }
                        }
                    }
                }
            }
            q3 q3Var = this.G;
            if (q3Var != null) {
                q3Var.sendEmptyMessage(TXLiteAVCode.WARNING_IGNORE_UPSTREAM_FOR_AUDIENCE);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        HashSet hashSet;
        HashSet hashSet2;
        if ((!x8.K0(this.f134745f) && !this.f134745f.equals(this.f134744e)) || (((hashSet = this.f134761y) != null && hashSet.size() > 0) || ((hashSet2 = this.A) != null && hashSet2.size() > 0))) {
            e1.z(this, getString(R.string.i8_), "", getString(R.string.apf), getString(R.string.api), new oz2.e1(this), new f1(this));
        } else {
            setResult(0);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.C = w1.s();
        this.f134746g = getIntent().getStringExtra("label_id");
        this.f134744e = getIntent().getStringExtra("label_name");
        this.f134745f = getIntent().getStringExtra("label_name");
        this.f134748i = getIntent().getBooleanExtra("Is_Chatroom", false);
        this.f134749m = getIntent().getIntExtra("last_page_source_type", 0) == 1;
        String stringExtra = getIntent().getStringExtra("label_source");
        this.D = stringExtra;
        this.E = stringExtra != null && stringExtra.equals("label_source_Address");
        this.f134750n = getIntent().getBooleanExtra("is_show_delete", true);
        String stringExtra2 = getIntent().getStringExtra("Select_Contact");
        if (!x8.K0(stringExtra2)) {
            ArrayList arrayListP1 = x8.P1(stringExtra2.split(","));
            this.f134759w = new ArrayList();
            if (arrayListP1 != null && arrayListP1.size() > 0) {
                int size = arrayListP1.size();
                for (int i16 = 0; i16 < size; i16++) {
                    String str = (String) arrayListP1.get(i16);
                    if (!x8.K0(str)) {
                        if (!b2.H(str) || this.f134759w.contains(str) || str.equals(this.C)) {
                            m2.j("MicroMsg.Label.ContactLabelEditUI", "dz[getIntent] %s is no friend or is user self and just filter", str);
                        } else {
                            this.f134759w.add(str);
                            this.f134761y.add(str);
                            if (this.f134748i) {
                                this.f134762z.add(str);
                            }
                        }
                    }
                }
            }
        }
        n8.e().a(c.CTRL_INDEX, this);
        n8.e().a(637, this);
        n8.e().a(638, this);
        initView();
        int i17 = Objects.equals(this.D, "label_source_Address") ? 2 : Objects.equals(this.D, "label_source_SNS") ? 1 : -1;
        ContactLabelEditStruct contactLabelEditStruct = this.F;
        contactLabelEditStruct.f53006d = i17;
        contactLabelEditStruct.f53007e = contactLabelEditStruct.b("SessionID", this.C + "-" + System.currentTimeMillis(), true);
        contactLabelEditStruct.f53008f = contactLabelEditStruct.b("LabelID", this.f134746g, true);
        contactLabelEditStruct.f53010h = 0;
        contactLabelEditStruct.f53011i = 0;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        n8.e().s(c.CTRL_INDEX, this);
        n8.e().s(637, this);
        n8.e().s(638, this);
        ContactListExpandPreference contactListExpandPreference = this.f134753q;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.getClass();
        }
        super.onDestroy();
        this.F.k();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        n8.e().s(636, this);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        String str = preference.f186190q;
        if (x8.K0(str)) {
            m2.s("MicroMsg.Label.ContactLabelEditUI", "cpan [onPreferenceTreeClick] key is null.", null);
            return false;
        }
        if (str.equals("contact_label_delete")) {
            e1.A(this, getString(R.string.g8v), "", getString(R.string.g8u), getString(R.string.sg), new o1(this), new b1(this), R.color.a31);
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        n8.e().a(636, this);
        enableOptionMenu(!x8.K0(this.f134745f));
        S6();
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        int iIntValue;
        m2.j("MicroMsg.Label.ContactLabelEditUI", "cpan[onSceneEnd]errType:%d errCode:%d errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        int type = n1Var.getType();
        q3 q3Var = this.G;
        switch (type) {
            case c.CTRL_INDEX /* 635 */:
                if (i16 != 0 || i17 != 0) {
                    Q6();
                    break;
                } else {
                    LinkedList linkedList = ((u3) ((a) n1Var).f315581d.f66621b.f66604a).f411271e;
                    if (linkedList != null && linkedList.size() > 0) {
                        yu3 yu3Var = (yu3) linkedList.get(0);
                        m2.j("MicroMsg.Label.ContactLabelEditUI", "cpan[onSceneEnd] add label pair.LabelID:%s pair.LabelName:%s", yu3Var.f415539e + "", yu3Var.f415538d);
                        this.f134746g = yu3Var.f415539e + "";
                        l3 l3VarAa = kz2.r.aa();
                        String str2 = this.f134746g;
                        ArrayList arrayList = new ArrayList(this.f134761y);
                        l3VarAa.getClass();
                        String str3 = "cacheNewLabelUsers() called with: id = [" + str2 + "], size= [" + arrayList.size() + "], user = [" + arrayList + "] stack:%s";
                        boolean z16 = x8.f182599a;
                        m2.j("MicroMsg.Label.ContactLabelStorage", str3, new c4());
                        l3VarAa.f183599g.put(str2, arrayList);
                        O6();
                        break;
                    } else {
                        Q6();
                        break;
                    }
                }
                break;
            case 636:
                if (i16 != 0 || i17 != 0) {
                    m2.s("MicroMsg.Label.ContactLabelEditUI", "cpan[onSceneEnd] delete fail.", null);
                    R6(getString(R.string.bo5));
                    break;
                } else {
                    N6(this.f134747h);
                    if (q3Var != null) {
                        q3Var.sendEmptyMessageDelayed(6002, 300L);
                        break;
                    }
                }
                break;
            case 637:
                if (i16 != 0 || i17 != 0) {
                    Q6();
                    break;
                } else {
                    String str4 = this.f134746g;
                    String str5 = this.f134745f;
                    m2.j("MicroMsg.Label.ContactLabelEditUI", "cpan[doInsertOrUpdateLable]", null);
                    try {
                        iIntValue = Integer.valueOf(str4).intValue();
                    } catch (Exception unused) {
                        m2.e("MicroMsg.Label.ContactLabelEditUI", "id is not integer type:%s", str4 + "");
                        iIntValue = -1;
                    }
                    if (iIntValue != -1) {
                        h3 h3VarG1 = kz2.r.aa().G1(str4);
                        if (h3VarG1 == null) {
                            h3VarG1 = new h3();
                        }
                        h3VarG1.field_labelID = iIntValue;
                        h3VarG1.field_labelName = str5;
                        h3VarG1.field_labelPYFull = k.a(str5);
                        h3VarG1.field_labelPYShort = k.b(str5);
                        kz2.r.aa().update(h3VarG1, "labelID");
                    } else {
                        Q6();
                    }
                    O6();
                    break;
                }
            case 638:
                if (i16 != 0 || i17 != 0) {
                    Q6();
                    break;
                } else {
                    P6();
                    if (q3Var != null) {
                        q3Var.sendEmptyMessageDelayed(6002, 300L);
                        break;
                    }
                }
                break;
        }
    }
}
