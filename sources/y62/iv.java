package y62;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Vector;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.lu1;
import wq4.mu1;

/* loaded from: classes9.dex */
public final class iv extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f430932m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.v1 f430933n;

    /* renamed from: o, reason: collision with root package name */
    public final Vector f430934o;

    /* renamed from: p, reason: collision with root package name */
    public lu1 f430935p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f430936q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f430937r;

    /* renamed from: s, reason: collision with root package name */
    public int f430938s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430932m = "Live.MsgBoxSpamController";
        this.f430934o = new Vector();
        this.f430936q = new ArrayList();
        this.f430938s = 1;
    }

    public final void N3() {
        synchronized (this.f430934o) {
            ArrayList<lu1> arrayList = new ArrayList();
            arrayList.addAll(this.f430934o);
            for (lu1 lu1Var : arrayList) {
                this.f430934o.remove(lu1Var);
                P3(lu1Var);
            }
        }
        lu1 lu1Var2 = this.f430935p;
        if (lu1Var2 != null) {
            Q3(lu1Var2);
        }
    }

    public final void O3() {
        lu1 lu1Var = new lu1();
        lu1Var.f404404d = 1;
        lu1Var.f404406f = "\u5b89\u5168\u6253\u51fbtitle";
        lu1Var.f404407g = "\u5b89\u5168\u6253\u51fb\u5f39\u6846content";
        lu1Var.f404412o = "\u5b89\u5168\u6253\u51fb\u5f39\u6846short_content";
        lu1Var.f404408h = "btn_title";
        if (this.f430938s % 2 > 0) {
            lu1Var.f404408h = "\u65e0\u5f02\u8bae";
            mu1 mu1Var = new mu1();
            mu1Var.f405163d = "alert_id";
            mu1Var.f405164e = 8;
            mu1Var.f405165f = "\u7533\u8bf7\u590d\u6838";
            mu1Var.f405166g = "review_title";
            mu1Var.f405167h = "review_content";
            lu1Var.f404413p = mu1Var;
        }
        P3(lu1Var);
        this.f430938s++;
    }

    public final void P3(lu1 it) throws JSONException {
        k kVar = (k) controller(k.class);
        if (kVar != null) {
            kotlin.jvm.internal.o.g(it, "it");
            com.tencent.mm.sdk.platformtools.m2.j(kVar.f431055m, "notifyWarning FinderLiveMsgBoxInfo hash:" + it.hashCode() + ", type:" + it.f404404d + ", desc:" + it.f404412o, null);
            if (it.f404404d == 1 && !kotlin.jvm.internal.o.b(it, kVar.f431062t)) {
                kVar.f431062t = it;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 1);
                String str = it.f404406f;
                if (str == null) {
                    str = "";
                }
                jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str);
                String str2 = it.f404412o;
                jSONObject.put("desc", str2 != null ? str2 : "");
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                kVar.O3("liveWarning", string);
            }
        }
        com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f208501e;
        Vector vector = this.f430934o;
        if (kcVar != null && !this.f430937r) {
            vector.remove(it);
            R3(it);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f430932m, "processAlert, isPause:" + this.f430937r + ", add to pendingAlerts:" + it.hashCode() + ", " + it.toJSON(), null);
        vector.add(it);
    }

    public final void Q3(lu1 lu1Var) {
        if (this.f208501e != null && !this.f430937r) {
            this.f430935p = null;
            R3(lu1Var);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f430932m, "processPopup, isPause:" + this.f430937r + ", set to pendingPopup:" + lu1Var.hashCode() + ", " + lu1Var.toJSON(), null);
        this.f430935p = lu1Var;
    }

    public final void R3(lu1 lu1Var) {
        oh5.f0 f0Var;
        boolean z16;
        String str = "showAlertInfo " + lu1Var.hashCode() + ", " + lu1Var.toJSON();
        String str2 = this.f430932m;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        int i16 = lu1Var.f404404d;
        String str3 = lu1Var.f404406f;
        String str4 = lu1Var.f404407g;
        String str5 = lu1Var.f404408h;
        String str6 = lu1Var.f404405e;
        String str7 = lu1Var.f404409i;
        int i17 = lu1Var.f404411n;
        com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        Context element = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (k0Var != null) {
            element = k0Var.getContext();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "showAlertInfo but pluginLayout is null", null);
            if (i16 == 0) {
                kotlin.jvm.internal.o.f(element, "element");
                S3(i16, str3, str4, str5, str6, i17, element);
                return;
            }
            return;
        }
        if (i16 == 0) {
            kotlin.jvm.internal.o.f(element, "element");
            S3(i16, str3, str4, str5, str6, i17, element);
            return;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str2, "showBottomSheet type:" + i16 + ",title:" + str3 + ",content:" + str4 + ",buttonTitle:" + str5 + ", iconUrl:" + str7, null);
            com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f430933n;
            Boolean boolValueOf = v1Var != null ? Boolean.valueOf(v1Var.f()) : null;
            Context context = k0Var.getContext();
            Boolean bool = Boolean.TRUE;
            if (kotlin.jvm.internal.o.b(boolValueOf, bool) || k0Var.isDestroyed()) {
                return;
            }
            com.tencent.mm.ui.widget.dialog.v1 v1Var2 = new com.tencent.mm.ui.widget.dialog.v1(context);
            this.f430933n = v1Var2;
            v1Var2.i(true);
            com.tencent.mm.ui.widget.dialog.v1 v1Var3 = this.f430933n;
            if (v1Var3 != null) {
                v1Var3.l(bool);
            }
            View viewInflate = View.inflate(context, R.layout.aos, null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
            RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
            TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.eqm);
            ImageView imageView = (ImageView) roundedCornerFrameLayout.findViewById(R.id.eql);
            TextView textView2 = (TextView) roundedCornerFrameLayout.findViewById(R.id.eqk);
            if (str4 == null) {
                str4 = "";
            }
            textView.setText(str4);
            com.tencent.mm.ui.sj.a(textView);
            if (str5 == null) {
                str5 = "";
            }
            textView2.setText(str5);
            com.tencent.mm.ui.sj.a(textView2);
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarE = p1Var.e();
            if (str7 == null) {
                str7 = "";
            }
            gj0.c cVarB = dVarE.b(new oe2.z3(str7, f40.f119622f), p1Var.h(oe2.o1.f319025d));
            kotlin.jvm.internal.o.d(imageView);
            cVarB.c(imageView);
            textView2.setOnClickListener(new hv(this));
            com.tencent.mm.ui.widget.dialog.v1 v1Var4 = this.f430933n;
            if (v1Var4 != null) {
                v1Var4.k(roundedCornerFrameLayout);
            }
            com.tencent.mm.ui.widget.dialog.v1 v1Var5 = this.f430933n;
            if (v1Var5 != null) {
                v1Var5.q();
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "showAlertInfo type:" + i16 + ",title:" + str3 + ",content:" + str4 + ",buttonTitle:" + str5, null);
        Context context2 = k0Var.getContext();
        String str8 = lu1Var.f404406f;
        String str9 = lu1Var.f404407g;
        String str10 = lu1Var.f404408h;
        mu1 mu1Var = lu1Var.f404413p;
        if (k0Var.isDestroyed()) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "showAlertDialog return, isDestroyed:" + k0Var.isDestroyed(), null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "showAlertDialog, title:" + str8 + " content:" + str9 + ", buttonTitle:" + str10, null);
        StringBuilder sb6 = new StringBuilder("showAlertDialog, alertInfo: alert_id:");
        sb6.append(mu1Var != null ? mu1Var.f405163d : null);
        sb6.append(", alert_show_seconds:");
        sb6.append(mu1Var != null ? Integer.valueOf(mu1Var.f405164e) : null);
        sb6.append(", review_button_title:");
        sb6.append(mu1Var != null ? mu1Var.f405165f : null);
        sb6.append(", review_title:");
        sb6.append(mu1Var != null ? mu1Var.f405166g : null);
        sb6.append(", review_content:");
        sb6.append(mu1Var != null ? mu1Var.f405167h : null);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        if (str9 != null) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context2);
            if (str8 == null || str8.length() == 0) {
                r1Var.g(str9);
            } else {
                r1Var.t(str8);
                r1Var.g(str9);
            }
            String string = context2.getResources().getString(R.string.d3z);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            if (str10 == null || str10.length() == 0) {
                str10 = string;
            }
            String str11 = mu1Var != null ? mu1Var.f405165f : null;
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            f0Var2.f292775d = mu1Var != null ? mu1Var.f405164e : 0;
            r1Var.a(false);
            if (str11 == null || str11.length() == 0) {
                r1Var.n(str10);
                z16 = false;
            } else {
                r1Var.n(str11);
                r1Var.j(str10);
                z16 = true;
            }
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            gv gvVar = new gv(mu1Var, str11, this, h0Var, context2);
            if (z16) {
                r1Var.b(gvVar);
                r1Var.f198587a.f198396b.Z = false;
            } else {
                r1Var.l(gvVar);
            }
            r1Var.e(new bv(this));
            r1Var.o();
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.E, "1", null, 4, null);
            h0Var.f292782d = r1Var.f198589c;
            this.f430936q.add(new WeakReference(h0Var.f292782d));
            com.tencent.mm.sdk.platformtools.m2.j(str2, "showAlertDialog " + ((com.tencent.mm.ui.widget.dialog.g0) h0Var.f292782d).hashCode() + " countDownTime " + f0Var2.f292775d, null);
            if (f0Var2.f292775d > 0) {
                if (str8 == null || str8.length() == 0) {
                    return;
                }
                ld2.u.p(this, null, null, new cv(f0Var2, h0Var, this, null), 3, null);
            }
        }
    }

    public final void S3(int i16, String str, String str2, String str3, String str4, int i17, Context context) {
        String str5 = "showAlertInfo type:" + i16 + ",title:" + str + ",content:" + str2 + ",buttonTitle:" + str3 + ",iconName:" + str4 + ",uiStyle:" + i17;
        String str6 = this.f430932m;
        com.tencent.mm.sdk.platformtools.m2.j(str6, str5, null);
        if (str != null) {
            try {
                int identifier = context.getResources().getIdentifier(str4, "drawable", context.getPackageName());
                int identifier2 = context.getResources().getIdentifier(str4, ShareConstants.DEXMODE_RAW, context.getPackageName());
                if (identifier2 != 0) {
                    identifier = identifier2;
                }
                if (identifier != 0) {
                    ah0.v.V(new zu(context, str, identifier));
                } else {
                    ah0.v.V(new av(str, i17, context));
                }
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.L6((pp2.qa) mVarC, yc2.i4.E, "1", null, 4, null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j(str6, "showAlertInfo exception:" + e16.getMessage(), null);
                ah0.v.V(new av(str, i17, context));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() {
        super.onLiveEnd();
        Iterator it = this.f430936q.iterator();
        while (it.hasNext()) {
            com.tencent.mm.ui.widget.dialog.g0 g0Var = (com.tencent.mm.ui.widget.dialog.g0) ((WeakReference) it.next()).get();
            if (g0Var != null) {
                if (!g0Var.isShowing()) {
                    g0Var = null;
                }
                if (g0Var != null) {
                    g0Var.dismiss();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0135  */
    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLiveMsg(wq4.g21 r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.iv.onLiveMsg(wq4.g21):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onNormalMode() {
        super.onNormalMode();
        Object objP = ((q32.a) ((oh5.n) x52.nl.E4).getValue()).p();
        if (!((Boolean) objP).booleanValue()) {
            objP = null;
        }
        Boolean bool = (Boolean) objP;
        if (bool != null) {
            bool.booleanValue();
            lu1 lu1Var = new lu1();
            lu1Var.f404404d = 2;
            lu1Var.f404407g = "\u8fd9\u662f\u6d4b\u8bd5\u6587\u6848\uff0c\u4e0d\u662f\u540e\u53f0\u4e0b\u53d1\u6587\u6848";
            lu1Var.f404408h = "test";
            lu1Var.f404409i = "https://mmocgame.qpic.cn/wechatgame/491KtdHdGbZZKy8RFvcVaMzw5iaVfLYgISDoOef2mFL0y7cQECIzia9bZ5FUcA1fS3/0";
            Q3(lu1Var);
        }
        Object objP2 = ((q32.a) ((oh5.n) x52.nl.F4).getValue()).p();
        if (!((Boolean) objP2).booleanValue()) {
            objP2 = null;
        }
        Boolean bool2 = (Boolean) objP2;
        if (bool2 != null) {
            bool2.booleanValue();
            O3();
        }
        Object objP3 = ((q32.a) ((oh5.n) x52.nl.G4).getValue()).p();
        Boolean bool3 = (Boolean) (((Boolean) objP3).booleanValue() ? objP3 : null);
        if (bool3 != null) {
            bool3.booleanValue();
            lu1 lu1Var2 = new lu1();
            lu1Var2.f404404d = 0;
            lu1Var2.f404406f = "\u5b89\u5168\u6253\u51fbtoast title";
            lu1Var2.f404407g = "\u5b89\u5168\u6253\u51fbtoast content";
            lu1Var2.f404412o = "\u5b89\u5168\u6253\u51fbtoast short_content";
            lu1Var2.f404408h = "btn_title";
            R3(lu1Var2);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        N3();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f430936q.clear();
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f430933n;
        if (v1Var != null) {
            v1Var.o();
        }
        this.f430933n = null;
    }

    @Override // d72.e
    public void pause() {
        this.f430937r = true;
    }

    @Override // d72.e
    public void resume() {
        this.f430937r = false;
        N3();
    }
}
