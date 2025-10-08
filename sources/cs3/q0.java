package cs3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ bs3.b f205812d;

    /* renamed from: e */
    public final /* synthetic */ String f205813e;

    /* renamed from: f */
    public final /* synthetic */ String f205814f;

    /* renamed from: g */
    public final /* synthetic */ String f205815g;

    /* renamed from: h */
    public final /* synthetic */ int f205816h;

    /* renamed from: i */
    public final /* synthetic */ String f205817i;

    /* renamed from: m */
    public final /* synthetic */ String f205818m;

    /* renamed from: n */
    public final /* synthetic */ String f205819n;

    /* renamed from: o */
    public final /* synthetic */ String f205820o;

    /* renamed from: p */
    public final /* synthetic */ r0 f205821p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(bs3.b bVar, String str, String str2, String str3, int i16, String str4, String str5, String str6, String str7, r0 r0Var) {
        super(2);
        this.f205812d = bVar;
        this.f205813e = str;
        this.f205814f = str2;
        this.f205815g = str3;
        this.f205816h = i16;
        this.f205817i = str4;
        this.f205818m = str5;
        this.f205819n = str6;
        this.f205820o = str7;
        this.f205821p = r0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenBusinessChat$doAction$2");
        int iIntValue = ((Number) obj).intValue();
        String subBizName = (String) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenBusinessChat$doAction$2");
        kotlin.jvm.internal.o.g(subBizName, "subBizName");
        if (iIntValue == 0) {
            u2 u2Var = u2.f205855a;
            Activity activityA = this.f205812d.a();
            String username = this.f205813e;
            kotlin.jvm.internal.o.f(username, "$username");
            String appId = this.f205814f;
            kotlin.jvm.internal.o.f(appId, "$appId");
            String sessionFrom = this.f205815g;
            kotlin.jvm.internal.o.f(sessionFrom, "$sessionFrom");
            int i16 = this.f205816h;
            String sendMessageTitle = this.f205817i;
            kotlin.jvm.internal.o.f(sendMessageTitle, "$sendMessageTitle");
            String sendMessagePath = this.f205818m;
            kotlin.jvm.internal.o.f(sendMessagePath, "$sendMessagePath");
            String sendMessageImg = this.f205819n;
            kotlin.jvm.internal.o.f(sendMessageImg, "$sendMessageImg");
            u2Var.a(activityA, username, appId, sessionFrom, i16, sendMessageTitle, sendMessagePath, sendMessageImg, this.f205820o, subBizName);
            SnsMethodCalculate.markStartTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenBusinessChat");
            r0 r0Var = this.f205821p;
            JSONObject jSONObjectL = r0Var.l();
            SnsMethodCalculate.markEndTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenBusinessChat");
            r0Var.b(jSONObjectL);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ServiceChat", "the service chat code is " + iIntValue, null);
            r0 r0Var2 = this.f205821p;
            r0Var2.b(bs3.d.k(r0Var2, 300001, ": the service chat error code is " + iIntValue, null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenBusinessChat$doAction$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenBusinessChat$doAction$2");
        return f0Var;
    }
}
