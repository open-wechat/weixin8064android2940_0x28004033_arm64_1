package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsRatioView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class qa implements View.OnClickListener {

    /* renamed from: d */
    public final Context f160349d;

    /* renamed from: e */
    public final View f160350e;

    /* renamed from: f */
    public final TextView f160351f;

    /* renamed from: g */
    public final TextView f160352g;

    /* renamed from: h */
    public final TextView f160353h;

    /* renamed from: i */
    public final View f160354i;

    /* renamed from: m */
    public final Button f160355m;

    /* renamed from: n */
    public final Button f160356n;

    /* renamed from: o */
    public final View f160357o;

    /* renamed from: p */
    public final SnsRatioView f160358p;

    /* renamed from: q */
    public final TextView f160359q;

    /* renamed from: r */
    public final TextView f160360r;

    /* renamed from: s */
    public final com.tencent.mm.plugin.sns.ui.listener.i f160361s;

    /* renamed from: t */
    public final int f160362t;

    /* renamed from: u */
    public final int f160363u;

    /* renamed from: v */
    public final int f160364v;

    /* renamed from: w */
    public final int f160365w;

    public qa(Context context, View view, com.tencent.mm.plugin.sns.ui.listener.i iVar) {
        this.f160362t = Color.parseColor("#1A000000");
        this.f160363u = Color.parseColor("#FFFFFFFF");
        this.f160364v = Color.parseColor("#E6000000");
        this.f160365w = Color.parseColor("#4D000000");
        this.f160349d = context;
        this.f160361s = iVar;
        this.f160350e = view.findViewById(R.id.p8t);
        this.f160362t = context.getResources().getColor(R.color.a5h);
        this.f160363u = context.getResources().getColor(R.color.a5e);
        this.f160364v = context.getResources().getColor(R.color.a5i);
        this.f160365w = context.getResources().getColor(R.color.a5f);
        this.f160351f = (TextView) view.findViewById(R.id.p_c);
        this.f160352g = (TextView) view.findViewById(R.id.p9y);
        this.f160353h = (TextView) view.findViewById(R.id.p94);
        this.f160354i = view.findViewById(R.id.p8d);
        Button button = (Button) view.findViewById(R.id.p8e);
        this.f160355m = button;
        Button button2 = (Button) view.findViewById(R.id.p8f);
        this.f160356n = button2;
        this.f160357o = view.findViewById(R.id.lig);
        SnsRatioView snsRatioView = (SnsRatioView) view.findViewById(R.id.p_2);
        this.f160358p = snsRatioView;
        this.f160359q = (TextView) view.findViewById(R.id.p_e);
        this.f160360r = (TextView) view.findViewById(R.id.p_f);
        button.setOnClickListener(this);
        button2.setOnClickListener(this);
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 4);
        int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
        int iB3 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
        snsRatioView.getClass();
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsRatioView");
        snsRatioView.f161064o.setAntiAlias(true);
        snsRatioView.f161065p.setAntiAlias(true);
        snsRatioView.f161058f = iB;
        snsRatioView.f161061i = Math.max(iB, iB3);
        snsRatioView.f161059g = 70;
        snsRatioView.f161060h = iB2;
        float f16 = iB;
        float[] fArr = snsRatioView.f161066q;
        fArr[0] = f16;
        fArr[1] = f16;
        fArr[2] = f16;
        fArr[3] = f16;
        fArr[4] = f16;
        fArr[5] = f16;
        fArr[6] = f16;
        fArr[7] = f16;
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsRatioView");
    }

    public static com.tencent.mm.plugin.sns.storage.e a(String str, String str2) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("getAdVoteInfoExtFromWebUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
        SnsMethodCalculate.markStartTimeMs("getSnsAdVoteResultInfo", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strJ = rg0.j1.b().j();
        StringBuilder sb6 = new StringBuilder();
        String string = "";
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        if (strJ == null) {
            strJ = "";
        }
        sb6.append(strJ);
        if (sb6.length() > 0) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("SnsAdVote", 0).getString(sb6.toString() + "_voteRet", "");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("StorageHelper", "getSnsAdVoteResultInfo, key is empty", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("StorageHelper", "getSnsAdVoteResultInfo, ret=" + string + ", timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        SnsMethodCalculate.markEndTimeMs("getSnsAdVoteResultInfo", "com.tencent.mm.plugin.sns.storage.StorageHelper");
        try {
            if (!TextUtils.isEmpty(string)) {
                JSONArray jSONArray = new JSONArray(string);
                if (jSONArray.length() == 0) {
                    SnsMethodCalculate.markEndTimeMs("getAdVoteInfoExtFromWebUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
                    return null;
                }
                com.tencent.mm.plugin.sns.storage.e eVar = new com.tencent.mm.plugin.sns.storage.e();
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    com.tencent.mm.plugin.sns.storage.f fVar = new com.tencent.mm.plugin.sns.storage.f();
                    fVar.f156251a = jSONObject.optString(gl.d4.COL_ID);
                    fVar.f156252b = jSONObject.optInt("scoring");
                    jSONObject.optInt("friends");
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("friendsList");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                            fVar.f156253c.add(jSONArrayOptJSONArray.getString(i17));
                        }
                    }
                    eVar.f156246a.add(fVar);
                }
                SnsMethodCalculate.markEndTimeMs("getAdVoteInfoExtFromWebUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
                return eVar;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdCardVoteCtrl", "getAdVoteInfoExtFromWebUpdate, exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getAdVoteInfoExtFromWebUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
        return null;
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("hideVoteInfoView", "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
        if (this.f160350e.getVisibility() != 8) {
            View view = this.f160350e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "hideVoteInfoView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "hideVoteInfoView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("hideVoteInfoView", "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
    }

    public void c(SnsInfo snsInfo, Object obj) {
        String str;
        ADXml adXml;
        com.tencent.mm.plugin.sns.storage.s sVar;
        String uxinfo;
        String str2;
        int iB;
        boolean z16;
        int i16;
        Button button = this.f160356n;
        Button button2 = this.f160355m;
        TextView textView = this.f160360r;
        TextView textView2 = this.f160359q;
        SnsRatioView snsRatioView = this.f160358p;
        SnsMethodCalculate.markStartTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
        try {
            button2.setTag(obj);
            button.setTag(obj);
            adXml = snsInfo.getAdXml();
            sVar = snsInfo.getAdXml().adVoteInfo;
            uxinfo = snsInfo.getUxinfo();
            str2 = sVar.f156383a;
            iB = com.tencent.mm.plugin.sns.storage.r2.b(str2, uxinfo);
            str = "refreshUI";
            z16 = iB > 0;
        } catch (Exception e16) {
            e = e16;
            str = "refreshUI";
        }
        try {
            com.tencent.mm.plugin.sns.storage.e eVarA = a(str2, uxinfo);
            if (eVarA == null) {
                com.tencent.mm.sdk.platformtools.m2.j("SnsAdCardVoteCtrl", "fillVoteInfoView, web voteResult == null, snsId=" + snsInfo.getSnsId(), null);
                eVarA = snsInfo.getAdInfo().adVoteInfoExt;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("SnsAdCardVoteCtrl", "fillVoteInfoView, web voteResult != null, snsId=" + snsInfo.getSnsId(), null);
            }
            boolean zIsEmpty = TextUtils.isEmpty(adXml.adCardDesc);
            TextView textView3 = this.f160353h;
            if (zIsEmpty) {
                textView3.setVisibility(8);
            } else {
                textView3.setText(adXml.adCardDesc);
                textView3.setVisibility(0);
            }
            boolean zIsEmpty2 = TextUtils.isEmpty(sVar.f156384b);
            TextView textView4 = this.f160352g;
            if (zIsEmpty2) {
                textView4.setVisibility(8);
            } else {
                textView4.setText(sVar.f156384b);
                textView4.setVisibility(0);
            }
            boolean zIsEmpty3 = TextUtils.isEmpty(adXml.adCardTitle);
            TextView textView5 = this.f160351f;
            if (zIsEmpty3) {
                textView5.setVisibility(8);
                textView4.setVisibility(8);
            } else {
                textView5.setText(adXml.adCardTitle);
                textView5.setVisibility(0);
            }
            ArrayList arrayList = sVar.f156385c;
            String str3 = ((com.tencent.mm.plugin.sns.storage.t) arrayList.get(0)).f156397f;
            String str4 = ((com.tencent.mm.plugin.sns.storage.t) arrayList.get(1)).f156397f;
            String strA = sVar.a(0);
            String strA2 = sVar.a(1);
            if (z16) {
                eVarA.getClass();
                SnsMethodCalculate.markStartTimeMs("getLeftRatio", "com.tencent.mm.plugin.sns.storage.ADInfo$AdVoteInfoExt");
                com.tencent.mm.plugin.sns.storage.f fVarA = eVarA.a(str3);
                com.tencent.mm.plugin.sns.storage.f fVarA2 = eVarA.a(str4);
                int i17 = fVarA == null ? 0 : fVarA.f156252b;
                int i18 = (fVarA2 == null ? 0 : fVarA2.f156252b) + i17;
                if (i18 > 0) {
                    i16 = (i17 * 100) / i18;
                    SnsMethodCalculate.markEndTimeMs("getLeftRatio", "com.tencent.mm.plugin.sns.storage.ADInfo$AdVoteInfoExt");
                } else {
                    SnsMethodCalculate.markEndTimeMs("getLeftRatio", "com.tencent.mm.plugin.sns.storage.ADInfo$AdVoteInfoExt");
                    i16 = 50;
                }
                int i19 = 100 - i16;
                View view = this.f160354i;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "refreshUI", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "refreshUI", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f160357o;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "refreshUI", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "refreshUI", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                snsRatioView.a(i16, i19);
                textView2.setText(strA + " " + i16 + "%");
                StringBuilder sb6 = new StringBuilder();
                sb6.append(i19);
                sb6.append("% ");
                sb6.append(strA2);
                textView.setText(sb6.toString());
                Paint paint = snsRatioView.f161065p;
                Paint paint2 = snsRatioView.f161064o;
                int i26 = this.f160364v;
                int i27 = this.f160365w;
                int i28 = this.f160362t;
                int i29 = this.f160363u;
                if (iB == 1) {
                    SnsMethodCalculate.markStartTimeMs("setBgColor", "com.tencent.mm.plugin.sns.ui.widget.SnsRatioView");
                    paint2.setColor(i28);
                    paint.setColor(i29);
                    snsRatioView.invalidate();
                    SnsMethodCalculate.markEndTimeMs("setBgColor", "com.tencent.mm.plugin.sns.ui.widget.SnsRatioView");
                    textView2.setTextColor(i26);
                    textView.setTextColor(i27);
                } else {
                    SnsMethodCalculate.markStartTimeMs("setBgColor", "com.tencent.mm.plugin.sns.ui.widget.SnsRatioView");
                    paint2.setColor(i29);
                    paint.setColor(i28);
                    snsRatioView.invalidate();
                    SnsMethodCalculate.markEndTimeMs("setBgColor", "com.tencent.mm.plugin.sns.ui.widget.SnsRatioView");
                    textView2.setTextColor(i27);
                    textView.setTextColor(i26);
                }
            } else {
                View view3 = this.f160354i;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "refreshUI", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "refreshUI", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f160357o;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "refreshUI", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "refreshUI", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                button2.setText(strA);
                button.setText(strA2);
            }
        } catch (Exception e17) {
            e = e17;
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdCardVoteCtrl", "fillVoteInfoView, exp:" + Log.getStackTraceString(e), null);
            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("showVoteInfoView", "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
        if (this.f160350e.getVisibility() != 0) {
            View view = this.f160350e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "showVoteInfoView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "showVoteInfoView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("showVoteInfoView", "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Button button = this.f160355m;
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f160361s;
        if (view == button) {
            iVar.Q.onClick(view);
        } else if (view == this.f160356n) {
            iVar.R.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsAdCardVoteCtrl", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdCardVoteCtrl");
    }
}
