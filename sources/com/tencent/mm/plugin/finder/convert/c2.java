package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.EmotionPageStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class c2 extends e2 {

    /* renamed from: e */
    public final Activity f97481e;

    /* renamed from: f */
    public final String f97482f;

    /* renamed from: g */
    public final boolean f97483g;

    /* renamed from: h */
    public boolean f97484h;

    public c2(Activity activity, String finderUserName, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        this.f97481e = activity;
        this.f97482f = finderUserName;
        this.f97483g = z16;
    }

    @Override // com.tencent.mm.plugin.finder.convert.e2, c75.r
    public int e() {
        return R.layout.age;
    }

    @Override // com.tencent.mm.plugin.finder.convert.e2, c75.r
    /* renamed from: n */
    public void h(c75.s0 holder, sf2.m0 item, int i16, int i17, boolean z16, List list) {
        Map linkedHashMap;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String stringExtra;
        Intent intent;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        try {
            Context context = holder.f20431e;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("key_biz_passthrough_info")) == null) {
                stringExtra = "{}";
            }
            linkedHashMap = zs4.b.e(new JSONObject(stringExtra), b2.f97415d);
        } catch (Exception unused) {
            linkedHashMap = new LinkedHashMap();
        }
        LinearLayout linearLayout = (LinearLayout) holder.n(R.id.sah);
        Object obj = linkedHashMap.get("enterHasRedDot");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 0;
        Object obj2 = linkedHashMap.get("sdkRequestID");
        String strValueOf = obj2 instanceof String ? (String) obj2 : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        String str = strValueOf;
        Object obj3 = linkedHashMap.get("emoticonEnterScene");
        Integer num2 = obj3 instanceof Integer ? (Integer) obj3 : null;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        boolean z17 = this.f97483g;
        if (z17) {
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
        }
        FlexboxLayout flexboxLayout = (FlexboxLayout) holder.n(R.id.hq4);
        flexboxLayout.post(new a2(flexboxLayout, item, holder, this, str));
        if (!this.f97484h) {
            com.tencent.mm.feature.emoji.api.s5 s5Var = (com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class);
            Activity context2 = this.f97481e;
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            String username = ((com.tencent.mm.plugin.finder.profile.uic.n2) zVar.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.profile.uic.n2.class)).getUsername();
            ((com.tencent.mm.feature.emoji.b0) s5Var).getClass();
            EmotionPageStruct emotionPageStruct = new EmotionPageStruct();
            emotionPageStruct.f53318d = 4;
            emotionPageStruct.f53320f = iIntValue2;
            emotionPageStruct.f53321g = 56;
            emotionPageStruct.f53329o = emotionPageStruct.b("FinderUserName", username, true);
            emotionPageStruct.k();
            this.f97484h = true;
        }
        View viewN = holder.n(R.id.ovq);
        ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.leftMargin = 0;
            marginLayoutParams = marginLayoutParams2;
        } else {
            marginLayoutParams = null;
        }
        viewN.setLayoutParams(marginLayoutParams);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (!(str.length() == 0)) {
            String ProductID = item.f355462d.f239852d;
            kotlin.jvm.internal.o.f(ProductID, "ProductID");
            map.put("pid", ProductID);
            map.put("emoticon_type", 2);
            map.put("emoticon_enter_scene", Integer.valueOf(iIntValue2));
            map.put("pos_id", Integer.valueOf(i16));
            map.put("emoticon_user_type", z17 ? "1" : "2");
            map.put("enter_isred", Integer.valueOf(iIntValue));
            map.put("emoitcon_sessionid", str);
            qq1.c cVar = qq1.c.MainUI;
            map2.put("page_id", 50102);
            map2.put("page_name", "FinderProfileMainTab");
            map.put("cur_page", map2);
        }
        if (str.length() > 0) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.itemView, "finder_profile_emoticon_cell");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(holder.itemView, 40, 10, false);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(holder.itemView, map);
        }
    }
}
