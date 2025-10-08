package com.tencent.mm.plugin.sns.ui.visiblerange;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import bv4.n0;
import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.audio.a0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.model.j4;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.x6;
import com.tencent.mm.plugin.sns.ui.xi;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.listview.AnimatedExpandableListView;
import com.tencent.mm.ui.xa;
import iw1.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import lz2.a;
import p04.b;
import p04.c;
import p04.d;
import p04.e;
import p04.f;
import p04.g;
import p04.h;
import p04.i;
import p04.j;
import p04.k;
import p04.l;
import p04.m;
import p04.o;
import p04.p;
import rg0.j1;
import tw4.e1;

/* loaded from: classes10.dex */
public abstract class BaseSelectVisibleRangeUI extends MMActivity {
    public static final /* synthetic */ int E = 0;
    public p A;
    public m B;
    public ArrayList C;
    public int D;

    /* renamed from: f, reason: collision with root package name */
    public AnimatedExpandableListView f160809f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f160810g;

    /* renamed from: r, reason: collision with root package name */
    public xi f160818r;

    /* renamed from: s, reason: collision with root package name */
    public o f160819s;

    /* renamed from: t, reason: collision with root package name */
    public int f160820t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f160821u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f160822v;

    /* renamed from: w, reason: collision with root package name */
    public int f160823w;

    /* renamed from: x, reason: collision with root package name */
    public r3 f160824x;

    /* renamed from: y, reason: collision with root package name */
    public String f160825y;

    /* renamed from: z, reason: collision with root package name */
    public ArrayList f160826z;

    /* renamed from: e, reason: collision with root package name */
    public final String f160808e = ",";

    /* renamed from: h, reason: collision with root package name */
    public String f160811h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f160812i = "";

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f160813m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public String f160814n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f160815o = "";

    /* renamed from: p, reason: collision with root package name */
    public boolean f160816p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f160817q = false;

    public BaseSelectVisibleRangeUI() {
        S6();
        this.f160820t = 0;
        this.f160821u = false;
        this.f160822v = false;
    }

