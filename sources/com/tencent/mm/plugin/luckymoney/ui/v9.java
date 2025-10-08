package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class v9 extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public static final void B3(v9 v9Var, String str, String str2, int i16, String str3, LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) throws JSONException {
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter;
        Uri.Builder builderAppendQueryParameter2;
        Uri.Builder builderBuildUpon2;
        Uri.Builder builderAppendQueryParameter3;
        Uri.Builder builderAppendQueryParameter4;
        v9Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doClickActionJumpText] action_type: " + i16, null);
        Intent intent = new Intent();
        i13.h.f266214g = i16;
        if (i16 == 2) {
            intent.putExtra("Contact_User", str3);
            intent.putExtra("Contact_Scene", 238);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                Uri uri = Uri.parse(str2);
                String strValueOf = String.valueOf((uri == null || (builderBuildUpon = uri.buildUpon()) == null || (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("fromscene", "1")) == null || (builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("type", "1")) == null) ? null : builderAppendQueryParameter2.build());
                intent.putExtra("biz_profile_enter_from_luck_money_spring_event_url", strValueOf);
                i13.h.f266216i = strValueOf;
            }
            intent.putExtra("force_get_contact", true);
            oq4.l.n(v9Var.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, 2);
            i13.h.a(86, luckyMoneyNewDetailUI != null ? luckyMoneyNewDetailUI.P2 : null);
            return;
        }
        if (i16 != 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "unknow type", null);
            return;
        }
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(10, 2, 32, intent);
        intent.putExtra("finder_username", str3);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "same_receive_link is null", null);
        } else {
            Uri uri2 = Uri.parse(str2);
            String strValueOf2 = String.valueOf((uri2 == null || (builderBuildUpon2 = uri2.buildUpon()) == null || (builderAppendQueryParameter3 = builderBuildUpon2.appendQueryParameter("fromscene", "1")) == null || (builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("type", "2")) == null) ? null : builderAppendQueryParameter4.build());
            intent.putExtra("key_same_receive_link", strValueOf2);
            i13.h.f266216i = strValueOf2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "same_receive_link is ".concat(strValueOf2), null);
        }
        intent.putExtra("key_packet_id", str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("redbag_scene", 1);
            jSONObject.put("coverid", str);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "jump finder error, ", th6);
        }
        intent.putExtra("key_extra_info", jSONObject.toString());
        intent.putExtra("key_enter_profile_type", 52);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.t(v9Var.getContext(), intent);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("red_cover_id", str);
            jSONObject2.put("finderusername", str3);
            jSONObject2.put("red_cover_type", 1);
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "jump finder error, ", th7);
        }
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Ia("red_cover_link", 1, jSONObject2, null);
        v9Var.getContext().overridePendingTransition(R.anim.ea, R.anim.e6);
        i13.h.a(82, luckyMoneyNewDetailUI != null ? luckyMoneyNewDetailUI.P2 : null);
    }

    public final void C3(int i16, String str, String str2, String str3, String str4, LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        String str5;
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI2;
        int i17;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doShowTopLinkArea] actionType\uff1a" + i16 + " , actionJumpText\uff1a" + str + " , appUsername\uff1a" + str2 + ", sameReceiveLink: " + str3 + " , packetId\uff1a" + str4, null);
        i13.h.f266218k = i16;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doShowTopLinkArea] actionJumpText is null ,return", null);
            View view = luckyMoneyNewDetailUI != null ? luckyMoneyNewDetailUI.mToplinkArea : null;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUIFunctionUIC", "doShowTopLinkArea", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUIFunctionUIC", "doShowTopLinkArea", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = luckyMoneyNewDetailUI != null ? luckyMoneyNewDetailUI.mToplinkArea : null;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUIFunctionUIC", "doShowTopLinkArea", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUIFunctionUIC", "doShowTopLinkArea", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            i13.h.f266215h = 0;
            i13.h.f266216i = "";
        } else {
            i13.h.f266215h = 1;
        }
        if (luckyMoneyNewDetailUI != null && (textView4 = luckyMoneyNewDetailUI.f137533v2) != null) {
            textView4.setText(R.string.gki);
        }
        com.tencent.mm.wallet_core.ui.a0 a0Var = new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new q9(this, str4, str3, i16, str2, luckyMoneyNewDetailUI), true);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            com.tencent.mm.wallet_core.ui.r1.y0(luckyMoneyNewDetailUI != null ? luckyMoneyNewDetailUI.f137527t2 : null, str, 0, str != null ? str.length() : 0, a0Var, getContext());
            luckyMoneyNewDetailUI2 = luckyMoneyNewDetailUI;
            str5 = "MicroMsg.LuckyMoneyNewDetailUIFunctionUIC";
            i17 = 0;
        } else {
            Drawable drawable = getResources().getDrawable(R.raw.lucky_money_red_envelope_filled);
            if (drawable != null) {
                drawable.setColorFilter(getResources().getColor(R.color.a2z), PorterDuff.Mode.SRC_ATOP);
            }
            float fQ = is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (com.tencent.mm.ui.oj.M(fQ, is4.a.u(com.tencent.mm.sdk.platformtools.a3.f181960a)) || com.tencent.mm.ui.oj.M(fQ, is4.a.v(com.tencent.mm.sdk.platformtools.a3.f181960a))) {
                fQ = is4.a.t(com.tencent.mm.sdk.platformtools.a3.f181960a);
            }
            int iA = (int) (com.tencent.mm.ui.lk.a(getContext(), 16) * fQ);
            if (drawable != null) {
                drawable.setBounds(0, 0, iA, iA);
            }
            com.tencent.mm.plugin.remittance.ui.j jVar = new com.tencent.mm.plugin.remittance.ui.j(drawable);
            String str6 = str + "  " + getString(R.string.m4_);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str6);
            str5 = "MicroMsg.LuckyMoneyNewDetailUIFunctionUIC";
            com.tencent.mm.wallet_core.ui.a0 a0Var2 = new com.tencent.mm.wallet_core.ui.a0(getResources().getColor(R.color.a2z), getResources().getColor(R.color.a9e), new r9(this, str4, str3, i16, str2, luckyMoneyNewDetailUI));
            if (str != null) {
                spannableStringBuilder.setSpan(a0Var, 0, str.length(), 17);
                spannableStringBuilder.setSpan(jVar, str.length() + 1, str.length() + 2, 17);
                spannableStringBuilder.setSpan(a0Var2, str.length() + 2, str6.length(), 18);
            }
            luckyMoneyNewDetailUI2 = luckyMoneyNewDetailUI;
            i17 = 0;
            if (luckyMoneyNewDetailUI2 != null && (textView3 = luckyMoneyNewDetailUI2.f137527t2) != null) {
                textView3.setClickable(true);
            }
            if (luckyMoneyNewDetailUI2 != null && (textView2 = luckyMoneyNewDetailUI2.f137527t2) != null) {
                textView2.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(getContext()));
            }
            if (luckyMoneyNewDetailUI2 != null && (textView = luckyMoneyNewDetailUI2.f137527t2) != null) {
                textView.setText(spannableStringBuilder);
            }
        }
        if (i16 == 2) {
            if (((luckyMoneyNewDetailUI2 == null || !luckyMoneyNewDetailUI2.f137497i) ? i17 : 1) == 0) {
                i13.h.a(85, luckyMoneyNewDetailUI2 != null ? luckyMoneyNewDetailUI2.P2 : null);
                if (luckyMoneyNewDetailUI2 == null) {
                    return;
                }
                luckyMoneyNewDetailUI2.f137497i = true;
                return;
            }
            return;
        }
        if (i16 != 4) {
            return;
        }
        if (((luckyMoneyNewDetailUI2 == null || !luckyMoneyNewDetailUI2.f137494h) ? i17 : 1) == 0) {
            i13.h.a(81, luckyMoneyNewDetailUI2 != null ? luckyMoneyNewDetailUI2.P2 : null);
            if (luckyMoneyNewDetailUI2 != null) {
                luckyMoneyNewDetailUI2.f137494h = true;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("red_cover_id", str4);
            jSONObject.put("finderusername", str2);
            jSONObject.put("red_cover_type", 1);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(str5, "jump finder error, ", th6);
        }
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Ia("red_cover_link", i17, jSONObject, null);
    }
}
