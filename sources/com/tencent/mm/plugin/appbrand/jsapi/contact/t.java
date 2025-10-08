package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class t implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ t8 f75887a;

    /* renamed from: b */
    public final /* synthetic */ int f75888b;

    /* renamed from: c */
    public final /* synthetic */ v f75889c;

    public t(v vVar, t8 t8Var, int i16) {
        this.f75889c = vVar;
        this.f75887a = t8Var;
        this.f75888b = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        v vVar = this.f75889c;
        int i18 = vVar.f75893g;
        int i19 = this.f75888b;
        t8 t8Var = this.f75887a;
        if (i18 != i16) {
            m2.e("MicroMsg.JsApiChooseWeChatContact", "selectSingleContact requestCode not equal, requestCode = %d", Integer.valueOf(i16));
            t8Var.a(i19, vVar.o("fail"));
            return false;
        }
        if (i17 == 0 || i17 == 1) {
            m2.e("MicroMsg.JsApiChooseWeChatContact", "selectSingleContact user cancel, resultCode = %d", Integer.valueOf(i16));
            t8Var.a(i19, vVar.o("cancel"));
            return true;
        }
        if (i17 == -1) {
            String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
            if (stringExtra == null || stringExtra.length() == 0) {
                m2.e("MicroMsg.JsApiChooseWeChatContact", "mmOnActivityResult, selectSingleContact fail, user is null", null);
                t8Var.a(i19, vVar.o("fail"));
            } else {
                JsApiChooseWeChatContact$GetUserDataTask jsApiChooseWeChatContact$GetUserDataTask = new JsApiChooseWeChatContact$GetUserDataTask(stringExtra);
                jsApiChooseWeChatContact$GetUserDataTask.e();
                String str = jsApiChooseWeChatContact$GetUserDataTask.f75769h;
                String str2 = jsApiChooseWeChatContact$GetUserDataTask.f75770i;
                String str3 = jsApiChooseWeChatContact$GetUserDataTask.f75771m;
                HashMap map = new HashMap();
                map.put("avatarUrl", str3);
                map.put("userName", stringExtra);
                map.put("nickName", str);
                map.put("remarkName", str2);
                m2.j("MicroMsg.JsApiChooseWeChatContact", "selectSingleContact: nickName:%s, remarkName:%s", str, str2);
                t8Var.a(i19, vVar.r("ok", map));
            }
        }
        return true;
    }
}
