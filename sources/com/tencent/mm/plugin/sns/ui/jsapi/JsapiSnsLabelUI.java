package com.tencent.mm.plugin.sns.ui.jsapi;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ImageView;
import bv4.n0;
import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.model.d3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.listview.AnimatedExpandableListView;
import com.tencent.mm.ui.xa;
import g04.c;
import g04.d;
import g04.f;
import g04.g;
import g04.h;
import g04.i;
import g04.k;
import g04.m;
import g04.r;
import gl.d4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import lz2.a;
import lz2.b;
import nt0.x1;
import oq4.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import rt.a0;
import tw4.e1;

/* loaded from: classes10.dex */
public class JsapiSnsLabelUI extends MMActivity implements u0 {
    public static final /* synthetic */ int E = 0;
    public ArrayList A;
    public ArrayList B;
    public ArrayList C;
    public ArrayList D;

    /* renamed from: m, reason: collision with root package name */
    public AnimatedExpandableListView f159611m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f159612n;

    /* renamed from: o, reason: collision with root package name */
    public String f159613o;

    /* renamed from: p, reason: collision with root package name */
    public String f159614p;

    /* renamed from: q, reason: collision with root package name */
    public r f159615q;

    /* renamed from: v, reason: collision with root package name */
    public int f159620v;

    /* renamed from: w, reason: collision with root package name */
    public r3 f159621w;

    /* renamed from: x, reason: collision with root package name */
    public String f159622x;

    /* renamed from: y, reason: collision with root package name */
    public int f159623y;

    /* renamed from: e, reason: collision with root package name */
    public int f159606e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f159607f = 1;

    /* renamed from: g, reason: collision with root package name */
    public int f159608g = 2;

    /* renamed from: h, reason: collision with root package name */
    public int f159609h = 3;

    /* renamed from: i, reason: collision with root package name */
    public final List f159610i = Arrays.asList("public,private,visible,invisible".split(","));

    /* renamed from: r, reason: collision with root package name */
    public int f159616r = this.f159606e;

    /* renamed from: s, reason: collision with root package name */
    public boolean f159617s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f159618t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f159619u = false;

    /* renamed from: z, reason: collision with root package name */
    public final List f159624z = new ArrayList();

