package com.tencent.mm.plugin.label.ui;

import android.app.ProgressDialog;
import android.content.ContentValues;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h3;
import com.tencent.mm.storage.l3;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.MMEditText;
import g61.c;
import gl.d2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kz2.b;
import kz2.r;
import lq1.v;
import lt4.c1;
import lt4.d0;
import nt0.kc;
import nt0.n8;
import nz2.a;
import nz2.e;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;
import oz2.n2;
import oz2.o2;
import oz2.p2;
import oz2.q2;
import ph5.n0;
import ph5.p0;
import qz2.k;
import r53.i3;
import rg0.j1;
import sz2.m;
import tw4.e1;
import wq4.fj6;
import wq4.u3;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/label/ui/ContactLabelRecommendUI;", "Lcom/tencent/mm/plugin/profile/half_screen/BaseRemarkUI;", "Landroid/view/View;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ContactLabelRecommendUI extends BaseRemarkUI<View> implements u0 {

    /* renamed from: u, reason: collision with root package name */
    public boolean f134785u;

    /* renamed from: v, reason: collision with root package name */
    public String f134786v;

    /* renamed from: w, reason: collision with root package name */
    public String f134787w;

    /* renamed from: y, reason: collision with root package name */
    public ProgressDialog f134789y;

    /* renamed from: r, reason: collision with root package name */
    public final g f134782r = h.a(new n2(this));

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f134783s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f134784t = new ArrayList();

    /* renamed from: x, reason: collision with root package name */
    public final g f134788x = h.a(new q2(this));

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean M6() {
        ArrayList arrayList = W6().f341204d;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f134783s;
        if (size != arrayList2.size()) {
            return true;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (!arrayList.contains((String) it.next())) {
                return true;
            }
        }
        m2.j("MicroMsg.Label.ContactLabelRecommendUI", "no change", null);
        return false;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public View O6(String username, d3 contact) {
        o.g(username, "username");
        o.g(contact, "contact");
        return ad.b(this).inflate(R.layout.e1a, (ViewGroup) null);
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean Q6(d3 d3Var) {
        List listT = n0.T(W6().f341204d);
        m2.j("MicroMsg.Label.ContactLabelRecommendUI", "[doAddLabelAndSaveLabel]: " + listT, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = W6().f341208h.iterator();
        while (it.hasNext()) {
            h3 h3Var = (h3) it.next();
            String str = h3Var.field_labelName;
            if (str == null) {
                str = "";
            }
            if (((ArrayList) listT).contains(str)) {
                arrayList.add(h3Var.field_labelName);
            }
        }
        m2.j("MicroMsg.Label.ContactLabelRecommendUI", "temp Label " + arrayList.size() + " need to add: " + arrayList, null);
        if (!(!arrayList.isEmpty())) {
            T6();
            return false;
        }
        this.f134789y = e1.P(this, getString(R.string.f46545yv), getString(R.string.g9k), true, true, p2.f323400d);
        n8.e().g(new a(arrayList));
        return false;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public long R6() {
        return 4L;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public int S6() {
        return R.string.mbk;
    }

    public final boolean T6() {
        ArrayList arrayList = W6().f341204d;
        m2.j("MicroMsg.Label.ContactLabelRecommendUI", "do save labels: " + arrayList, null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!this.f134783s.contains(str)) {
                arrayList2.add(str);
            }
        }
        m2.j("MicroMsg.Label.ContactLabelRecommendUI", "newAttached: " + arrayList2, null);
        long jC = kc.c();
        l3 l3VarAa = r.aa();
        if (l3VarAa != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("lastUseTime", Long.valueOf(jC));
            c1 c1VarJ = d2.f248857n.j(contentValues);
            c1VarJ.f300459c = d2.f248859p.l(arrayList2).d(d2.f248861r.i(0));
            c1VarJ.a().f(l3VarAa.f183596d);
        }
        m2.j("MicroMsg.Label.ContactLabelRecommendUI", "lastUseTime=" + jC + ", newAttached: " + arrayList2, null);
        String strM1 = "";
        if (this.f134785u) {
            v9 v9VarG0 = ((x9) ((u1) ((i3) j1.s(i3.class))).Ra()).G0(this.f134786v);
            String strH = ((b) lz2.a.a()).h(arrayList);
            if (x8.K0(strH)) {
                v9VarG0.field_contactLabels = "";
                ((x9) ((u1) ((i3) j1.s(i3.class))).Ra()).replace(v9VarG0);
            } else {
                v9VarG0.field_contactLabels = strH;
                if (x8.K0(v9VarG0.field_encryptUsername)) {
                    v9VarG0.field_encryptUsername = this.f134786v;
                }
                ((x9) ((u1) ((i3) j1.s(i3.class))).Ra()).replace(v9VarG0);
            }
            U6();
            return true;
        }
        if (!arrayList.isEmpty()) {
            l3 l3VarAa2 = r.aa();
            strM1 = l3VarAa2 != null ? l3VarAa2.M1(arrayList) : null;
        }
        if (strM1 == null || this.f134786v == null) {
            return false;
        }
        m2.j("MicroMsg.Label.ContactLabelRecommendUI", "modify ContactLabel: userName=" + this.f134786v + " LabelIds=" + strM1, null);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f134786v, true);
        if (d3VarN != null) {
            d3VarN.H1(strM1);
            ((u1) ((i3) j1.s(i3.class))).fa().o0(this.f134786v, d3VarN);
            new UpdateSearchIndexAtOnceEvent().e();
        }
        LinkedList linkedList = new LinkedList();
        fj6 fj6Var = new fj6();
        fj6Var.f399125e = strM1;
        fj6Var.f399124d = this.f134786v;
        linkedList.add(fj6Var);
        n8.e().g(new e(linkedList));
        this.f134789y = e1.P(this, getString(R.string.f46545yv), getString(R.string.g9k), true, true, p2.f323400d);
        return true;
    }

    public final void U6() {
        Intent intent = new Intent();
        if (M6()) {
            intent.putExtra("hasLableChange", true);
        } else {
            intent.putExtra("hasLableChange", false);
        }
        ArrayList arrayList = W6().f341204d;
        intent.putExtra("result_label_id_list", arrayList);
        ArrayList<String> selectTagList = ((qz2.r) component(qz2.r.class)).B3().getSelectTagList();
        intent.putExtra("recommend_label_adopt_count", selectTagList != null ? Integer.valueOf(selectTagList.size()) : null);
        m2.j("MicroMsg.Label.ContactLabelRecommendUI", "finishWithSelectedLabels " + arrayList, null);
        setResult(-1, intent);
        finish();
    }

    public final MMEditText V6() {
        Object value = ((n) this.f134782r).getValue();
        o.f(value, "getValue(...)");
        return (MMEditText) value;
    }

    public final k W6() {
        return (k) ((n) this.f134788x).getValue();
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        List listT;
        super.onCreate(bundle);
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("label_str_list");
        if (stringArrayListExtra != null) {
            m2.j("MicroMsg.Label.ContactLabelRecommendUI", "originalList: " + stringArrayListExtra, null);
            l3 l3VarAa = r.aa();
            if (l3VarAa != null) {
                ArrayList arrayList = new ArrayList();
                if (!stringArrayListExtra.isEmpty()) {
                    d0 d0VarH = d2.f248857n.h(d2.f248858o);
                    d0VarH.f300465d = d2.f248859p.l(stringArrayListExtra);
                    Iterator it = ((ArrayList) d0VarH.a().l(l3VarAa.f183596d)).iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        try {
                            arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                        } catch (NumberFormatException e16) {
                            m2.e("MicroMsg.Label.ContactLabelStorage", "Invalid label ID format: " + str, e16);
                        }
                    }
                }
                listT = n0.T(arrayList);
            } else {
                listT = p0.f327427d;
            }
            m2.j("MicroMsg.Label.ContactLabelRecommendUI", "original ids: " + listT, null);
            ArrayList arrayList2 = this.f134783s;
            arrayList2.addAll(stringArrayListExtra);
            ArrayList arrayList3 = this.f134784t;
            arrayList3.addAll(listT);
            if (arrayList3.size() != arrayList2.size()) {
                m2.s("MicroMsg.Label.ContactLabelRecommendUI", "originalList: " + stringArrayListExtra.size() + ", idList: " + listT.size() + ", may have some temporary label", null);
            }
            k kVarW6 = W6();
            kVarW6.getClass();
            kVarW6.f341204d.addAll(n0.T(stringArrayListExtra));
            kVarW6.f341205e.addAll(listT);
            kVarW6.C3();
        }
        this.f134786v = getIntent().getStringExtra("label_username");
        this.f134785u = getIntent().getBooleanExtra("is_stranger", false);
        this.f134787w = getIntent().getStringExtra("Contact_ReportSessionId");
        m2.j("MicroMsg.Label.ContactLabelRecommendUI", "mUserName: " + this.f134786v + ", mIsStranger: " + this.f134785u, null);
        v vVar = (v) bv4.n0.c(v.class);
        if (vVar != null) {
            ((kq1.a) vVar).lc("view_exp", ph5.c1.j(new l("note_sid", this.f134787w), new l("add_username", this.f134786v)), 33926);
        }
        kq1.a aVar = (kq1.a) ((v) bv4.n0.c(v.class));
        aVar.Wc(V6());
        aVar.Wd(V6(), "view_id", "tag_search_input");
        aVar.Wd(V6(), "note_sid", this.f134787w);
        aVar.Wd(V6(), "add_username", this.f134786v);
        aVar.ae(V6(), 8, 33926);
        onChange();
        k kVarW62 = W6();
        o2 o2Var = new o2(this);
        kVarW62.getClass();
        kVarW62.f341209i = o2Var;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        n8.e().s(638, this);
        n8.e().s(c.CTRL_INDEX, this);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        n8.e().a(638, this);
        n8.e().a(c.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        StringBuilder sb6 = new StringBuilder("onSceneEnd: ");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(i17);
        sb6.append(", ");
        sb6.append(str);
        sb6.append(", scene=");
        sb6.append(n1Var != null ? Integer.valueOf(n1Var.getType()) : null);
        m2.j("MicroMsg.Label.ContactLabelRecommendUI", sb6.toString(), null);
        if (n1Var instanceof a) {
            if (i16 == 0 && i17 == 0) {
                m2.j("MicroMsg.Label.ContactLabelRecommendUI", "add temp label success: " + ((u3) ((a) n1Var).f315581d.f66621b.f66604a).f411270d, null);
                T6();
                return;
            }
            m2.j("MicroMsg.Label.ContactLabelRecommendUI", "add temp label failed", null);
            ProgressDialog progressDialog = this.f134789y;
            if (progressDialog != null && progressDialog.isShowing()) {
                progressDialog.dismiss();
            }
            e1.r(this, getString(R.string.f46361tn), null);
            return;
        }
        if (n1Var instanceof e) {
            ProgressDialog progressDialog2 = this.f134789y;
            if (progressDialog2 != null && progressDialog2.isShowing()) {
                progressDialog2.dismiss();
            }
            if (i16 == 0 && i17 == 0) {
                m2.j("MicroMsg.Label.ContactLabelRecommendUI", "modify contact label success", null);
                U6();
            } else {
                m2.j("MicroMsg.Label.ContactLabelRecommendUI", "modify contact label failed", null);
                e1.r(this, getString(R.string.f46361tn), null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(k.class);
        set.add(m.class);
        List list = k.f341203p;
        Iterator it = k.f341203p.iterator();
        while (it.hasNext()) {
            set.add((Class) it.next());
        }
    }
}
