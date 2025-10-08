package bh2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceUI;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import fi2.p0;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.xc;
import qh2.w;
import sf2.f1;
import sf2.j5;
import ug2.g0;
import ug2.j0;
import ug2.n;
import wq4.a32;
import wq4.d32;
import wq4.e32;
import wq4.o22;
import wq4.ug1;
import yc2.m1;

/* loaded from: classes9.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f15935a = new l();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.os.BaseBundle, android.os.Bundle] */
    public static Bundle f(l lVar, int i16, j5 feed, View view, int i17, ih2.a aVar, int i18, boolean z16, boolean z17, int i19, Object obj) {
        ug1 ug1Var;
        Intent intent;
        String stringExtra;
        o22 o22Var;
        ug1 ug1Var2;
        f0 f0Var;
        if ((i19 & 16) != 0) {
            aVar = null;
        }
        if ((i19 & 32) != 0) {
            i18 = 0;
        }
        ?? r112 = z16;
        if ((i19 & 64) != 0) {
            r112 = 1;
        }
        if ((i19 & 128) != 0) {
            z17 = true;
        }
        lVar.getClass();
        o.g(feed, "feed");
        o.g(view, "view");
        ?? bundle = new Bundle();
        if (z17) {
            if (aVar != null) {
                bundle.putString("main_page_position", aVar.f270040b == 88890 ? "4" : "999");
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                bundle.putString("main_page_position", "4");
            }
        }
        bundle.putInt("card_index", i16);
        boolean z18 = feed instanceof vg2.b;
        if (z18) {
            vg2.b bVar = z18 ? (vg2.b) feed : null;
            if (bVar != null && (o22Var = bVar.f381530n) != null && (ug1Var2 = (ug1) o22Var.getCustom(11)) != null) {
                String string = ug1Var2.getString(6);
                bundle.putString("card_tag", string != null ? string : "null");
            }
        } else {
            f1 f1Var = feed instanceof f1 ? (f1) feed : null;
            if (f1Var != null && (ug1Var = f1Var.f355336d) != null) {
                String string2 = ug1Var.getString(6);
                bundle.putString("card_tag", string2 != null ? string2 : "null");
            }
        }
        bundle.putInt("card_size", i17);
        bundle.putInt("tiling_switch", r112);
        if (aVar != null) {
            bundle.putInt("tab_id", aVar.f270040b);
            bundle.putInt("sub_tab_id", i18);
        }
        Context context = view.getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        w wVar = (w) zVar.a((AppCompatActivity) context).a(w.class);
        if (wVar != null && wVar.f337122o != 0) {
            String str = wVar.f337123p;
            if (!(str == null || str.length() == 0)) {
                bundle.putLong("pull_liveid", wVar.f337122o);
                bundle.putString("pull_commentsence", wVar.f337123p);
            }
        }
        Context context2 = view.getContext();
        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity != null && (intent = activity.getIntent()) != null && (stringExtra = intent.getStringExtra("NEARBY_LIVE_REPORT_REF_JSON_KEY")) != null) {
            String str2 = stringExtra.length() > 0 ? stringExtra : null;
            if (str2 != null) {
                bundle.putString("ref_json", str2);
            }
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.content.Context r7, int r8, sf2.j5 r9, org.json.JSONObject r10, int r11, int r12, int r13, boolean r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bh2.l.a(android.content.Context, int, sf2.j5, org.json.JSONObject, int, int, int, boolean):void");
    }

    public final void c(c75.c feed, di2.a params, JSONObject chnlExtra, int i16) throws JSONException {
        ug1 ug1Var;
        d32 d32Var;
        e32 e32Var;
        LinkedList list;
        o22 o22Var;
        ug1 ug1Var2;
        o.g(feed, "feed");
        o.g(params, "params");
        o.g(chnlExtra, "chnlExtra");
        boolean z16 = feed instanceof vg2.b;
        if (z16) {
            vg2.b bVar = z16 ? (vg2.b) feed : null;
            if (bVar != null && (o22Var = bVar.f381530n) != null && (ug1Var2 = (ug1) o22Var.getCustom(11)) != null) {
                String string = ug1Var2.getString(6);
                chnlExtra.putOpt("card_tag", string != null ? string : "null");
            }
        } else {
            f1 f1Var = feed instanceof f1 ? (f1) feed : null;
            if (f1Var != null && (ug1Var = f1Var.f355336d) != null) {
                String string2 = ug1Var.getString(6);
                chnlExtra.putOpt("card_tag", string2 != null ? string2 : "null");
            }
        }
        if (feed instanceof g0) {
            chnlExtra.put("card_index", i16);
            a32 a32Var = (a32) ((g0) feed).f381530n.getCustom(15);
            chnlExtra.put("card_profile_num", ((a32Var == null || (d32Var = (d32) a32Var.getCustom(1)) == null || (e32Var = (e32) d32Var.getCustom(1)) == null || (list = e32Var.getList(0)) == null) ? 0 : list.size()) + 1);
        }
        chnlExtra.putOpt("topic_id", params.f211698b);
        chnlExtra.putOpt("topic_title", params.f211700d);
        chnlExtra.putOpt("tag_id", params.f211699c);
        xc xcVar = ((vh2.e) ((p0) params.f211704h).f229565b).f381769a.f381781f;
        chnlExtra.putOpt("tiling_switch", Integer.valueOf((xcVar == null || !xcVar.f335139f) ? 0 : 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject d(Context context, int i16, j5 feed, int i17, int i18, int i19, boolean z16, boolean z17) throws JSONException {
        ug1 ug1Var;
        String str;
        Intent intent;
        String stringExtra;
        o22 o22Var;
        ug1 ug1Var2;
        o.g(context, "context");
        o.g(feed, "feed");
        JSONObject jSONObject = new JSONObject();
        if (z17 && h(feed, i18) != 0) {
            jSONObject.putOpt("main_page_position", Integer.valueOf(h(feed, i18)));
        }
        boolean z18 = feed instanceof vg2.b;
        if (z18) {
            vg2.b bVar = z18 ? (vg2.b) feed : null;
            if (bVar != null && (o22Var = bVar.f381530n) != null && (ug1Var2 = (ug1) o22Var.getCustom(11)) != null) {
                Object string = ug1Var2.getString(6);
                jSONObject.putOpt("card_tag", string != null ? string : "null");
            }
        } else {
            f1 f1Var = feed instanceof f1 ? (f1) feed : null;
            if (f1Var != null && (ug1Var = f1Var.f355336d) != null) {
                Object string2 = ug1Var.getString(6);
                jSONObject.putOpt("card_tag", string2 != null ? string2 : "null");
            }
        }
        jSONObject.putOpt("card_index", Integer.valueOf(i16));
        jSONObject.putOpt("card_size", Integer.valueOf(i17));
        jSONObject.putOpt("tiling_switch", Integer.valueOf(z16 ? 1 : 0));
        jSONObject.putOpt("tab_id", i18 == 0 ? "" : String.valueOf(i18));
        jSONObject.putOpt("sub_tab_id", i19 != 0 ? String.valueOf(i19) : "");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (intent = activity.getIntent()) != null && (stringExtra = intent.getStringExtra("NEARBY_LIVE_REPORT_REF_JSON_KEY")) != null) {
            if ((stringExtra.length() > 0) == false) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                jSONObject.putOpt("ref_json", stringExtra);
            }
        }
        FinderLiveSquareNewEntranceUI finderLiveSquareNewEntranceUI = context instanceof FinderLiveSquareNewEntranceUI ? (FinderLiveSquareNewEntranceUI) context : null;
        if (finderLiveSquareNewEntranceUI != null && (str = finderLiveSquareNewEntranceUI.f114633v) != null) {
            if (((str.length() == 0) ^ true) == false) {
                str = null;
            }
            if (str != null) {
                JSONObject jSONObject2 = new JSONObject();
                m1 m1Var = m1.f434097d;
                jSONObject2.put("ref_commenscene", "temp_30");
                jSONObject2.put("liveid", str);
                jSONObject.putOpt("ref_json", jSONObject2);
                m2.j("NewSquareReportUtil", "append liveEndId " + str + " to chnlExtra", null);
            }
        }
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        w wVar = (w) zVar.a((AppCompatActivity) context).a(w.class);
        if (wVar != null && wVar.f337122o != 0) {
            String str2 = wVar.f337123p;
            if (!(str2 == null || str2.length() == 0)) {
                jSONObject.putOpt("pull_liveid", Long.valueOf(wVar.f337122o));
                jSONObject.putOpt("pull_commentsence", wVar.f337123p);
            }
        }
        return jSONObject;
    }

    public final JSONObject g(c75.c feed, di2.a params, int i16) throws JSONException {
        o.g(feed, "feed");
        o.g(params, "params");
        JSONObject jSONObject = new JSONObject();
        c(feed, params, jSONObject, i16);
        return jSONObject;
    }

    public final int h(j5 j5Var, int i16) {
        if (j5Var instanceof vg2.b) {
            int i17 = ((vg2.b) j5Var).f381531o.f406997e;
            if (i17 == 2) {
                return 2;
            }
            if (i17 == 3) {
                return 3;
            }
            if (i17 != 4) {
                return i17 != 13 ? i17 != 16 ? 0 : 1 : i16 == 88890 ? 4 : 999;
            }
            return 4;
        }
        if (j5Var instanceof ug2.l ? true : j5Var instanceof n) {
            return 1;
        }
        if (!(j5Var instanceof j0)) {
            return 0;
        }
        int i18 = ((j0) j5Var).f372855d.f406997e;
        if (i18 != 3) {
            return i18 != 16 ? 0 : 1;
        }
        return 3;
    }
}