    public static /* synthetic */ int K6(BaseSelectVisibleRangeUI baseSelectVisibleRangeUI) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        int i16 = baseSelectVisibleRangeUI.f160823w;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        return i16;
    }

    public static void L6(BaseSelectVisibleRangeUI baseSelectVisibleRangeUI) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        baseSelectVisibleRangeUI.getClass();
        SnsMethodCalculate.markStartTimeMs("handleTransformError", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        g0.INSTANCE.c(11455, "", "", 0, 0);
        SnsMethodCalculate.markStartTimeMs("RecordTagToLabelFailed", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        j1.i();
        int iIntValue = ((Integer) j1.u().d().l(335874, 0)).intValue() + 1;
        j1.i();
        j1.u().d().w(335874, Integer.valueOf(iIntValue));
        SnsMethodCalculate.markEndTimeMs("RecordTagToLabelFailed", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        baseSelectVisibleRangeUI.C = null;
        baseSelectVisibleRangeUI.f160822v = false;
        r3 r3Var = baseSelectVisibleRangeUI.f160824x;
        if (r3Var != null && r3Var.isShowing()) {
            baseSelectVisibleRangeUI.f160824x.dismiss();
        }
        e1.m(baseSelectVisibleRangeUI, baseSelectVisibleRangeUI.T6() > 1 ? R.string.f48986jc2 : R.string.f48987jc3, R.string.f46478x1, new b(baseSelectVisibleRangeUI));
        SnsMethodCalculate.markEndTimeMs("handleTransformError", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    public static void M6(BaseSelectVisibleRangeUI baseSelectVisibleRangeUI, int i16, ArrayList arrayList, String str, View view) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        baseSelectVisibleRangeUI.getClass();
        SnsMethodCalculate.markStartTimeMs("insertOrRemove", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        xi xiVar = baseSelectVisibleRangeUI.f160818r;
        if (xiVar == null || xiVar.f161658j != 1) {
            if (arrayList.contains(str)) {
                arrayList.remove(str);
                ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.drawable.f38060oo);
            } else {
                arrayList.add(str);
                if (i16 == 1) {
                    ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.raw.checkbox_selected);
                } else {
                    ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.raw.checkbox_selected_red);
                }
            }
        } else if (arrayList.contains(str)) {
            arrayList.remove(str);
            if (i16 == 1) {
                ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.raw.sight_list_checkbox_unselected);
            } else {
                ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.raw.sight_list_checkbox_unselected_red);
            }
        } else {
            arrayList.add(str);
            if (i16 == 1) {
                ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.raw.sight_list_checkbox_selected);
            } else {
                ((ImageView) view.findViewById(R.id.n9h)).setImageResource(R.raw.sight_list_checkbox_selected_red);
            }
        }
        SnsMethodCalculate.markEndTimeMs("insertOrRemove", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    public static /* synthetic */ ArrayList N6(BaseSelectVisibleRangeUI baseSelectVisibleRangeUI) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        ArrayList arrayList = baseSelectVisibleRangeUI.f160810g;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        return arrayList;
    }

    public static void O6(ArrayList arrayList) {
        SnsMethodCalculate.markStartTimeMs("checkLabelListValid", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        if (arrayList == null || arrayList.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("checkLabelListValid", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            List listJ = ((kz2.b) a.a()).j(str);
            if (listJ == null || listJ.isEmpty()) {
                m2.e("MicroMsg.BaseSelectVisibleRangeUI", "remove invalid lable:%s", str);
                it.remove();
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkLabelListValid", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    public x6 P6(Context context, o oVar) {
        SnsMethodCalculate.markStartTimeMs("createListAdapter", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        x6 x6Var = new x6(context, oVar);
        SnsMethodCalculate.markEndTimeMs("createListAdapter", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        return x6Var;
    }

    public abstract o Q6();

    public void R6(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("exit", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        setResult(-1, intent);
        finish();
        SnsMethodCalculate.markEndTimeMs("exit", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    public int S6() {
        SnsMethodCalculate.markStartTimeMs("getDefaultVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        SnsMethodCalculate.markEndTimeMs("getDefaultVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        return 0;
    }

    public final int T6() {
        SnsMethodCalculate.markStartTimeMs("getTagToLabelFailedTime", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        j1.i();
        int iIntValue = ((Integer) j1.u().d().l(335874, 0)).intValue();
        SnsMethodCalculate.markEndTimeMs("getTagToLabelFailedTime", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        return iIntValue;
    }

    public void U6() {
        SnsMethodCalculate.markStartTimeMs("goBack", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        SnsMethodCalculate.markStartTimeMs("isSelectChange", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        int i16 = this.f160819s.i(this.f160818r.f161659k);
        boolean z16 = true;
        if (this.f160818r.f161659k == this.f160820t ? (!this.f160819s.b(i16, 2) || (x8.c1(this.f160818r.f161662n, ",").equals(this.f160812i) && x8.c1(this.f160818r.f161664p, ",").equals(this.f160814n) && x8.c1(this.f160818r.f161666r, ",").equals(this.f160815o))) && (!this.f160819s.b(i16, 3) || (x8.c1(this.f160818r.f161663o, ",").equals(this.f160812i) && x8.c1(this.f160818r.f161665q, ",").equals(this.f160814n) && x8.c1(this.f160818r.f161667s, ",").equals(this.f160815o))) : (!this.f160819s.b(i16, 2) || (this.f160818r.f161662n.size() == 0 && this.f160818r.f161664p.size() == 0)) && ((!this.f160819s.b(i16, 3) || (this.f160818r.f161663o.size() == 0 && this.f160818r.f161665q.size() == 0)) && !this.f160819s.b(i16, 1) && !this.f160819s.b(i16, 0) && !this.f160819s.b(i16, 6) && !this.f160819s.b(i16, 4))) {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("isSelectChange", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        if (z16) {
            e1.J(this, true, getString(R.string.jbg), "", getString(R.string.jbf), getString(R.string.jbe), new k(this), new l(this));
        } else {
            V6();
        }
        SnsMethodCalculate.markEndTimeMs("goBack", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    public final void V6() {
        SnsMethodCalculate.markStartTimeMs("goBackWithStates", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        Intent intent = new Intent();
        intent.putExtra("Ktag_range_index", this.f160820t);
        if (this.f160819s.o(this.f160820t, 2) || this.f160819s.o(this.f160820t, 3)) {
            intent.putExtra("Klabel_name_list", this.f160811h);
            intent.putExtra("Kother_user_name_list", this.f160814n);
            intent.putExtra("Kchat_room_name_list", this.f160815o);
            intent.putExtra("Kexclude_all_friends", this.f160817q);
        }
        boolean zO = this.f160819s.o(this.f160820t, 2);
        ArrayList arrayList = this.f160813m;
        if (zO || this.f160819s.o(this.f160820t, 3)) {
            intent.putExtra("label_id", arrayList);
        }
        R6(intent);
        SnsMethodCalculate.markEndTimeMs("goBackWithStates", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    public void W6() {
        SnsMethodCalculate.markStartTimeMs("gotoSelectContact", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        m2.j("MicroMsg.BaseSelectVisibleRangeUI", "gotoSelectContact: ", null);
        Intent intent = new Intent();
        intent.putExtra("titile", getString(R.string.jbt));
        intent.putExtra("snsPostWhoCanSee", true);
        h5.e();
        intent.putExtra("list_attr", h5.g(h5.f193835k));
        if (this.f160819s.o(this.f160823w, 2)) {
            if (this.f160818r.f161664p.size() > 0) {
                intent.putExtra("already_select_contact", x8.c1(this.f160818r.f161664p, ","));
            }
        } else if (this.f160819s.o(this.f160823w, 3) && this.f160818r.f161665q.size() > 0) {
            intent.putExtra("already_select_contact", x8.c1(this.f160818r.f161665q, ","));
        }
        intent.putExtra("KBlockOpenImFav", true);
        intent.putExtra("without_openim", true);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", this.D);
        intent.putExtra("max_limit_num", Integer.MAX_VALUE);
        intent.putExtra("menu_label", is4.a.r(getContext(), R.string.f46323sk));
        oq4.l.v(this, ".ui.contact.SelectContactUI", intent, WearableStatusCodes.DATA_ITEM_TOO_LARGE);
        SnsMethodCalculate.markEndTimeMs("gotoSelectContact", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    public void X6() {
        SnsMethodCalculate.markStartTimeMs("gotoSelectLabel", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        m2.j("MicroMsg.BaseSelectVisibleRangeUI", "goto select group", null);
        Intent intent = new Intent();
        if (this.f160819s.o(this.f160823w, 2)) {
            intent.putStringArrayListExtra("label_id", this.f160818r.f161662n);
        } else if (this.f160819s.o(this.f160823w, 3)) {
            intent.putStringArrayListExtra("label_id", this.f160818r.f161663o);
        }
        intent.setClassName(this, "com.tencent.mm.plugin.label.ui.ContactLabelSelectUI");
        startActivityForResult(intent, WearableStatusCodes.ASSET_UNAVAILABLE);
        SnsMethodCalculate.markEndTimeMs("gotoSelectLabel", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    public boolean Y6(ExpandableListView expandableListView, View view, int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("handleOnGroupClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        if (j4.a() && getIntent().getBooleanExtra("Kis_with_together", false) && this.f160819s.b(i16, 1)) {
            r1 r1Var = new r1(this);
            r1Var.g(getString(R.string.jhr));
            r1Var.m(R.string.f46425vi);
            r1Var.o();
            SnsMethodCalculate.markEndTimeMs("handleOnGroupClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            return false;
        }
        int i17 = this.f160819s.i(this.f160818r.f161659k);
        int iN = this.f160819s.n(i16);
        if (!this.f160819s.p(this.f160818r.f161659k, iN)) {
            m2.j("MicroMsg.BaseSelectVisibleRangeUI", "onGroupClick: newState:%d failed, oldState:%d", Integer.valueOf(this.f160818r.f161659k), Integer.valueOf(iN));
            if (this.f160819s.o(iN, 2) || this.f160819s.o(iN, 3)) {
                this.f160809f.c(i16);
            }
            SnsMethodCalculate.markEndTimeMs("handleOnGroupClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            return false;
        }
        l0.f155111l0.b0(iN);
        m2.j("MicroMsg.BaseSelectVisibleRangeUI", "user click [previousGroup: %d    onGroupClick:%d]", Integer.valueOf(i17), Integer.valueOf(i16));
        if (!this.f160819s.b(i16, 2) && !this.f160819s.b(i16, 3)) {
            if (!this.f160819s.b(i16, 0) && !this.f160819s.b(i16, 1) && !this.f160819s.b(i16, 6)) {
                SnsMethodCalculate.markEndTimeMs("handleOnGroupClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                return false;
            }
            enableOptionMenu(true);
            if (this.f160819s.b(i17, 2) || this.f160819s.b(i17, 3)) {
                this.f160809f.c(i17);
            }
            this.f160818r.f161659k = iN;
            SnsMethodCalculate.markEndTimeMs("handleOnGroupClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            return false;
        }
        ArrayList arrayList = this.C;
        if (arrayList != null && arrayList.size() != 0 && T6() == 0) {
            this.f160823w = iN;
            SnsMethodCalculate.markStartTimeMs("showTransformDialog", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            e1.x(this, getString(R.string.f48989jc5), null, getString(R.string.f48988jc4), new i(this));
            SnsMethodCalculate.markEndTimeMs("showTransformDialog", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            m2.j("MicroMsg.BaseSelectVisibleRangeUI", "dz[previousGroup: need transform]", null);
            SnsMethodCalculate.markEndTimeMs("handleOnGroupClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            return true;
        }
        if (i17 != i16) {
            if (this.f160819s.b(i17, 2)) {
                this.f160809f.collapseGroup(this.f160819s.i(2));
                enableOptionMenu(Z6());
                if (TextUtils.isEmpty(this.f160814n)) {
                    this.f160814n = x8.c1(this.f160818r.f161664p, ",");
                }
            } else if (this.f160819s.b(i17, 3)) {
                this.f160809f.collapseGroup(this.f160819s.i(3));
                enableOptionMenu(a7());
                if (TextUtils.isEmpty(this.f160814n)) {
                    this.f160814n = x8.c1(this.f160818r.f161665q, ",");
                }
            } else if (this.f160819s.b(i17, 1) || this.f160819s.b(i17, 0) || this.f160819s.b(i17, 6) || this.f160819s.b(i17, 4)) {
                enableOptionMenu(Z6() || a7());
            }
            this.f160809f.post(new c(this, i16));
        } else if (this.f160809f.isGroupExpanded(i16)) {
            this.f160809f.c(i16);
        } else {
            this.f160809f.d(i16);
        }
        this.f160818r.f161659k = iN;
        SnsMethodCalculate.markEndTimeMs("handleOnGroupClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        return true;
    }

    public boolean Z6() {
        SnsMethodCalculate.markStartTimeMs("hasSelectExcludeData", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        boolean z16 = (this.f160818r.f161663o.isEmpty() && this.f160818r.f161665q.isEmpty() && !this.f160818r.f161653e) ? false : true;
        SnsMethodCalculate.markEndTimeMs("hasSelectExcludeData", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        return z16;
    }

    public boolean a7() {
        SnsMethodCalculate.markStartTimeMs("hasSelectIncludeData", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        boolean z16 = (this.f160818r.f161662n.isEmpty() && this.f160818r.f161664p.isEmpty()) ? false : true;
        SnsMethodCalculate.markEndTimeMs("hasSelectIncludeData", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        return z16;
    }

    public void b7() {
        SnsMethodCalculate.markStartTimeMs("hideProgressDialog", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        r3 r3Var = this.f160824x;
        if (r3Var != null && r3Var.isShowing()) {
            this.f160824x.dismiss();
        }
        SnsMethodCalculate.markEndTimeMs("hideProgressDialog", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    public void c7() {
        SnsMethodCalculate.markStartTimeMs("saveAndExit", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        p pVar = this.A;
        if (pVar == null || !pVar.u6()) {
            Intent intent = new Intent();
            if (this.f160819s.o(this.f160818r.f161659k, 2)) {
                this.f160814n = x8.c1(this.f160818r.f161664p, ",");
                this.f160815o = x8.c1(this.f160818r.f161666r, ",");
                O6(this.f160818r.f161662n);
                intent.putStringArrayListExtra("label_id", this.f160818r.f161662n);
                intent.putExtra("Klabel_name_list", ((SpannableStringBuilder) xi.k(this.f160818r.f161662n, false, -1)).toString());
                intent.putExtra("Kother_user_name_list", this.f160814n);
                intent.putExtra("Kchat_room_name_list", this.f160815o);
            } else if (this.f160819s.o(this.f160818r.f161659k, 3)) {
                this.f160814n = x8.c1(this.f160818r.f161665q, ",");
                this.f160815o = x8.c1(this.f160818r.f161667s, ",");
                O6(this.f160818r.f161663o);
                intent.putStringArrayListExtra("label_id", this.f160818r.f161663o);
                intent.putExtra("Klabel_name_list", ((SpannableStringBuilder) xi.k(this.f160818r.f161663o, false, -1)).toString());
                intent.putExtra("Kother_user_name_list", this.f160814n);
                intent.putExtra("Kchat_room_name_list", this.f160815o);
                intent.putExtra("Kexclude_all_friends", this.f160818r.f161653e);
            }
            intent.putExtra("Ktag_range_index", this.f160818r.f161659k);
            R6(intent);
        } else {
            m2.j("MicroMsg.BaseSelectVisibleRangeUI", "[saveAndExit] dynamicChangeVisibleRange result=%b", Boolean.valueOf(this.A.E3()));
        }
        SnsMethodCalculate.markEndTimeMs("saveAndExit", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    public void d7() {
        SnsMethodCalculate.markStartTimeMs("showProgressDialog", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        this.f160824x = e1.P(this, null, is4.a.r(getContext(), R.string.f48981jb3), false, true, null);
        SnsMethodCalculate.markEndTimeMs("showProgressDialog", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
            U6();
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            return true;
        }
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        return zDispatchKeyEvent;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        return R.layout.cs8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        boolean booleanExtra = getIntent().getBooleanExtra("KLabel_is_filter_private", false);
        this.f160809f = (AnimatedExpandableListView) findViewById(R.id.n9k);
        ArrayList arrayList = (ArrayList) ((kz2.b) a.a()).d();
        this.f160810g = arrayList;
        xi xiVar = this.f160818r;
        xiVar.f161661m = booleanExtra;
        xiVar.l(arrayList);
        AbsListView.LayoutParams layoutParams = new AbsListView.LayoutParams(-1, -2);
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.f36680hi);
        View view = new View(this);
        view.setLayoutParams(layoutParams);
        this.f160809f.addHeaderView(view);
        this.f160809f.setAdapter(this.f160818r);
        if (this.f160819s.o(this.f160818r.f161659k, 2)) {
            this.f160809f.expandGroup(this.f160819s.i(2));
        } else if (this.f160819s.o(this.f160818r.f161659k, 3)) {
            this.f160809f.expandGroup(this.f160819s.i(3));
        }
        this.f160809f.setOnGroupClickListener(new e(this));
        this.f160809f.setOnChildClickListener(new f(this));
        setBackBtn(new g(this));
        addTextOptionMenu(0, getString(R.string.jbc), new h(this), null, xa.GREEN);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String str;
        String str2;
        String str3;
        boolean z16;
        ArrayList<String> stringArrayListExtra;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.BaseSelectVisibleRangeUI", "requestCode:%d resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 == -1 && i16 == 4005) {
            ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("label_id");
            O6(stringArrayListExtra2);
            m2.j("MicroMsg.BaseSelectVisibleRangeUI", "onActivityResult select label back, mTempSelectGroup:%d, labels:%s", Integer.valueOf(this.f160823w), x8.c1(stringArrayListExtra2, ","));
            if (stringArrayListExtra2 != null) {
                if (this.f160819s.o(this.f160823w, 2)) {
                    this.f160818r.f161662n.clear();
                    this.f160818r.f161662n.addAll(stringArrayListExtra2);
                    enableOptionMenu(a7());
                } else if (this.f160819s.o(this.f160823w, 3)) {
                    this.f160818r.f161663o.clear();
                    this.f160818r.f161663o.addAll(stringArrayListExtra2);
                    this.f160818r.f161653e = false;
                    enableOptionMenu(Z6());
                } else {
                    z16 = false;
                    this.f160818r.notifyDataSetChanged();
                }
                z16 = true;
                this.f160818r.notifyDataSetChanged();
            } else {
                z16 = false;
            }
            if (z16 && (stringArrayListExtra = intent.getStringArrayListExtra("contact_select_label_id_list_from_search")) != null) {
                l0 l0Var = l0.f155111l0;
                int i18 = this.f160823w;
                l0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("addSearchLabelOfDynaLabel", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                Set setZ = l0Var.z(i18);
                if (setZ != null) {
                    setZ.addAll(stringArrayListExtra);
                }
                SnsMethodCalculate.markEndTimeMs("addSearchLabelOfDynaLabel", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            }
        }
        if (i17 == -1 && i16 == 4003) {
            m2.j("MicroMsg.BaseSelectVisibleRangeUI", "the Activity completed", null);
            String stringExtra = intent.getStringExtra("Select_Contacts_To_Create_New_Label");
            if (!x8.K0(stringExtra)) {
                xi xiVar = this.f160818r;
                xiVar.f161653e = false;
                xiVar.notifyDataSetChanged();
                Intent intent2 = new Intent();
                intent2.putExtra("Select_Contact", stringExtra);
                if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_enable_new_contact_label_ui, 1) == 1) {
                    m2.j("MicroMsg.BaseSelectVisibleRangeUI", "startActivity ContactEditLabel ", null);
                    oq4.l.n(getContext(), "label", ".ui.ContactEditLabel", intent2, 4002);
                } else {
                    m2.j("MicroMsg.BaseSelectVisibleRangeUI", "startActivity ContactLabelEditUI ", null);
                    oq4.l.n(getContext(), "label", ".ui.ContactLabelEditUI", intent2, 4002);
                }
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                return;
            }
            String stringExtra2 = intent.getStringExtra("Select_Contact");
            m2.j("MicroMsg.BaseSelectVisibleRangeUI", "dz[onActivityResult] %s", stringExtra2 + "");
            if (this.f160819s.o(this.f160823w, 2)) {
                this.f160818r.e();
                if (!x8.K0(stringExtra2)) {
                    this.f160818r.f161664p.addAll(x8.P1(stringExtra2.split(",")));
                    this.f160818r.f161659k = this.f160823w;
                }
                enableOptionMenu(a7());
            } else if (this.f160819s.o(this.f160823w, 3)) {
                this.f160818r.d();
                this.f160818r.f161653e = false;
                if (!x8.K0(stringExtra2)) {
                    this.f160818r.f161665q.addAll(x8.P1(stringExtra2.split(",")));
                    this.f160818r.f161659k = this.f160823w;
                }
                enableOptionMenu(Z6());
            }
            this.f160818r.notifyDataSetChanged();
            this.f160809f.expandGroup(this.f160819s.i(this.f160823w));
            str2 = "onActivityResult";
            str3 = "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI";
        } else {
            str = "";
            if (i17 == -1 && i16 == 4001) {
                String stringExtra3 = intent.getStringExtra("Select_Contact");
                m2.j("MicroMsg.BaseSelectVisibleRangeUI", "dz[onActivityResult] %s", stringExtra3 + str);
                if (!x8.K0(stringExtra3)) {
                    Intent intent3 = new Intent();
                    intent3.putExtra("Select_Contact", stringExtra3);
                    if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_enable_new_contact_label_ui, 1) == 1) {
                        m2.j("MicroMsg.BaseSelectVisibleRangeUI", "startActivity ContactEditLabel ", null);
                        oq4.l.n(getContext(), "label", ".ui.ContactEditLabel", intent3, 4002);
                    } else {
                        m2.j("MicroMsg.BaseSelectVisibleRangeUI", "startActivity ContactLabelEditUI ", null);
                        oq4.l.n(getContext(), "label", ".ui.ContactLabelEditUI", intent3, 4002);
                    }
                }
            } else if (i17 == 0 && i16 == 4002 && intent != null) {
                String stringExtra4 = intent.getStringExtra("k_sns_label_add_label");
                this.f160825y = intent.getStringExtra("k_sns_label_add_label");
                ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("k_sns_label_add_label_usernames");
                this.f160826z = stringArrayListExtra3;
                Object[] objArr = new Object[3];
                objArr[0] = stringExtra4 == null ? str : stringExtra4;
                String str4 = this.f160825y;
                objArr[1] = str4 != null ? str4 : "";
                objArr[2] = x8.c1(stringArrayListExtra3, ",");
                m2.j("MicroMsg.BaseSelectVisibleRangeUI", "onActivityResult add label edit name,addedLabel:%s, addLabel:%s, addLabelUserNames:%s", objArr);
                this.f160809f.postDelayed(new j(this, stringExtra4), 600L);
            } else if (i17 == -1 && i16 == 4004) {
                m2.j("MicroMsg.BaseSelectVisibleRangeUI", "the Activity completed", null);
                String stringExtra5 = intent.getStringExtra("select_chatrooms");
                m2.j("MicroMsg.BaseSelectVisibleRangeUI", "dz[onActivityResult] %s", stringExtra5 + str);
                if (this.f160819s.o(this.f160823w, 2)) {
                    this.f160818r.f161666r.clear();
                    if (!x8.K0(stringExtra5)) {
                        this.f160818r.f161666r.addAll(x8.P1(stringExtra5.split(",")));
                        this.f160818r.f161659k = this.f160823w;
                    }
                } else if (this.f160819s.o(this.f160823w, 3)) {
                    this.f160818r.f161667s.clear();
                    if (!x8.K0(stringExtra5)) {
                        this.f160818r.f161667s.addAll(x8.P1(stringExtra5.split(",")));
                        this.f160818r.f161659k = this.f160823w;
                    }
                }
                this.f160818r.notifyDataSetChanged();
                this.f160809f.expandGroup(this.f160819s.i(this.f160823w));
            }
            str2 = "onActivityResult";
            str3 = "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI";
        }
        SnsMethodCalculate.markEndTimeMs(str2, str3);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        m2.j("MicroMsg.BaseSelectVisibleRangeUI", "[%d]onCreate", Integer.valueOf(hashCode()));
        super.onCreate(bundle);
        setMMTitle(R.string.f49012jg0);
        this.B = new m(new WeakReference(this));
        j1.i();
        j1.n().f345592b.a(g61.c.CTRL_INDEX, this.B);
        j1.i();
        j1.n().f345592b.a(638, this.B);
        j1.i();
        j1.n().f345592b.a(a0.CTRL_INDEX, this.B);
        o oVarQ6 = Q6();
        this.f160819s = oVarQ6;
        x6 x6VarP6 = P6(this, oVarQ6);
        this.f160818r = x6VarP6;
        d dVar = new d(this);
        x6VarP6.getClass();
        SnsMethodCalculate.markStartTimeMs("setInnerClickListener", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        x6VarP6.f161668t = dVar;
        SnsMethodCalculate.markEndTimeMs("setInnerClickListener", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        Intent intent = getIntent();
        if (intent == null) {
            S6();
            this.f160820t = 0;
            this.f160818r.f161658j = 0;
            this.f160811h = null;
            this.f160814n = null;
            this.f160815o = null;
        } else {
            this.D = getIntent().getIntExtra("CONTACT_INFO_UI_SOURCE", 10);
            p pVar = this.A;
            if (pVar == null || !pVar.u6()) {
                this.f160821u = intent.getBooleanExtra("Kis_from_finder", false);
                S6();
                this.f160820t = intent.getIntExtra("KLabel_range_index", 0);
                this.f160811h = intent.getStringExtra("Klabel_name_list");
                this.f160814n = intent.getStringExtra("Kother_user_name_list");
                this.f160815o = intent.getStringExtra("Kchat_room_name_list");
                boolean booleanExtra = intent.getBooleanExtra("Kexclude_all_friends", false);
                this.f160817q = booleanExtra;
                xi xiVar = this.f160818r;
                xiVar.f161652d = this.f160816p;
                xiVar.f161653e = booleanExtra;
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("label_id");
                if (x8.L0(stringArrayListExtra)) {
                    stringArrayListExtra = new ArrayList<>();
                }
                O6(stringArrayListExtra);
                boolean zO = this.f160819s.o(this.f160820t, 2);
                ArrayList arrayList = this.f160813m;
                if (zO) {
                    if (intent.hasExtra("label_id")) {
                        arrayList.addAll(stringArrayListExtra);
                        this.f160818r.f161662n.clear();
                        this.f160818r.f161662n.addAll(stringArrayListExtra);
                        this.f160812i = x8.c1(this.f160818r.f161662n, ",");
                    }
                    if (!TextUtils.isEmpty(this.f160814n)) {
                        this.f160818r.f161664p = x8.P1(this.f160814n.split(","));
                    }
                    String str = this.f160815o;
                    if (str != null && !str.isEmpty()) {
                        this.f160818r.f161666r = x8.P1(this.f160815o.split(","));
                    }
                } else if (this.f160819s.o(this.f160820t, 3)) {
                    if (intent.hasExtra("label_id")) {
                        arrayList.addAll(stringArrayListExtra);
                        this.f160818r.f161663o.clear();
                        this.f160818r.f161663o.addAll(stringArrayListExtra);
                        this.f160812i = x8.c1(this.f160818r.f161663o, ",");
                    }
                    if (!TextUtils.isEmpty(this.f160814n)) {
                        this.f160818r.f161665q = x8.P1(this.f160814n.split(","));
                    }
                    String str2 = this.f160815o;
                    if (str2 != null && !str2.isEmpty()) {
                        this.f160818r.f161667s = x8.P1(this.f160815o.split(","));
                    }
                }
            } else {
                m2.j("MicroMsg.BaseSelectVisibleRangeUI", "FromPostedFeed init result=%b", Boolean.valueOf(this.A.s6()));
            }
        }
        if (!TextUtils.isEmpty(intent.getStringExtra("k_sns_label_ui_title"))) {
            setMMTitle(intent.getStringExtra("k_sns_label_ui_title"));
        }
        this.f160818r.f161658j = intent.getIntExtra("k_sns_label_ui_style", 0);
        xi xiVar2 = this.f160818r;
        xiVar2.f161659k = this.f160820t;
        xiVar2.f161660l = this.f160821u;
        if (xiVar2.f161658j == 1) {
            findViewById(R.id.n9l).setBackgroundResource(R.color.f35550f3);
        }
        initView();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        j1.i();
        j1.n().f345592b.s(g61.c.CTRL_INDEX, this.B);
        j1.i();
        j1.n().f345592b.s(638, this.B);
        j1.i();
        j1.n().f345592b.s(a0.CTRL_INDEX, this.B);
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        AnimatedExpandableListView animatedExpandableListView;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        m2.j("MicroMsg.BaseSelectVisibleRangeUI", "onResume", null);
        if (this.f160818r != null && this.f160825y == null && (animatedExpandableListView = this.f160809f) != null) {
            animatedExpandableListView.postDelayed(new p04.a(this), 600L);
        }
        super.onResume();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
    }
}
