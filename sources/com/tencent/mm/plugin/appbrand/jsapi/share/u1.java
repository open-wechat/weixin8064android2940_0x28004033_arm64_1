package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.jsapi.chattool.ChatToolParams;
import com.tencent.mm.sendtowework.FileData;

/* loaded from: classes6.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f78396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f78397e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f78398f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f78399g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ChatToolParams f78400h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(di5.l lVar, Activity activity, String str, String str2, ChatToolParams chatToolParams) {
        super(2);
        this.f78396d = lVar;
        this.f78397e = activity;
        this.f78398f = str;
        this.f78399g = str2;
        this.f78400h = chatToolParams;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String strSubstring;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Long l16 = (Long) obj2;
        di5.l lVar = this.f78396d;
        if (zBooleanValue) {
            Activity activity = this.f78397e;
            ue.h hVarA = ue.h.a(activity);
            String str = this.f78399g;
            String str2 = this.f78398f;
            ChatToolParams chatToolParams = this.f78400h;
            hVarA.f(new s1(lVar, str, str2, chatToolParams));
            StringBuilder sb6 = new StringBuilder("doShare, SHARE_VIDEO_REQUEST_CODE: ");
            int i16 = x1.f78430a;
            sb6.append(i16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareFileMessage", sb6.toString(), null);
            Intent intent = new Intent();
            intent.putExtra("desc_title", str2);
            intent.putExtra("Retr_Msg_Type", 3);
            intent.putExtra("Select_Conv_Type", 3);
            intent.putExtra("select_is_ret", true);
            intent.putExtra("mutil_select_is_ret", true);
            intent.putExtra("from_scene_forward_to_wework", 6);
            intent.putExtra("content_type_forward_to_wework", 4);
            intent.putExtra("Select_Data_Send_To_WeWork", new FileData(str, l16, str2));
            if (chatToolParams.f75758m) {
                intent.putExtra("Select_Conv_User", chatToolParams.f75759n);
            }
            ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
            int iL = wk5.n0.L(this.f78398f, '.', 0, false, 6, null);
            if (iL < 0 || iL == str2.length() - 1) {
                strSubstring = "";
            } else {
                strSubstring = str2.substring(iL + 1);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            }
            tx4.a aVar = new tx4.a();
            aVar.o(str);
            long jLongValue = l16 != null ? l16.longValue() : 0L;
            bn4.b bVar = new bn4.b();
            if (str2 == null) {
                str2 = "";
            }
            int i17 = bVar.f437858d;
            bVar.set(i17 + 2, str2);
            bn4.a aVar2 = new bn4.a();
            aVar2.M(strSubstring);
            aVar2.set(aVar2.f437857d + 0, Long.valueOf(jLongValue));
            bVar.set(bVar.f17155e + 8, aVar2);
            bVar.set(i17 + 6, 6);
            qn4.c cVar = new qn4.c();
            cVar.r(bVar);
            aVar.m(cVar);
            if (chatToolParams.f75758m) {
                String stringExtra = intent.getStringExtra("Select_Conv_User");
                ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
                t1 t1Var = new t1(intent, activity);
                ds2.t tVar = new ds2.t();
                tVar.f215825a = t1Var;
                ((b45.b0) a0Var).aa(activity, aVar, stringExtra, tVar);
            } else {
                ds2.r rVar = new ds2.r();
                rVar.f215817b = i16;
                ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(activity, aVar, rVar);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareFileMessage", "doShare, fail since file illegal", null);
            lVar.invoke(p2.f78315h);
        }
        return oh5.f0.f319900a;
    }
}
