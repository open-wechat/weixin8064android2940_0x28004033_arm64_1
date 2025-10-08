package hw3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import bv3.z;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.l0;
import rd5.t0;
import tw4.e1;
import x61.r;

/* loaded from: classes4.dex */
public class f {

    /* renamed from: a */
    public au3.k f265463a;

    /* renamed from: b */
    public AdClickActionInfo f265464b;

    /* renamed from: c */
    public Context f265465c;

    /* renamed from: d */
    public d3 f265466d;

    /* renamed from: e */
    public h7 f265467e;

    /* renamed from: f */
    public r3 f265468f;

    /* renamed from: g */
    public pw3.j f265469g;

    /* renamed from: h */
    public boolean f265470h;

    /* renamed from: i */
    public String f265471i;

    /* renamed from: j */
    public String f265472j;

    /* renamed from: k */
    public String f265473k;

    /* renamed from: l */
    public int f265474l = 0;

    /* renamed from: m */
    public String f265475m = "";

    public static /* synthetic */ r3 a(f fVar) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        r3 r3Var = fVar.f265468f;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        return r3Var;
    }

    public static void b(f fVar, Context context, int i16, int i17, String str, int i18, String str2) throws JSONException {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        View viewInflate;
        String str9;
        String str10;
        i1 i1Var;
        String str11;
        AdClickActionInfo adClickActionInfo;
        f fVar2 = fVar;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("deal", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        if (i16 == 0 && i17 == 0 && !x8.K0(str2)) {
            if (i18 != 182) {
                SnsMethodCalculate.markStartTimeMs("updateBrandBtnTitle", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
                au3.k kVar = fVar2.f265463a;
                if (kVar == null || (adClickActionInfo = fVar2.f265464b) == null) {
                    SnsMethodCalculate.markEndTimeMs("updateBrandBtnTitle", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
                } else {
                    kVar.a(adClickActionInfo);
                    SnsMethodCalculate.markEndTimeMs("updateBrandBtnTitle", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
                }
            }
            SnsMethodCalculate.markStartTimeMs("dealRetOk", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
            if (fVar2.f265469g == null || fVar2.f265465c == null || x8.K0(str2)) {
                str3 = "access$500";
                str5 = "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController";
                str4 = "deal";
                str6 = "HalfScreenAddBrandController";
                SnsMethodCalculate.markEndTimeMs("dealRetOk", str5);
            } else {
                Context context2 = fVar2.f265465c;
                if ((context2 instanceof Activity) && ((Activity) context2).isFinishing()) {
                    m2.s("HalfScreenAddBrandController", "dealRetOk, isFinishing return", null);
                    SnsMethodCalculate.markEndTimeMs("dealRetOk", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
                    str3 = "access$500";
                    str5 = "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController";
                    str4 = "deal";
                    str6 = "HalfScreenAddBrandController";
                } else {
                    pw3.j jVar = fVar2.f265469g;
                    if (jVar.f331502e == 0) {
                        Context context3 = fVar2.f265465c;
                        SnsMethodCalculate.markStartTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdAddBrandHalfScreenHelper");
                        if (context3 == null || (viewInflate = LayoutInflater.from(context3).inflate(R.layout.dur, (ViewGroup) null)) == null) {
                            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdAddBrandHalfScreenHelper");
                            str7 = "dealRetOk";
                            str3 = "access$500";
                            str8 = "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController";
                            str4 = "deal";
                            str6 = "HalfScreenAddBrandController";
                            fVar2 = fVar;
                        } else {
                            i1 i1Var2 = new i1(context3, 1, false);
                            i1Var2.r(viewInflate, true);
                            i1Var2.M1 = true;
                            i1Var2.e(true);
                            WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.close_icon);
                            AppCompatButton appCompatButton = (AppCompatButton) viewInflate.findViewById(R.id.rsc);
                            appCompatButton.setText(context3.getString(R.string.mt9));
                            float fB = is4.a.b(context3, 17) * is4.a.q(context3);
                            TextView textView = (TextView) viewInflate.findViewById(R.id.re0);
                            str3 = "access$500";
                            textView.setText(context3.getString(R.string.d1w));
                            textView.setTextSize(0, fB);
                            oj.o0(textView.getPaint(), 0.8f);
                            MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) viewInflate.findViewById(R.id.awq);
                            z.h(jVar.f331499b, mMRoundCornerImageView);
                            TextView textView2 = (TextView) viewInflate.findViewById(R.id.aws);
                            textView2.setText(jVar.f331500c);
                            kotlin.jvm.internal.o.d(mMRoundCornerImageView);
                            SnsMethodCalculate.markStartTimeMs("resizeBrandName", "com.tencent.mm.plugin.sns.ad.halfscreen.AdAddBrandHalfScreenHelper");
                            str4 = "deal";
                            ViewTreeObserver viewTreeObserver = viewInflate.getViewTreeObserver();
                            if (viewTreeObserver != null) {
                                str6 = "HalfScreenAddBrandController";
                                i1Var = i1Var2;
                                str7 = "dealRetOk";
                                str11 = "resizeBrandName";
                                str8 = "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController";
                                str10 = "com.tencent.mm.plugin.sns.ad.halfscreen.AdAddBrandHalfScreenHelper";
                                str9 = "showBottomSheet";
                                viewTreeObserver.addOnPreDrawListener(new ir3.a(viewInflate, context3, mMRoundCornerImageView, textView2, fB));
                            } else {
                                str9 = "showBottomSheet";
                                str8 = "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController";
                                str6 = "HalfScreenAddBrandController";
                                str10 = "com.tencent.mm.plugin.sns.ad.halfscreen.AdAddBrandHalfScreenHelper";
                                i1Var = i1Var2;
                                str7 = "dealRetOk";
                                str11 = "resizeBrandName";
                            }
                            SnsMethodCalculate.markEndTimeMs(str11, str10);
                            ((TextView) viewInflate.findViewById(R.id.rdw)).setText(jVar.f331501d);
                            weImageView.setOnClickListener(new ir3.b(i1Var));
                            appCompatButton.setOnClickListener(new ir3.c(i1Var, context3, str2));
                            i1Var.u();
                            SnsMethodCalculate.markEndTimeMs(str9, str10);
                            fVar2 = fVar;
                        }
                    } else {
                        str7 = "dealRetOk";
                        str3 = "access$500";
                        str8 = "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController";
                        str4 = "deal";
                        str6 = "HalfScreenAddBrandController";
                        f(fVar2.f265465c, str2);
                    }
                    str5 = str8;
                    SnsMethodCalculate.markEndTimeMs(str7, str5);
                }
            }
            SnsMethodCalculate.markStartTimeMs("processUpdateContact", str5);
            if (a3.q()) {
                m2.j(str6, "updateContact, main, respUsername = " + str2, null);
                SnsMethodCalculate.markStartTimeMs("updateContact", str5);
                d3 d3Var = fVar2.f265466d;
                if (d3Var != null && fVar2.f265467e != null) {
                    d3Var.Q2();
                    fVar2.f265466d.c2(str2);
                    ((t0) t0.f344539d).g(new a(fVar2));
                }
                SnsMethodCalculate.markEndTimeMs("updateContact", str5);
            } else {
                String str12 = str6;
                if (a3.v()) {
                    AdLandingPagesProxy.getInstance().updateContact(str2);
                    m2.j(str12, "updateContact, tools, respUsername = " + str2, null);
                } else {
                    m2.e(str12, "updateContact, process err", null);
                }
            }
            SnsMethodCalculate.markEndTimeMs("processUpdateContact", str5);
            fVar2.d(i18, 1, str2);
        } else {
            str3 = "access$500";
            str4 = "deal";
            str5 = "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController";
            if (i17 == -44) {
                fVar2.e(false, str2);
                fVar2.d(i18, 2, str2);
            } else if (i17 == -87) {
                e1.r(context, context.getString(R.string.bc5), "");
                fVar2.d(i18, 2, str2);
            } else if (i17 == -101) {
                fVar2.e(false, str2);
                fVar2.d(i18, 2, str2);
            } else if (i17 == -2) {
                if (x8.K0(str)) {
                    fVar2.e(false, str2);
                } else {
                    e1.x(context, str, context.getString(R.string.yv), context.getString(R.string.x1), null);
                }
                fVar2.d(i18, 2, str2);
            } else if (i17 == -160) {
                fVar2.e(false, str2);
                fVar2.d(i18, 2, str2);
            } else {
                fVar2.e(false, str2);
                fVar2.d(i18, 2, str2);
            }
        }
        SnsMethodCalculate.markEndTimeMs(str4, str5);
        SnsMethodCalculate.markEndTimeMs(str3, str5);
    }

    public static /* synthetic */ d3 c(f fVar) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        d3 d3Var = fVar.f265466d;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        return d3Var;
    }

    public static void f(Context context, String str) {
        SnsMethodCalculate.markStartTimeMs("jumpChattingUI", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        if (context == null || x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("jumpChattingUI", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", str);
        intent.putExtra("key_has_add_contact", true);
        intent.putExtra("finish_direct", true);
        intent.setClassName(context, "com.tencent.mm.ui.chatting.ChattingUI");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/controller/HalfScreenAddBrandController", "jumpChattingUI", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/sns/controller/HalfScreenAddBrandController", "jumpChattingUI", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        SnsMethodCalculate.markEndTimeMs("jumpChattingUI", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
    }

    public void d(int i16, int i17, String str) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("addBrandReport", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        int i18 = 2;
        try {
            if (i17 == 2) {
                if (i16 == 182) {
                    g0.INSTANCE.y(1612, 170);
                } else {
                    g0.INSTANCE.y(1612, r.CTRL_INDEX);
                }
            }
            boolean z16 = true;
            if (i16 == 0) {
                i18 = 1;
            } else if (i16 == 182) {
                i18 = 3;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("enterType", i18);
            jSONObject2.put("result", i17);
            boolean z17 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            jSONObject2.put("brandUsername", str);
            SnsMethodCalculate.markStartTimeMs("isCanvasFromFinder", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
            int i19 = this.f265474l;
            if (i19 != 24 && i19 != 30) {
                z16 = false;
            }
            SnsMethodCalculate.markEndTimeMs("isCanvasFromFinder", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
            if (z16 && !TextUtils.isEmpty(this.f265475m)) {
                jSONObject2.put("canvasDynamicInfo", this.f265475m);
            }
            jSONObject.put("extInfo", jSONObject2);
            jSONObject.put("uxinfo", this.f265471i);
            jSONObject.put("snsid", this.f265473k);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            jSONObject.put("adExtInfo", this.f265472j);
            String string = jSONObject.toString();
            l0.a("timeline_ad_half_screen_quickly_add_brand_result", string);
            m2.j("HalfScreenAddBrandController", "addBrandReport timeline_ad_half_screen_quickly_add_brand_result, content=" + string, null);
        } catch (Exception e16) {
            m2.e("HalfScreenAddBrandController", "addBrandReport exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("addBrandReport", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
    }

    public final void e(boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("dealRet", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        Context context = this.f265465c;
        if (context == null) {
            m2.j("HalfScreenAddBrandController", "context is null", null);
            SnsMethodCalculate.markEndTimeMs("dealRet", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            m2.s("HalfScreenAddBrandController", "dealRet, isFinishing return", null);
            SnsMethodCalculate.markEndTimeMs("dealRet", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
            return;
        }
        if (!z16 || x8.K0(str)) {
            Context context2 = this.f265465c;
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context2);
            b4Var.f198353c = context2.getString(R.string.j7g);
            b4Var.c();
        } else {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", str);
            intent.putExtra("key_has_add_contact", true);
            intent.putExtra("finish_direct", true);
            intent.setClassName(this.f265465c, "com.tencent.mm.ui.chatting.ChattingUI");
            Context context3 = this.f265465c;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/plugin/sns/controller/HalfScreenAddBrandController", "dealRet", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context3.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context3, "com/tencent/mm/plugin/sns/controller/HalfScreenAddBrandController", "dealRet", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        SnsMethodCalculate.markEndTimeMs("dealRet", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
    }

    public void g(Context context, SnsInfo snsInfo, AdClickActionInfo adClickActionInfo, int i16, h7 h7Var, d3 d3Var, au3.k kVar) {
        SnsMethodCalculate.markStartTimeMs("setData", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
        this.f265464b = adClickActionInfo;
        this.f265465c = context;
        this.f265467e = h7Var;
        this.f265466d = d3Var;
        this.f265463a = kVar;
        this.f265473k = String.valueOf(l0.u0(snsInfo.getSnsId()));
        this.f265471i = snsInfo.getUxinfo();
        this.f265472j = snsInfo.getAdXml().adExtInfo;
        pw3.j jVar = new pw3.j();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.data.AddBrandUIData");
        if (adClickActionInfo == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.data.AddBrandUIData");
        } else {
            String str = adClickActionInfo.M;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            jVar.f331498a = str;
            String str2 = adClickActionInfo.N;
            if (str2 == null) {
                str2 = "";
            }
            jVar.f331499b = str2;
            String str3 = adClickActionInfo.O;
            if (str3 == null) {
                str3 = "";
            }
            jVar.f331500c = str3;
            String str4 = adClickActionInfo.P;
            jVar.f331501d = str4 != null ? str4 : "";
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.data.AddBrandUIData");
        }
        this.f265469g = jVar;
        SnsMethodCalculate.markEndTimeMs("setData", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
    }
}
