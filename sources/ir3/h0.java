package ir3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.l0;
import pw3.x0;
import uq3.e1;
import wk5.n0;

/* loaded from: classes4.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public static final h0 f272200a = new h0();

    public final void a(Context context, e1 e1Var, SnsInfo snsInfo, int i16, di5.a aVar) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper");
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper");
            return;
        }
        if (e1Var == null) {
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper");
            return;
        }
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper");
            return;
        }
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper");
            return;
        }
        int i17 = i16 == 0 ? 1 : 2;
        String strT0 = x0.t0(snsInfo.field_snsId);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("snsid", strT0);
        jSONObject.put("uxinfo", snsInfo.getUxinfo());
        jSONObject.put("adExtInfo", snsInfo.getAdXml().adExtInfo);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i17);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("clickAction", 0);
        jSONObject.put("extInfo", jSONObject2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        l0.a("sns_ad_half_screen_weapp_game_gift_report", string);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dcj, (ViewGroup) null);
        if (viewInflate == null) {
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper");
            return;
        }
        WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.close_icon);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.f43824ph4);
        if (imageView == null) {
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper");
            return;
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.f43825ph5);
        if (textView == null) {
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper");
            return;
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.f43823q35);
        if (textView2 == null) {
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper");
            return;
        }
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.f43822q34);
        if (textView3 == null) {
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper");
            return;
        }
        Button button = (Button) viewInflate.findViewById(R.id.pzg);
        if (button == null) {
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getGameIcon", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
        SnsMethodCalculate.markEndTimeMs("getGameIcon", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
        String str = e1Var.f374887a;
        if (!n0.K(str)) {
            SnsMethodCalculate.markStartTimeMs("getGameIcon", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
            SnsMethodCalculate.markEndTimeMs("getGameIcon", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
            bv3.m.a(str, imageView);
        }
        SnsMethodCalculate.markStartTimeMs("getGameTitle", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
        SnsMethodCalculate.markEndTimeMs("getGameTitle", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
        textView.setText(e1Var.f374888b);
        SnsMethodCalculate.markStartTimeMs("getTipWording", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
        SnsMethodCalculate.markEndTimeMs("getTipWording", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
        textView2.setText(e1Var.f374889c);
        SnsMethodCalculate.markStartTimeMs("getGiftName", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
        SnsMethodCalculate.markEndTimeMs("getGiftName", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
        textView3.setText(e1Var.f374891e);
        SnsMethodCalculate.markStartTimeMs("getButtonTitle", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
        SnsMethodCalculate.markEndTimeMs("getButtonTitle", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
        button.setText(e1Var.f374892f);
        button.setOnClickListener(new f0(e1Var, h0Var, aVar, strT0, snsInfo, i17));
        h0Var.f292782d = new i1(context, 1, false);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
        }
        ViewGroup.LayoutParams layoutParams2 = viewInflate.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = -2;
        }
        i1 i1Var = (i1) h0Var.f292782d;
        if (i1Var != null) {
            i1Var.r(viewInflate, true);
        }
        i1 i1Var2 = (i1) h0Var.f292782d;
        if (i1Var2 != null) {
            i1Var2.M1 = true;
        }
        if (i1Var2 != null) {
            i1Var2.e(true);
        }
        i1 i1Var3 = (i1) h0Var.f292782d;
        if (i1Var3 != null) {
            i1Var3.u();
        }
        weImageView.setOnClickListener(new g0(h0Var));
        SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenWeAppGameHalfScreenHelper");
    }
}
