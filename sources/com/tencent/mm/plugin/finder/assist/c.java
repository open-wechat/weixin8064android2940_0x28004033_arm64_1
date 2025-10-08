package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import wq4.a04;
import wq4.al2;
import wq4.ix3;
import wq4.le2;
import wq4.mx3;
import wq4.se2;
import wq4.zc2;
import wq4.zd2;
import wq4.zg0;

/* loaded from: classes2.dex */
public final class c extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ j0 f96562d;

    /* renamed from: e */
    public final /* synthetic */ Context f96563e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f96564f;

    /* renamed from: g */
    public final /* synthetic */ DataBuffer f96565g;

    /* renamed from: h */
    public final /* synthetic */ al2 f96566h;

    /* renamed from: i */
    public final /* synthetic */ String f96567i;

    /* renamed from: m */
    public final /* synthetic */ JSONObject f96568m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(j0 j0Var, Context context, BaseFinderFeed baseFinderFeed, DataBuffer dataBuffer, al2 al2Var, String str, JSONObject jSONObject) {
        super(2);
        this.f96562d = j0Var;
        this.f96563e = context;
        this.f96564f = baseFinderFeed;
        this.f96565g = dataBuffer;
        this.f96566h = al2Var;
        this.f96567i = str;
        this.f96568m = jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String string;
        String nickName;
        zd2 object_extend;
        le2 le2Var;
        zd2 object_extend2;
        zc2 zc2Var;
        String string2;
        FinderItem feedObject;
        FinderItem feedObject2;
        FinderItem feedObject3;
        Intent intent;
        FinderItem feedObject4;
        FinderObject feedObject5;
        FinderItem feedObject6;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent intent2 = (Intent) obj2;
        Context context = this.f96563e;
        int integer = this.f96566h.getInteger(5);
        if (intent2 == null) {
            intent2 = new Intent();
        }
        this.f96562d.getClass();
        BaseFinderFeed baseFinderFeed = this.f96564f;
        boolean z16 = baseFinderFeed instanceof BaseFinderFeed;
        BaseFinderFeed baseFinderFeed2 = z16 ? baseFinderFeed : null;
        intent2.putExtra("CURRENT_FEED_ID", (baseFinderFeed2 == null || (feedObject6 = baseFinderFeed2.getFeedObject()) == null) ? 0L : feedObject6.getId());
        BaseFinderFeed baseFinderFeed3 = z16 ? baseFinderFeed : null;
        intent2.putExtra("key_ad_flag", (baseFinderFeed3 == null || (feedObject4 = baseFinderFeed3.getFeedObject()) == null || (feedObject5 = feedObject4.getFeedObject()) == null) ? 0 : feedObject5.getAdFlag());
        intent2.putExtra("LAUNCH_WITH_ANIM", zBooleanValue);
        intent2.putExtra("KEY_PARAMS_NOT_KEEP_CUR_LIVE", true);
        intent2.putExtra("KEY_ENTER_LIVE_BACK_NEED_MINI_WINDOW", false);
        JSONObject jSONObject = this.f96568m;
        String str = "";
        if (jSONObject == null || (string = jSONObject.toString()) == null) {
            string = "";
        }
        intent2.putExtra("key_chnl_extra", string);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        String stringExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getStringExtra("key_jsapi_bypass");
        if ((stringExtra == null || stringExtra.length() == 0) == false) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enterLive, byPass:" + stringExtra, null);
            try {
                JSONObject jSONObject2 = new JSONObject(stringExtra);
                intent2.putExtra("key_enter_live_param_by_pass_type", jSONObject2.optInt("by_pass_type"));
                intent2.putExtra("key_enter_live_param_by_pass_info", jSONObject2.optString("by_pass_info"));
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.ActivityRouter", th6, "byPassJson error", new Object[0]);
            }
        }
        BaseFinderFeed baseFinderFeed4 = z16 ? baseFinderFeed : null;
        FinderObject feedObject7 = (baseFinderFeed4 == null || (feedObject3 = baseFinderFeed4.getFeedObject()) == null) ? null : feedObject3.getFeedObject();
        if (integer != 0 && feedObject7 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enterLiveVisitorUI rewrite commentScene:" + integer + " sessionBuffer:" + feedObject7.getSessionBuffer(), null);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((fk2.f3) mVarC).se(feedObject7, integer, null);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f96565g);
        oh5.l lVarDa = ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).da(arrayList, baseFinderFeed);
        List list = (List) lVarDa.f319907d;
        int iIntValue = ((Number) lVarDa.f319908e).intValue();
        zg0 zg0Var = new zg0();
        zg0Var.set(0, "");
        zg0Var.set(1, "");
        zg0Var.set(2, Boolean.FALSE);
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        mx3 mx3Var = new mx3();
        mx3Var.set(1, Integer.valueOf(integer));
        BaseFinderFeed baseFinderFeed5 = z16 ? baseFinderFeed : null;
        if (baseFinderFeed5 == null || (feedObject2 = baseFinderFeed5.getFeedObject()) == null || (nickName = feedObject2.getNickName()) == null) {
            nickName = "";
        }
        mx3Var.set(2, nickName);
        BaseFinderFeed baseFinderFeed6 = z16 ? baseFinderFeed : null;
        mx3Var.set(5, (baseFinderFeed6 == null || (feedObject = baseFinderFeed6.getFeedObject()) == null) ? null : feedObject.getFeedObject());
        zg0Var.set(6, mx3Var);
        a04 a04Var = new a04();
        if (feedObject7 != null && (object_extend2 = feedObject7.getObject_extend()) != null && (zc2Var = (zc2) object_extend2.getCustom(4)) != null && (string2 = zc2Var.getString(2)) != null) {
            str = string2;
        }
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        a04Var.set(1, new com.tencent.mm.protobuf.g(bytes, 0, bytes.length));
        Boolean bool = Boolean.TRUE;
        a04Var.set(25, bool);
        if (feedObject7 != null && (object_extend = feedObject7.getObject_extend()) != null && (le2Var = (le2) object_extend.getCustom(12)) != null && ((se2) le2Var.getCustom(10)) != null) {
            se2 se2Var = new se2();
            jm2.m1 m1Var = jm2.m1.f281151h;
            se2Var.set(0, Integer.valueOf(((Boolean) m1Var.k(feedObject7).f319907d).booleanValue() ? 1 : 0));
            se2Var.set(1, Integer.valueOf(m1Var.l(feedObject7)));
            se2Var.set(3, m1Var.h(feedObject7));
            a04Var.set(30, new com.tencent.mm.protobuf.g(se2Var.toByteArray()));
        }
        a04Var.set(32, this.f96567i);
        a04Var.set(33, bool);
        zg0Var.set(7, a04Var);
        ix3 ix3Var = new ix3();
        a04 a04Var2 = (a04) zg0Var.getCustom(7);
        ix3Var.set(0, a04Var2 != null ? a04Var2.getByteString(1) : null);
        sf2.f1 f1Var = baseFinderFeed instanceof sf2.f1 ? (sf2.f1) baseFinderFeed : null;
        ix3Var.set(1, f1Var != null ? f1Var.f355338f : null);
        zg0Var.set(8, ix3Var);
        ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ma(context, intent2, list, iIntValue, zg0Var, null);
        return oh5.f0.f319900a;
    }
}
