package ir3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.l0;
import uq3.e1;
import wk5.n0;

/* loaded from: classes4.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f272192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f272193e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f272194f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f272195g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f272196h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f272197i;

    public f0(e1 e1Var, kotlin.jvm.internal.h0 h0Var, di5.a aVar, String str, SnsInfo snsInfo, int i16) {
        this.f272192d = e1Var;
        this.f272193e = h0Var;
        this.f272194f = aVar;
        this.f272195g = str;
        this.f272196h = snsInfo;
        this.f272197i = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        i1 i1Var;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper$showBottomSheet$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/AdOpenWeAppGameHalfScreenHelper$showBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("snsid", this.f272195g);
        SnsInfo snsInfo = this.f272196h;
        jSONObject.put("uxinfo", snsInfo.getUxinfo());
        jSONObject.put("adExtInfo", snsInfo.getAdXml().adExtInfo);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f272197i);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("clickAction", 1);
        jSONObject.put("extInfo", jSONObject2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        l0.a("sns_ad_half_screen_weapp_game_gift_report", string);
        e1 e1Var = this.f272192d;
        e1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getGiftCode", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
        SnsMethodCalculate.markEndTimeMs("getGiftCode", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
        if (!n0.K(e1Var.f374890d)) {
            SnsMethodCalculate.markStartTimeMs("getGiftCode", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
            SnsMethodCalculate.markEndTimeMs("getGiftCode", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
            nr3.k.c(e1Var.f374890d);
        }
        kotlin.jvm.internal.h0 h0Var = this.f272193e;
        i1 i1Var2 = (i1) h0Var.f292782d;
        if ((i1Var2 != null && i1Var2.i()) && (i1Var = (i1) h0Var.f292782d) != null) {
            i1Var.t();
        }
        this.f272194f.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/AdOpenWeAppGameHalfScreenHelper$showBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper$showBottomSheet$1");
    }
}
