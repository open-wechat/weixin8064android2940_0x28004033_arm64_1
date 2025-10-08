package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import b45.u5;
import com.tencent.mm.plugin.appbrand.jsapi.chattool.ChatToolParams;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import wq4.mm6;

/* loaded from: classes6.dex */
public final class t2 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f78379a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r2 f78380b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f78381c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f78382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f78383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChatToolParams f78384f;

    public t2(di5.l lVar, r2 r2Var, Activity activity, String str, String str2, ChatToolParams chatToolParams) {
        this.f78379a = lVar;
        this.f78380b = r2Var;
        this.f78381c = activity;
        this.f78382d = str;
        this.f78383e = str2;
        this.f78384f = chatToolParams;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        mm6 mm6Var;
        StringBuilder sb6 = new StringBuilder("doShare, requestCode: ");
        sb6.append(i16);
        sb6.append(", resultCode: ");
        sb6.append(i17);
        sb6.append(", data exists: ");
        boolean z16 = false;
        sb6.append(intent != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", sb6.toString(), null);
        if (z2.f78440a != i16) {
            return false;
        }
        di5.l lVar = this.f78379a;
        if (i17 != -1) {
            if (intent != null && true == intent.getBooleanExtra("finish_by_forward_to_wework", false)) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", "doShare, share to wework", null);
                lVar.invoke(p2.f78313f);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", "doShare, cancel", null);
            lVar.invoke(p2.f78314g);
            return true;
        }
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", "doShare, fail since data is null", null);
            lVar.invoke(p2.f78315h);
            return true;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        if (stringExtra == null || stringExtra.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", "doShare, fail since selectedUsers is empty 1", null);
            lVar.invoke(p2.f78315h);
            return true;
        }
        List<String> listO1 = x8.O1(stringExtra, ",");
        if (listO1 == null || listO1.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", "doShare, fail since selectedUsers is empty 2", null);
            lVar.invoke(p2.f78315h);
            return true;
        }
        String stringExtra2 = intent.getStringExtra("custom_send_text");
        r2 r2Var = this.f78380b;
        kotlin.jvm.internal.o.d(r2Var);
        int i18 = r2Var.f78364a;
        int i19 = z2.f78440a;
        Activity activity = this.f78381c;
        String str = this.f78382d;
        String str2 = this.f78383e;
        kotlin.jvm.internal.o.d(listO1);
        s2 s2Var = new s2(lVar);
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = listO1.size();
        boolean z17 = true ^ (stringExtra2 == null || stringExtra2.length() == 0);
        for (String str3 : listO1) {
            p53.z0 z0VarA = p53.s1.a();
            ChatToolParams chatToolParams = this.f78384f;
            if (chatToolParams.f75752d) {
                mm6 mm6Var2 = new mm6();
                mm6Var2.f405032d = chatToolParams.f75753e;
                mm6Var2.f405033e = chatToolParams.f75757i;
                mm6Var2.f405034f = chatToolParams.f75756h;
                mm6Var2.f405035g = chatToolParams.f75754f;
                mm6Var2.f405037i = String.valueOf(chatToolParams.f75755g);
                mm6Var2.f405038m = chatToolParams.f75761p;
                mm6Var = mm6Var2;
            } else {
                mm6Var = null;
            }
            s2 s2Var2 = s2Var;
            String str4 = str2;
            String str5 = str;
            ((u5) z0VarA).Pa(activity, str3, str, str2, 1, i18, false, false, "", "", mm6Var, chatToolParams.f75758m ? chatToolParams.f75760o : "", new w2(str3, f0Var, s2Var));
            if (z17) {
                ((u5) p53.s1.a()).Fa(str3, stringExtra2, nt0.b2.A(str3), 0);
            }
            s2Var = s2Var2;
            str2 = str4;
            str = str5;
        }
        return true;
    }
}
