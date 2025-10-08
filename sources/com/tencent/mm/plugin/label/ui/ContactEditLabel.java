package com.tencent.mm.plugin.label.ui;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.SelectMemberScrollBar;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h3;
import com.tencent.mm.storage.l3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.contact.item.d;
import com.tencent.mm.ui.contact.item.u;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.xa;
import g61.c;
import ht4.x0;
import ht4.y0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kz2.n;
import kz2.r;
import nt0.b2;
import nt0.n8;
import nt0.w1;
import nz2.a;
import nz2.e;
import nz2.f;
import oz2.a0;
import oz2.d0;
import oz2.e0;
import oz2.f0;
import oz2.h0;
import oz2.j0;
import oz2.k0;
import oz2.l0;
import oz2.m0;
import oz2.n0;
import oz2.o0;
import oz2.p0;
import oz2.y;
import oz2.z;
import r53.i3;
import rg0.j1;
import tw4.e1;
import wk5.i0;
import wq4.fj6;
import wq4.u3;
import wq4.yu3;
import yy0.k;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/label/ui/ContactEditLabel;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/ui/contact/k4;", "Lht4/x0;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "oz2/y", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ContactEditLabel extends MMActivity implements k4, x0, u0 {
    public ListView A;
    public y B;
    public int C;
    public int D;
    public EditText E;

    /* renamed from: h */
    public String f134719h;

    /* renamed from: i */
    public String f134720i;

    /* renamed from: m */
    public String f134721m;

    /* renamed from: n */
    public h3 f134722n;

    /* renamed from: o */
    public boolean f134723o;

    /* renamed from: p */
    public String f134724p;

    /* renamed from: w */
    public ProgressDialog f134731w;

    /* renamed from: x */
    public String f134732x;

    /* renamed from: y */
    public boolean f134733y;

    /* renamed from: e */
    public final String f134716e = "MicroMsg.Label.ContactEditLabel";

    /* renamed from: f */
    public final int f134717f = TXLiteAVCode.WARNING_AUDIO_RECORDING_WRITE_FAIL;

    /* renamed from: g */
    public final int f134718g = TXLiteAVCode.WARNING_IGNORE_UPSTREAM_FOR_AUDIENCE;

    /* renamed from: q */
    public boolean f134725q = true;

    /* renamed from: r */
    public ArrayList f134726r = new ArrayList();

    /* renamed from: s */
    public ArrayList f134727s = new ArrayList();

    /* renamed from: t */
    public final HashSet f134728t = new HashSet();

    /* renamed from: u */
    public final HashSet f134729u = new HashSet();

    /* renamed from: v */
    public final HashSet f134730v = new HashSet();

    /* renamed from: z */
    public final String f134734z = "intent_status_mgr";
    public final q3 F = new l0(this, Looper.getMainLooper());

    public static final void K6(ContactEditLabel contactEditLabel) {
        m2.j(contactEditLabel.f134716e, "cpan[saveLabelChange]", null);
        String string = contactEditLabel.getString(R.string.g9k);
        o.f(string, "getString(...)");
        contactEditLabel.f134731w = e1.P(contactEditLabel, contactEditLabel.getString(R.string.yv), string, true, true, n0.f323375d);
        String str = contactEditLabel.f134720i;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        contactEditLabel.f134720i = str;
        int length = str.length() - 1;
        int i16 = 0;
        boolean z17 = false;
        while (i16 <= length) {
            boolean z18 = o.i(str.charAt(!z17 ? i16 : length), 32) <= 0;
            if (z17) {
                if (!z18) {
                    break;
                } else {
                    length--;
                }
            } else if (z18) {
                i16++;
            } else {
                z17 = true;
            }
        }
        String string2 = str.subSequence(i16, length + 1).toString();
        contactEditLabel.f134720i = string2;
        boolean zK0 = x8.K0(string2);
        m0 m0Var = m0.f323365d;
        if (zK0) {
            contactEditLabel.hideLoading();
            e1.s(contactEditLabel, contactEditLabel.getString(R.string.g96), "", m0Var);
            return;
        }
        if (com.tencent.mm.ui.tools.q3.f(contactEditLabel.f134720i) > 36) {
            contactEditLabel.hideLoading();
            String string3 = contactEditLabel.getString(R.string.cy);
            o.f(string3, "getString(...)");
            String str2 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(com.tencent.mm.ui.tools.q3.b(36, ""))}, 1));
            o.f(str2, "format(...)");
            e1.s(contactEditLabel, str2, "", m0Var);
            return;
        }
        o.d(contactEditLabel.f134720i);
        if (!(!x8.K0(r.aa().K1(r0))) || !contactEditLabel.f134725q) {
            o.d(contactEditLabel.f134720i);
            if (!(!x8.K0(r.aa().K1(r0))) || x8.K0(contactEditLabel.f134719h) || o.b(contactEditLabel.f134719h, contactEditLabel.f134720i)) {
                h3 h3VarG1 = r.aa().G1(contactEditLabel.f134721m);
                if (contactEditLabel.f134725q || h3VarG1.field_isTemporary) {
                    String str3 = contactEditLabel.f134720i;
                    o.d(str3);
                    n8.e().g(new a(str3));
                    return;
                } else {
                    int iO = x8.O(contactEditLabel.f134721m, 0);
                    String str4 = contactEditLabel.f134720i;
                    o.d(str4);
                    n8.e().g(new f(iO, str4));
                    return;
                }
            }
        }
        contactEditLabel.hideLoading();
        e1.s(contactEditLabel, contactEditLabel.getString(R.string.cu), "", m0Var);
    }

    public final void L6() {
        Object[] objArr = new Object[2];
        HashSet hashSet = this.f134728t;
        objArr[0] = Integer.valueOf(hashSet != null ? hashSet.size() : 0);
        HashSet hashSet2 = this.f134730v;
        objArr[1] = Integer.valueOf(hashSet2 != null ? hashSet2.size() : 0);
        String str = this.f134716e;
        m2.j(str, "cpan[doUpdateContactList] addcount:%d,delcount:%d", objArr);
        LinkedList linkedList = new LinkedList();
        if (hashSet != null && hashSet.size() > 0) {
            hashSet.size();
            Iterator it = hashSet.iterator();
            o.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                o.e(next, "null cannot be cast to non-null type kotlin.String");
                d3 d3VarN = ((o3) n8.b().r()).n((String) next, true);
                String strK0 = d3VarN.K0();
                String strB = n.b(strK0, this.f134721m);
                m2.j(str, "labels:%s mixLabelIds:%s", strK0, strB);
                if (!i0.n(strB, strK0, true)) {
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
            o.f(it5, "iterator(...)");
            while (it5.hasNext()) {
                Object next2 = it5.next();
                o.e(next2, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) next2;
                String strK02 = ((o3) n8.b().r()).n(str2, true).K0();
                String strC = n.c(strK02, this.f134721m);
                m2.j(str, "username:%s labels:%s mixLabelIds:%s", str2, strK02, strC);
                if (!i0.n(strC, strK02, true)) {
                    fj6 fj6Var2 = new fj6();
                    fj6Var2.f399124d = str2;
                    fj6Var2.f399125e = strC;
                    linkedList.add(fj6Var2);
                }
            }
        }
        if (linkedList.size() > 0) {
            n8.e().g(new e(linkedList));
        } else {
            M6();
        }
    }

    @Override // com.tencent.mm.ui.contact.k4
    public ListView M3() {
        ListView listView = this.A;
        if (listView != null) {
            return listView;
        }
        o.o("listView");
        throw null;
    }

    public final void M6() {
        String str = this.f134716e;
        m2.j(str, "cpan[savaSuccess]", null);
        hideLoading();
        HashSet hashSet = this.f134728t;
        int size = hashSet != null ? hashSet.size() : 0;
        HashSet hashSet2 = this.f134730v;
        int size2 = hashSet2 != null ? hashSet2.size() : 0;
        m2.j(str, "cpan[doUpdateContactList]addnum:%d", Integer.valueOf(size));
        if (size > 0) {
            int size3 = this.f134729u.size();
            int iMax = Math.max(0, size - size3);
            g0 g0Var = g0.INSTANCE;
            Object[] objArr = new Object[7];
            objArr[0] = w1.s();
            objArr[1] = 0;
            objArr[2] = 0;
            objArr[3] = Integer.valueOf(size);
            objArr[4] = Integer.valueOf(this.f134723o ? 1 : 2);
            objArr[5] = Integer.valueOf(size3);
            objArr[6] = Integer.valueOf(iMax);
            g0Var.c(11220, objArr);
        }
        if (this.f134725q) {
            Intent intent = getIntent();
            intent.putExtra("k_sns_label_add_label", this.f134720i);
            intent.putStringArrayListExtra("k_sns_label_add_label_usernames", new ArrayList<>(hashSet));
            setResult(0, intent);
            if (this.f134733y) {
                g0.INSTANCE.c(16097, 1, 1, 2);
            } else {
                g0.INSTANCE.c(16097, 1, 1, 3);
            }
        } else {
            if (size > 0) {
                if (this.f134733y) {
                    g0.INSTANCE.c(16097, 1, 3, 2);
                } else {
                    g0.INSTANCE.c(16097, 1, 3, 3);
                }
            }
            if (size2 > 0) {
                if (this.f134733y) {
                    g0.INSTANCE.c(16097, 1, 4, 2);
                } else {
                    g0.INSTANCE.c(16097, 1, 4, 3);
                }
            }
            setResult(0);
        }
        finish();
    }

    public final void N6() {
        m2.j(this.f134716e, "cpan[saveFailed]", null);
        hideLoading();
        e1.s(this, getString(R.string.cv), "", m0.f323365d);
    }

    @Override // com.tencent.mm.ui.contact.k4
    public String P5(d dVar) {
        return null;
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        y yVar = this.B;
        if (yVar != null) {
            yVar.s();
        } else {
            o.o("adapter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.contact.k4
    public Activity getActivity() {
        return this;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c8j;
    }

    public final void hideLoading() {
        ProgressDialog progressDialog = this.f134731w;
        if (progressDialog != null) {
            o.d(progressDialog);
            if (progressDialog.isShowing()) {
                ProgressDialog progressDialog2 = this.f134731w;
                o.d(progressDialog2);
                progressDialog2.dismiss();
            }
        }
    }

    @Override // com.tencent.mm.ui.contact.k4
    public boolean m5(d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        Object[] objArr = {Integer.valueOf(i16), Integer.valueOf(i17)};
        String str = this.f134716e;
        m2.j(str, "cpan[onActivityResult] requestCode:%d resultCode:%d", objArr);
        if (i17 == -1 && i16 == this.f134717f) {
            o.d(intent);
            String stringExtra = intent.getStringExtra("Select_Contact");
            boolean booleanExtra = intent.getBooleanExtra("Is_Chatroom", false);
            m2.j(str, "cpan[onActivityResult] %s", stringExtra + "");
            if (x8.K0(stringExtra)) {
                return;
            }
            o.d(stringExtra);
            ArrayList arrayListP1 = x8.P1((String[]) wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null).toArray(new String[0]));
            if (arrayListP1 != null && arrayListP1.size() > 0) {
                int size = arrayListP1.size();
                for (int i18 = 0; i18 < size; i18++) {
                    String str2 = (String) arrayListP1.get(i18);
                    if (!x8.K0(str2)) {
                        if (!b2.H(str2) || this.f134726r.contains(str2) || o.b(str2, this.f134732x)) {
                            m2.j(str, "dz[getIntent] %s is no friend or is user self and just filter", str2);
                        } else {
                            this.f134726r.add(str2);
                            ArrayList arrayList = this.f134727s;
                            if (arrayList != null && !arrayList.contains(arrayListP1.get(i18))) {
                                this.f134728t.add(str2);
                            }
                            if (booleanExtra) {
                                this.f134729u.add(str2);
                            }
                            HashSet hashSet = this.f134730v;
                            if (hashSet != null && hashSet.contains(str2)) {
                                hashSet.remove(str2);
                            }
                        }
                    }
                }
                if (!x8.K0(this.f134720i)) {
                    enableOptionMenu(true);
                }
            }
            q3 q3Var = this.F;
            if (q3Var != null) {
                q3Var.sendEmptyMessage(TXLiteAVCode.WARNING_IGNORE_UPSTREAM_FOR_AUDIENCE);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        HashSet hashSet;
        HashSet hashSet2;
        if ((!x8.K0(this.f134720i) && !o.b(this.f134720i, this.f134719h)) || (((hashSet = this.f134728t) != null && hashSet.size() > 0) || ((hashSet2 = this.f134730v) != null && hashSet2.size() > 0))) {
            e1.z(this, getString(R.string.i8_), "", getString(R.string.apf), getString(R.string.api), new o0(this), new p0(this));
        } else {
            setResult(0);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f134732x = w1.s();
        this.f134721m = getIntent().getStringExtra("label_id");
        String stringExtra = getIntent().getStringExtra("label_name");
        this.f134719h = stringExtra;
        if (stringExtra == null || o.b(stringExtra, "")) {
            this.f134719h = " ";
        }
        String stringExtra2 = getIntent().getStringExtra("label_name");
        this.f134720i = stringExtra2;
        if (stringExtra2 == null || o.b(stringExtra2, "")) {
            this.f134720i = " ";
        }
        this.f134723o = getIntent().getBooleanExtra("Is_Chatroom", false);
        String stringExtra3 = getIntent().getStringExtra("label_source");
        this.f134733y = stringExtra3 != null && i0.o(stringExtra3, "label_source_Address", false, 2, null);
        getIntent().getBooleanExtra("is_show_delete", true);
        String stringExtra4 = getIntent().getStringExtra("Select_Contact");
        if (!x8.K0(stringExtra4)) {
            o.d(stringExtra4);
            ArrayList arrayListP1 = x8.P1((String[]) wk5.n0.b0(stringExtra4, new String[]{","}, false, 0, 6, null).toArray(new String[0]));
            this.f134726r = new ArrayList();
            if (arrayListP1 != null && arrayListP1.size() > 0) {
                int size = arrayListP1.size();
                for (int i16 = 0; i16 < size; i16++) {
                    String str = (String) arrayListP1.get(i16);
                    if (!x8.K0(str)) {
                        if (!b2.H(str) || this.f134726r.contains(str) || o.b(str, this.f134732x)) {
                            m2.j(this.f134716e, "dz[getIntent] %s is no friend or is user self and just filter", str);
                        } else {
                            this.f134726r.add(str);
                            this.f134728t.add(str);
                            if (this.f134723o) {
                                this.f134729u.add(str);
                            }
                        }
                    }
                }
            }
        }
        n8.e().a(c.CTRL_INDEX, this);
        n8.e().a(637, this);
        n8.e().a(638, this);
        j1.e().j(new k0(this));
        if (x8.K0(this.f134721m)) {
            this.f134725q = true;
            this.f134724p = getString(R.string.hl2);
        } else {
            this.f134725q = false;
            this.f134722n = r.aa().G1(this.f134721m);
            this.f134724p = getString(R.string.hl1);
        }
        setMMTitle(this.f134724p);
        View viewFindViewById = findViewById(R.id.jf5);
        o.f(viewFindViewById, "findViewById(...)");
        this.A = (ListView) viewFindViewById;
        setToTop(new z(this));
        View viewFindViewById2 = findViewById(R.id.dfx);
        o.f(viewFindViewById2, "findViewById(...)");
        ((TextView) viewFindViewById2).setVisibility(8);
        this.B = new y(this, this);
        if (getIntent().getBooleanExtra(this.f134734z, false)) {
            y yVar = this.B;
            if (yVar == null) {
                o.o("adapter");
                throw null;
            }
            yVar.f194114f = true;
        }
        View viewFindViewById3 = findViewById(R.id.jiq);
        o.f(viewFindViewById3, "findViewById(...)");
        ((LinearLayout) viewFindViewById3).setVisibility(8);
        ListView listView = this.A;
        if (listView == null) {
            o.o("listView");
            throw null;
        }
        listView.setOnItemClickListener(new a0(this));
        ListView listView2 = this.A;
        if (listView2 == null) {
            o.o("listView");
            throw null;
        }
        listView2.setOnItemLongClickListener(new d0(this));
        ListView listView3 = this.A;
        if (listView3 == null) {
            o.o("listView");
            throw null;
        }
        listView3.setOnTouchListener(new e0(this));
        ListView listView4 = this.A;
        if (listView4 == null) {
            o.o("listView");
            throw null;
        }
        y yVar2 = this.B;
        if (yVar2 == null) {
            o.o("adapter");
            throw null;
        }
        listView4.setAdapter((ListAdapter) yVar2);
        View viewFindViewById4 = findViewById(R.id.jft);
        o.f(viewFindViewById4, "findViewById(...)");
        ((SelectMemberScrollBar) viewFindViewById4).setOnScrollBarTouchListener(new f0(this));
        View viewFindViewById5 = findViewById(R.id.mjh);
        o.f(viewFindViewById5, "findViewById(...)");
        EditText editText = (EditText) viewFindViewById5;
        this.E = editText;
        editText.addTextChangedListener(new h0(this));
        setBackBtn(new oz2.i0(this));
        addTextOptionMenu(0, getString(R.string.bm0), new j0(this), null, xa.GREEN);
        ((u1) ((i3) j1.s(i3.class))).fa().a(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((u1) ((i3) j1.s(i3.class))).fa().e(this);
        n8.e().s(c.CTRL_INDEX, this);
        n8.e().s(637, this);
        n8.e().s(638, this);
        y yVar = this.B;
        if (yVar == null) {
            o.o("adapter");
            throw null;
        }
        yVar.k();
        this.F.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        n8.e().s(636, this);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        n8.e().a(636, this);
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws NumberFormatException {
        int iIntValue;
        Object[] objArr = {Integer.valueOf(i16), Integer.valueOf(i17), str};
        String str2 = this.f134716e;
        m2.j(str2, "cpan[onSceneEnd]errType:%d errCode:%d errMsg:%s", objArr);
        o.d(n1Var);
        int type = n1Var.getType();
        q3 q3Var = this.F;
        switch (type) {
            case c.CTRL_INDEX /* 635 */:
                if (i16 != 0 || i17 != 0) {
                    N6();
                    break;
                } else {
                    u3 u3Var = (u3) ((a) n1Var).f315581d.f66621b.f66604a;
                    o.f(u3Var, "getResponse(...)");
                    LinkedList LabelPairList = u3Var.f411271e;
                    o.f(LabelPairList, "LabelPairList");
                    if (LabelPairList.size() <= 0) {
                        N6();
                        break;
                    } else {
                        Object obj = LabelPairList.get(0);
                        o.f(obj, "get(...)");
                        yu3 yu3Var = (yu3) obj;
                        m2.j(str2, "cpan[onSceneEnd] add label pair.LabelID:%s pair.LabelName:%s", yu3Var.f415539e + "", yu3Var.f415538d);
                        this.f134721m = yu3Var.f415539e + "";
                        L6();
                        break;
                    }
                }
            case 636:
                m0 m0Var = m0.f323365d;
                if (i16 != 0 || i17 != 0) {
                    m2.s(str2, "cpan[onSceneEnd] delete fail.", null);
                    e1.s(this, getString(R.string.bo5), "", m0Var);
                    break;
                } else {
                    h3 h3Var = this.f134722n;
                    l3 l3VarAa = r.aa();
                    o.d(h3Var);
                    if (l3VarAa.delete(h3Var, "labelID")) {
                        setResult(-1);
                        finish();
                    } else {
                        m2.s(str2, "cpan[doDeleteContactLabel] fail.", null);
                        e1.s(this, getString(R.string.bo5), "", m0Var);
                    }
                    if (q3Var != null) {
                        q3Var.sendEmptyMessageDelayed(6002, 300L);
                        break;
                    }
                }
                break;
            case 637:
                if (i16 != 0 || i17 != 0) {
                    N6();
                    break;
                } else {
                    String str3 = this.f134721m;
                    String str4 = this.f134720i;
                    m2.j(str2, "cpan[doInsertOrUpdateLable]", null);
                    try {
                        o.d(str3);
                        Integer numValueOf = Integer.valueOf(str3);
                        o.f(numValueOf, "valueOf(...)");
                        iIntValue = numValueOf.intValue();
                    } catch (Exception unused) {
                        m2.e(str2, "id is not integer type:%s", str3 + "");
                        iIntValue = -1;
                    }
                    if (iIntValue != -1) {
                        h3 h3VarG1 = r.aa().G1(str3);
                        if (h3VarG1 == null) {
                            h3VarG1 = new h3();
                        }
                        h3VarG1.field_labelID = iIntValue;
                        h3VarG1.field_labelName = str4;
                        h3VarG1.field_labelPYFull = k.a(str4);
                        h3VarG1.field_labelPYShort = k.b(str4);
                        r.aa().update(h3VarG1, "labelID");
                    } else {
                        N6();
                    }
                    L6();
                    break;
                }
            case 638:
                if (i16 != 0 || i17 != 0) {
                    N6();
                    break;
                } else {
                    M6();
                    if (q3Var != null) {
                        q3Var.sendEmptyMessageDelayed(6002, 300L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.tencent.mm.ui.contact.k4
    public boolean t4(d dVar) {
        if (!(dVar instanceof u)) {
            return false;
        }
        y yVar = this.B;
        if (yVar != null) {
            return yVar.f323481r.contains(((u) dVar).f193896y);
        }
        o.o("adapter");
        throw null;
    }
}