    public static /* synthetic */ r K6(JsapiSnsLabelUI jsapiSnsLabelUI) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        r rVar = jsapiSnsLabelUI.f159615q;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return rVar;
    }

    public static void L6(JsapiSnsLabelUI jsapiSnsLabelUI) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        jsapiSnsLabelUI.getClass();
        SnsMethodCalculate.markStartTimeMs("gotoSelectContact", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        Intent intent = new Intent();
        intent.putExtra("titile", jsapiSnsLabelUI.getString(R.string.f45901fx));
        intent.putExtra("snsPostWhoCanSee", true);
        h5.e();
        intent.putExtra("list_attr", h5.g(h5.f193826b, 1024));
        int i16 = jsapiSnsLabelUI.f159620v;
        if (i16 == jsapiSnsLabelUI.f159608g) {
            if (jsapiSnsLabelUI.f159615q.f234755t.size() > 0) {
                intent.putExtra("already_select_contact", x8.c1(jsapiSnsLabelUI.f159615q.f234755t, ","));
            }
        } else if (i16 == jsapiSnsLabelUI.f159609h && jsapiSnsLabelUI.f159615q.f234756u.size() > 0) {
            intent.putExtra("already_select_contact", x8.c1(jsapiSnsLabelUI.f159615q.f234756u, ","));
        }
        intent.putExtra("KBlockOpenImFav", true);
        l.v(jsapiSnsLabelUI, ".ui.contact.SelectContactUI", intent, WearableStatusCodes.DATA_ITEM_TOO_LARGE);
        SnsMethodCalculate.markEndTimeMs("gotoSelectContact", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
    }

    public static /* synthetic */ AnimatedExpandableListView M6(JsapiSnsLabelUI jsapiSnsLabelUI) {
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        AnimatedExpandableListView animatedExpandableListView = jsapiSnsLabelUI.f159611m;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return animatedExpandableListView;
    }

    public static void N6(JsapiSnsLabelUI jsapiSnsLabelUI, int i16, ArrayList arrayList, String str, View view) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        jsapiSnsLabelUI.getClass();
        SnsMethodCalculate.markStartTimeMs("insertOrRemove", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        r rVar = jsapiSnsLabelUI.f159615q;
        if (rVar == null || rVar.f234750o != 1) {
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
        SnsMethodCalculate.markEndTimeMs("insertOrRemove", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
    }

    public static /* synthetic */ ArrayList O6(JsapiSnsLabelUI jsapiSnsLabelUI) {
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        ArrayList arrayList = jsapiSnsLabelUI.f159612n;
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return arrayList;
    }

    public static /* synthetic */ ArrayList P6(JsapiSnsLabelUI jsapiSnsLabelUI, ArrayList arrayList) {
        SnsMethodCalculate.markStartTimeMs("access$1502", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        jsapiSnsLabelUI.f159612n = arrayList;
        SnsMethodCalculate.markEndTimeMs("access$1502", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return arrayList;
    }

    public static /* synthetic */ String Q6(JsapiSnsLabelUI jsapiSnsLabelUI, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        String strD7 = jsapiSnsLabelUI.d7(i16);
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return strD7;
    }

    public static /* synthetic */ ArrayList R6(JsapiSnsLabelUI jsapiSnsLabelUI) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        ArrayList arrayList = jsapiSnsLabelUI.B;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return arrayList;
    }

    public static /* synthetic */ int S6(JsapiSnsLabelUI jsapiSnsLabelUI) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        int i16 = jsapiSnsLabelUI.f159620v;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return i16;
    }

    public static /* synthetic */ int T6(JsapiSnsLabelUI jsapiSnsLabelUI, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        jsapiSnsLabelUI.f159620v = i16;
        SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return i16;
    }

    public final void U6() {
        ArrayList arrayList;
        SnsMethodCalculate.markStartTimeMs("checkInnerSelectedLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        ArrayList arrayList2 = this.f159612n;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            ArrayList arrayList3 = this.f159615q.f234753r;
            if (arrayList3 != null) {
                arrayList3.clear();
            }
            ArrayList arrayList4 = this.f159615q.f234754s;
            if (arrayList4 != null) {
                arrayList4.clear();
            }
            SnsMethodCalculate.markEndTimeMs("checkInnerSelectedLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            return;
        }
        ArrayList arrayList5 = new ArrayList();
        List list = this.f159624z;
        if (((ArrayList) list).size() > 0 && "visible".equals(d7(this.f159616r)) && (arrayList = this.f159615q.f234753r) != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!this.f159612n.contains(str)) {
                    arrayList5.add(str);
                }
            }
            this.f159615q.f234753r.removeAll(arrayList5);
        } else if (((ArrayList) list).size() > 0 && "invisible".equals(d7(this.f159616r))) {
            Iterator it5 = this.f159615q.f234754s.iterator();
            while (it5.hasNext()) {
                String str2 = (String) it5.next();
                if (!this.f159612n.contains(str2)) {
                    arrayList5.add(str2);
                }
            }
            this.f159615q.f234754s.removeAll(arrayList5);
        }
        SnsMethodCalculate.markEndTimeMs("checkInnerSelectedLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
    }

    public final int[] V6(List list) {
        SnsMethodCalculate.markStartTimeMs("convert", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        int[] iArr = new int[list.size()];
        for (int i16 = 0; i16 < list.size(); i16++) {
            iArr[i16] = ((Integer) list.get(i16)).intValue();
        }
        SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return iArr;
    }

    public final void W6(Intent intent) throws JSONException {
        String str;
        String str2;
        b bVar;
        ArrayList arrayListP1;
        String str3 = "fillArgs";
        SnsMethodCalculate.markStartTimeMs("fillArgs", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        SnsMethodCalculate.markStartTimeMs("checkOuterSelectedLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        ArrayList arrayList = this.f159612n;
        String str4 = ",";
        if (arrayList == null || arrayList.isEmpty()) {
            this.f159613o = "";
            SnsMethodCalculate.markEndTimeMs("checkOuterSelectedLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        } else {
            ArrayList arrayList2 = new ArrayList();
            String str5 = this.f159613o;
            if (str5 != null && (arrayListP1 = x8.P1(str5.split(","))) != null) {
                Iterator it = arrayListP1.iterator();
                while (it.hasNext()) {
                    String str6 = (String) it.next();
                    if (!this.f159612n.contains(str6)) {
                        arrayList2.add(str6);
                    }
                }
                arrayListP1.removeAll(arrayList2);
                this.f159613o = x8.c1(arrayListP1, ",");
            }
            SnsMethodCalculate.markEndTimeMs("checkOuterSelectedLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        }
        String str7 = this.f159613o;
        SnsMethodCalculate.markStartTimeMs("parseLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        List listO1 = x8.O1(str7, ",");
        JSONObject jSONObject = new JSONObject();
        b bVarA = a.a();
        Iterator it5 = listO1.iterator();
        while (true) {
            str = str3;
            if (!it5.hasNext()) {
                break;
            }
            String str8 = (String) it5.next();
            Iterator it6 = it5;
            JSONArray jSONArray = new JSONArray();
            try {
                jSONObject.put(str8, jSONArray);
                str2 = str4;
            } catch (JSONException e16) {
                e = e16;
                str2 = str4;
            }
            try {
                kz2.b bVar2 = (kz2.b) bVarA;
                List listJ = bVar2.j(bVar2.e(str8));
                if (listJ != null) {
                    Iterator it7 = listJ.iterator();
                    while (it7.hasNext()) {
                        String str9 = (String) it7.next();
                        Iterator it8 = it7;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(d4.COL_USERNAME, str9);
                        SnsMethodCalculate.markStartTimeMs("getDisplayName", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
                        ((o53.a) ((p53.u0) n0.c(p53.u0.class))).getClass();
                        bVar = bVarA;
                        try {
                            String strC = x1.c(str9);
                            SnsMethodCalculate.markEndTimeMs("getDisplayName", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
                            jSONObject2.put("displayName", strC);
                            jSONObject2.put("avatar", X6(str9));
                            jSONArray.put(jSONObject2);
                            it7 = it8;
                            bVarA = bVar;
                        } catch (JSONException e17) {
                            e = e17;
                            m2.n("MicroMsg.SnsLabelUI", e, "", new Object[0]);
                            str3 = str;
                            it5 = it6;
                            str4 = str2;
                            bVarA = bVar;
                        }
                    }
                }
                bVar = bVarA;
            } catch (JSONException e18) {
                e = e18;
                bVar = bVarA;
                m2.n("MicroMsg.SnsLabelUI", e, "", new Object[0]);
                str3 = str;
                it5 = it6;
                str4 = str2;
                bVarA = bVar;
            }
            str3 = str;
            it5 = it6;
            str4 = str2;
            bVarA = bVar;
        }
        String string = jSONObject.toString();
        SnsMethodCalculate.markEndTimeMs("parseLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        intent.putExtra("Klabel_name_list", string);
        String str10 = this.f159614p;
        SnsMethodCalculate.markStartTimeMs("parseUserNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        List<String> listO12 = x8.O1(str10, str4);
        JSONArray jSONArray2 = new JSONArray();
        if (listO12 != null) {
            for (String str11 : listO12) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(d4.COL_USERNAME, str11);
                    SnsMethodCalculate.markStartTimeMs("getDisplayName", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
                    ((o53.a) ((p53.u0) n0.c(p53.u0.class))).getClass();
                    String strC2 = x1.c(str11);
                    SnsMethodCalculate.markEndTimeMs("getDisplayName", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
                    jSONObject3.put("displayName", strC2);
                    jSONObject3.put("avatar", X6(str11));
                    jSONArray2.put(jSONObject3);
                } catch (JSONException e19) {
                    m2.n("MicroMsg.SnsLabelUI", e19, "", new Object[0]);
                }
            }
        }
        String string2 = jSONArray2.toString();
        SnsMethodCalculate.markEndTimeMs("parseUserNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        intent.putExtra("Kother_user_name_list", string2);
        intent.putExtra("k_select_group", d7(this.f159615q.f234751p));
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
    }

    public final String X6(String str) {
        SnsMethodCalculate.markStartTimeMs("getAvatar", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        ((w) ((a0) n0.c(a0.class))).getClass();
        q0 q0VarQ0 = b1.ma().q0(str);
        String strD = q0VarQ0 != null ? q0VarQ0.d() : "";
        SnsMethodCalculate.markEndTimeMs("getAvatar", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return strD;
    }

    public final int Y6() {
        SnsMethodCalculate.markStartTimeMs("getTagToLabelFailedTime", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        j1.i();
        int iIntValue = ((Integer) j1.u().d().l(335874, 0)).intValue();
        SnsMethodCalculate.markEndTimeMs("getTagToLabelFailedTime", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return iIntValue;
    }

    public final void Z6() {
        SnsMethodCalculate.markStartTimeMs("goBack", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        SnsMethodCalculate.markStartTimeMs("isSelectChange", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        r rVar = this.f159615q;
        int i16 = rVar.f234751p;
        boolean z16 = i16 == this.f159616r ? !((i16 != this.f159608g || rVar.f234753r.size() == 0 || (x8.c1(this.f159615q.f234753r, ",").equals(this.f159613o) && x8.c1(this.f159615q.f234755t, ",").equals(this.f159614p))) && (i16 != this.f159609h || this.f159615q.f234754s.size() == 0 || (x8.c1(this.f159615q.f234754s, ",").equals(this.f159613o) && x8.c1(this.f159615q.f234756u, ",").equals(this.f159614p)))) : !((i16 != this.f159608g || (rVar.f234753r.size() == 0 && this.f159615q.f234755t.size() == 0)) && !((i16 == this.f159609h && (this.f159615q.f234754s.size() != 0 || this.f159615q.f234756u.size() != 0)) || i16 == this.f159607f || i16 == this.f159606e));
        SnsMethodCalculate.markEndTimeMs("isSelectChange", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        if (z16) {
            e1.J(this, true, getString(R.string.jbg), "", getString(R.string.jbf), getString(R.string.jbe), new g04.l(this), new m(this));
        } else {
            a7();
        }
        SnsMethodCalculate.markEndTimeMs("goBack", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
    }

    public final void a7() {
        SnsMethodCalculate.markStartTimeMs("goBackWithStates", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        Intent intent = new Intent();
        intent.putExtra("Ktag_range_index", this.f159616r);
        W6(intent);
        setResult(-1, intent);
        finish();
        SnsMethodCalculate.markEndTimeMs("goBackWithStates", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
    }

    public final void b7() {
        SnsMethodCalculate.markStartTimeMs("handleTransformError", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        g0.INSTANCE.c(11455, "", "", Integer.valueOf(this.f159623y), 0);
        SnsMethodCalculate.markStartTimeMs("RecordTagToLabelFailed", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        j1.i();
        int iIntValue = ((Integer) j1.u().d().l(335874, 0)).intValue() + 1;
        j1.i();
        j1.u().d().w(335874, Integer.valueOf(iIntValue));
        SnsMethodCalculate.markEndTimeMs("RecordTagToLabelFailed", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        this.B = null;
        this.f159619u = false;
        this.f159618t = false;
        r3 r3Var = this.f159621w;
        if (r3Var != null && r3Var.isShowing()) {
            this.f159621w.dismiss();
        }
        if (this.f159617s) {
            this.f159617s = false;
            SnsMethodCalculate.markEndTimeMs("handleTransformError", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        } else {
            e1.m(this, Y6() > 1 ? R.string.f48986jc2 : R.string.f48987jc3, R.string.f46478x1, new c(this));
            SnsMethodCalculate.markEndTimeMs("handleTransformError", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        }
    }

    public final void c7() {
        SnsMethodCalculate.markStartTimeMs("saveAndExit", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        Intent intent = new Intent();
        r rVar = this.f159615q;
        int i16 = rVar.f234751p;
        if (i16 == this.f159608g) {
            this.f159613o = x8.c1(rVar.f234753r, ",");
            this.f159614p = x8.c1(this.f159615q.f234755t, ",");
            W6(intent);
        } else if (i16 == this.f159609h) {
            this.f159613o = x8.c1(rVar.f234754s, ",");
            this.f159614p = x8.c1(this.f159615q.f234756u, ",");
            W6(intent);
        }
        intent.putExtra("k_select_group", d7(this.f159615q.f234751p));
        intent.putExtra("k_select_index", this.f159615q.f234751p);
        intent.putExtra("Ktag_range_index", this.f159615q.f234751p);
        setResult(-1, intent);
        finish();
        SnsMethodCalculate.markEndTimeMs("saveAndExit", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
    }

    public final String d7(int i16) {
        SnsMethodCalculate.markStartTimeMs("saveGetGroupItem", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        List list = this.f159624z;
        if (i16 >= ((ArrayList) list).size() || i16 < 0) {
            SnsMethodCalculate.markEndTimeMs("saveGetGroupItem", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            return "";
        }
        String str = (String) ((ArrayList) list).get(i16);
        SnsMethodCalculate.markEndTimeMs("saveGetGroupItem", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return str;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
            Z6();
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            return true;
        }
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return zDispatchKeyEvent;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        return R.layout.cs8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        boolean booleanExtra = getIntent().getBooleanExtra("KLabel_is_filter_private", false);
        this.f159611m = (AnimatedExpandableListView) findViewById(R.id.n9k);
        ArrayList arrayList = (ArrayList) ((kz2.b) a.a()).d();
        this.f159612n = arrayList;
        r rVar = this.f159615q;
        rVar.f234752q = booleanExtra;
        rVar.h(arrayList);
        U6();
        AbsListView.LayoutParams layoutParams = new AbsListView.LayoutParams(-1, -2);
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.f36680hi);
        View view = new View(this);
        view.setLayoutParams(layoutParams);
        this.f159611m.addHeaderView(view);
        this.f159611m.setAdapter(this.f159615q);
        this.f159611m.setOnGroupClickListener(new f(this));
        this.f159611m.setOnChildClickListener(new g(this));
        setBackBtn(new h(this));
        addTextOptionMenu(0, getString(R.string.jbc), new i(this), null, xa.GREEN);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && i16 == 4003) {
            m2.j("MicroMsg.SnsLabelUI", "the Activity completed", null);
            String stringExtra = intent.getStringExtra("Select_Contacts_To_Create_New_Label");
            if (!x8.K0(stringExtra)) {
                Intent intent2 = new Intent();
                intent2.putExtra("Select_Contact", stringExtra);
                l.n(getContext(), "label", ".ui.ContactLabelEditUI", intent2, 4002);
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
                return;
            }
            String stringExtra2 = intent.getStringExtra("Select_Contact");
            this.f159614p = new String(stringExtra2);
            m2.j("MicroMsg.SnsLabelUI", "dz[onActivityResult] %s", stringExtra2 + "");
            int i18 = this.f159620v;
            if (i18 == this.f159608g) {
                this.f159615q.f234755t.clear();
                if (!x8.K0(stringExtra2)) {
                    this.f159615q.f234755t.addAll(x8.P1(stringExtra2.split(",")));
                    this.f159615q.f234751p = this.f159620v;
                }
            } else if (i18 == this.f159609h) {
                this.f159615q.f234756u.clear();
                if (!x8.K0(stringExtra2)) {
                    this.f159615q.f234756u.addAll(x8.P1(stringExtra2.split(",")));
                    this.f159615q.f234751p = this.f159620v;
                }
            }
            this.f159615q.notifyDataSetChanged();
            this.f159611m.expandGroup(this.f159620v);
        } else if (i17 == -1 && i16 == 4001) {
            String stringExtra3 = intent.getStringExtra("Select_Contact");
            m2.j("MicroMsg.SnsLabelUI", "dz[onActivityResult] %s", stringExtra3 + "");
            if (!x8.K0(stringExtra3)) {
                Intent intent3 = new Intent();
                intent3.putExtra("Select_Contact", stringExtra3);
                l.n(this, "label", ".ui.ContactLabelEditUI", intent3, 4002);
            }
        } else if (i17 == 0 && i16 == 4002 && intent != null) {
            String stringExtra4 = intent.getStringExtra("k_sns_label_add_label");
            this.f159622x = intent.getStringExtra("k_sns_label_add_label");
            this.f159611m.postDelayed(new k(this, stringExtra4), 600L);
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        String str3;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        super.onCreate(bundle);
        setMMTitle(R.string.f49012jg0);
        j1.i();
        j1.n().f345592b.a(292, this);
        j1.i();
        j1.n().f345592b.a(g61.c.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.a(638, this);
        j1.i();
        j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX, this);
        this.f159615q = new r(this);
        SnsMethodCalculate.markStartTimeMs("setShowLabelMoreIcon", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("setShowLabelMoreIcon", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        r rVar = this.f159615q;
        d dVar = new d(this);
        rVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setInnerClickListener", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        rVar.f234757v = dVar;
        SnsMethodCalculate.markEndTimeMs("setInnerClickListener", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        Intent intent = getIntent();
        if (intent == null) {
            this.f159616r = this.f159606e;
            this.f159615q.f234750o = 0;
            this.f159613o = null;
            this.f159614p = null;
        } else {
            if (intent.hasExtra("k_title")) {
                setMMTitle(intent.getStringExtra("k_title"));
            }
            this.f159616r = intent.getIntExtra("KLabel_range_index", this.f159606e);
            this.f159615q.f234750o = intent.getIntExtra("k_sns_label_ui_style", 0);
            this.f159613o = intent.getStringExtra("Klabel_name_list");
            this.f159614p = intent.getStringExtra("Kother_user_name_list");
            if (!TextUtils.isEmpty(intent.getStringExtra("k_sns_label_ui_title"))) {
                setMMTitle(intent.getStringExtra("k_sns_label_ui_title"));
            }
        }
        r rVar2 = this.f159615q;
        rVar2.f234751p = this.f159616r;
        if (rVar2.f234750o == 1) {
            findViewById(R.id.n9l).setBackgroundResource(R.color.f35550f3);
        }
        int i16 = this.f159616r;
        if (i16 == this.f159608g) {
            if (!TextUtils.isEmpty(this.f159613o)) {
                this.f159615q.f234753r = x8.P1(this.f159613o.split(","));
            }
            if (!TextUtils.isEmpty(this.f159614p)) {
                this.f159615q.f234755t = x8.P1(this.f159614p.split(","));
            }
        } else if (i16 == this.f159609h) {
            if (!TextUtils.isEmpty(this.f159613o)) {
                this.f159615q.f234754s = x8.P1(this.f159613o.split(","));
            }
            if (!TextUtils.isEmpty(this.f159614p)) {
                this.f159615q.f234756u = x8.P1(this.f159614p.split(","));
            }
        }
        SnsMethodCalculate.markStartTimeMs("getTagNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        j1.i();
        if (((Boolean) j1.u().d().l(335873, Boolean.TRUE)).booleanValue()) {
            this.f159618t = true;
            this.f159619u = true;
            if (Y6() >= 1) {
                this.f159617s = true;
            }
            j1.i();
            j1.n().f345592b.g(new d3(1));
        }
        SnsMethodCalculate.markEndTimeMs("getTagNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        initView();
        SnsMethodCalculate.markStartTimeMs("parseArgs", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        Intent intent2 = getIntent();
        if (intent2 != null) {
            String stringExtra = intent2.getStringExtra("k_select_group");
            boolean booleanExtra = intent2.getBooleanExtra("k_show_public", true);
            boolean booleanExtra2 = intent2.getBooleanExtra("k_show_private", true);
            boolean booleanExtra3 = intent2.getBooleanExtra("k_show_include", true);
            boolean booleanExtra4 = intent2.getBooleanExtra("k_show_exclude", true);
            int[] iArr = {R.string.jbq, R.string.jbo, R.string.jbj, R.string.jba};
            List list = this.f159624z;
            ArrayList arrayList = (ArrayList) list;
            arrayList.clear();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            str = "onCreate";
            List list2 = this.f159610i;
            if (booleanExtra) {
                str2 = ",";
                arrayList2.add(Integer.valueOf(iArr[0]));
                arrayList3.add(Integer.valueOf(iArr[0]));
                arrayList.add((String) list2.get(0));
            } else {
                str2 = ",";
            }
            if (booleanExtra2) {
                arrayList2.add(Integer.valueOf(iArr[1]));
                arrayList3.add(Integer.valueOf(iArr[1]));
                arrayList.add((String) list2.get(1));
            }
            if (booleanExtra3) {
                arrayList2.add(Integer.valueOf(iArr[2]));
                arrayList3.add(Integer.valueOf(iArr[2]));
                arrayList.add((String) list2.get(2));
            }
            if (booleanExtra4) {
                arrayList2.add(Integer.valueOf(iArr[3]));
                arrayList3.add(Integer.valueOf(iArr[3]));
                arrayList.add((String) list2.get(3));
            }
            if (arrayList.size() == 0) {
                finish();
                SnsMethodCalculate.markEndTimeMs("parseArgs", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
                SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
            }
            this.f159606e = arrayList.indexOf("public");
            this.f159607f = arrayList.indexOf("private");
            this.f159608g = arrayList.indexOf("visible");
            this.f159609h = arrayList.indexOf("invisible");
            r rVar3 = this.f159615q;
            if (rVar3 != null) {
                SnsMethodCalculate.markStartTimeMs("setRealHeaders", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
                rVar3.f234746k = list;
                rVar3.f234740e = arrayList.indexOf("public");
                rVar3.f234741f = arrayList.indexOf("private");
                rVar3.f234742g = arrayList.indexOf("visible");
                rVar3.f234743h = arrayList.indexOf("invisible");
                SnsMethodCalculate.markEndTimeMs("setRealHeaders", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
                r rVar4 = this.f159615q;
                int size = arrayList2.size();
                rVar4.getClass();
                SnsMethodCalculate.markStartTimeMs("setGROUP_COUNT", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
                rVar4.f234739d = size;
                SnsMethodCalculate.markEndTimeMs("setGROUP_COUNT", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
                r rVar5 = this.f159615q;
                int[] iArrV6 = V6(arrayList2);
                rVar5.getClass();
                SnsMethodCalculate.markStartTimeMs("setHeaderNameIds", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
                rVar5.f234744i = iArrV6;
                SnsMethodCalculate.markEndTimeMs("setHeaderNameIds", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
                r rVar6 = this.f159615q;
                int[] iArrV62 = V6(arrayList3);
                rVar6.getClass();
                SnsMethodCalculate.markStartTimeMs("setHeaderSubIds", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
                rVar6.f234745j = iArrV62;
                SnsMethodCalculate.markEndTimeMs("setHeaderSubIds", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
                if (!TextUtils.isEmpty(stringExtra)) {
                    this.f159615q.f234751p = arrayList.indexOf(stringExtra);
                    if (stringExtra.equals("visible")) {
                        if (TextUtils.isEmpty(this.f159613o)) {
                            str3 = str2;
                        } else {
                            str3 = str2;
                            this.f159615q.f234753r = x8.P1(this.f159613o.split(str3));
                        }
                        if (!TextUtils.isEmpty(this.f159614p)) {
                            this.f159615q.f234755t = x8.P1(this.f159614p.split(str3));
                        }
                        this.f159611m.expandGroup(arrayList.indexOf(stringExtra));
                    } else {
                        String str4 = str2;
                        if (stringExtra.equals("invisible")) {
                            if (!TextUtils.isEmpty(this.f159613o)) {
                                this.f159615q.f234754s = x8.P1(this.f159613o.split(str4));
                            }
                            if (!TextUtils.isEmpty(this.f159614p)) {
                                this.f159615q.f234756u = x8.P1(this.f159614p.split(str4));
                            }
                            this.f159611m.expandGroup(arrayList.indexOf(stringExtra));
                        }
                    }
                }
            }
        } else {
            str = "onCreate";
        }
        SnsMethodCalculate.markEndTimeMs("parseArgs", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        j1.i();
        j1.n().f345592b.s(292, this);
        j1.i();
        j1.n().f345592b.s(g61.c.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.s(638, this);
        j1.i();
        j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX, this);
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        AnimatedExpandableListView animatedExpandableListView;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
        if (this.f159615q != null && this.f159622x == null && (animatedExpandableListView = this.f159611m) != null) {
            animatedExpandableListView.postDelayed(new g04.a(this), 600L);
        }
        super.onResume();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x024f  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r17, int r18, java.lang.String r19, com.tencent.mm.modelbase.n1 r20) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
