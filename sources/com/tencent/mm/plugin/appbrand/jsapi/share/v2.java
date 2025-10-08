package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.jsapi.chattool.ChatToolParams;
import com.tencent.mm.plugin.appbrand.jsapi.gf;
import com.tencent.mm.sendtowework.VideoData;

/* loaded from: classes6.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f78409d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f78410e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f78411f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Activity f78412g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ChatToolParams f78413h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(di5.l lVar, String str, String str2, Activity activity, ChatToolParams chatToolParams) {
        super(2);
        this.f78409d = lVar;
        this.f78410e = str;
        this.f78411f = str2;
        this.f78412g = activity;
        this.f78413h = chatToolParams;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        r2 r2Var = (r2) obj2;
        di5.l lVar = this.f78409d;
        if (zBooleanValue) {
            String str = this.f78410e;
            String strA = gf.a(str, this.f78411f);
            if (strA == null || strA.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareVideoMessage", "doShare, thumbPath is empty", null);
                lVar.invoke(p2.f78315h);
            } else {
                Activity activity = this.f78412g;
                ue.h.a(activity).f(new t2(this.f78409d, r2Var, this.f78412g, this.f78410e, strA, this.f78413h));
                StringBuilder sb6 = new StringBuilder("doShare, SHARE_VIDEO_REQUEST_CODE: ");
                int i16 = z2.f78440a;
                sb6.append(i16);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", sb6.toString(), null);
                int i17 = r2Var != null ? r2Var.f78364a : 0;
                Intent intent = new Intent();
                intent.putExtra("image_path", strA);
                intent.putExtra("Retr_Msg_Type", 1);
                intent.putExtra("Select_Conv_Type", 3);
                intent.putExtra("select_is_ret", true);
                intent.putExtra("mutil_select_is_ret", true);
                intent.putExtra("Retr_File_Name", str);
                intent.putExtra("Retr_length", i17);
                intent.putExtra("content_type_forward_to_wework", 3);
                intent.putExtra("Select_Data_Send_To_WeWork", new VideoData(str));
                ChatToolParams chatToolParams = this.f78413h;
                if (chatToolParams.f75758m) {
                    intent.putExtra("Select_Conv_User", chatToolParams.f75759n);
                }
                ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                rz4.a aVar = new rz4.a();
                aVar.s(str);
                aVar.o(strA);
                aVar.r(r2Var != null ? r2Var.f78364a : 0);
                if (chatToolParams.f75758m) {
                    String stringExtra = intent.getStringExtra("Select_Conv_User");
                    ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
                    u2 u2Var = new u2(intent, activity);
                    ds2.t tVar = new ds2.t();
                    tVar.f215825a = u2Var;
                    ((b45.b0) a0Var).aa(activity, aVar, stringExtra, tVar);
                } else {
                    ds2.r rVar = new ds2.r();
                    rVar.f215817b = i16;
                    ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(activity, aVar, rVar);
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", "doShare, fail since video illegal", null);
            lVar.invoke(p2.f78315h);
        }
        return oh5.f0.f319900a;
    }
}
