package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.s12;

/* loaded from: classes2.dex */
public final class v implements oq4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f192839a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s12 f192840b;

    public v(boolean z16, s12 s12Var) {
        this.f192839a = z16;
        this.f192840b = s12Var;
    }

    @Override // oq4.g
    public final void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            Iterator<T> it = stringArrayListExtra.iterator();
            String str = "";
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str2 = (String) it.next();
                if (str.length() == 0) {
                    str = str + str2;
                } else {
                    str = str + ';' + str2;
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("share_username", str);
            boolean z16 = this.f192839a;
            cc5.a aVar = cc5.a.f22923a;
            s12 s12Var = this.f192840b;
            if (z16) {
                aVar.a(s12Var.getString(0), s12Var.getString(2), s12Var.getString(1), "4", "1", "0", (128 & 64) != 0 ? null : jSONObject, (128 & 128) != 0 ? "" : null);
            } else {
                aVar.a(s12Var.getString(0), s12Var.getString(2), s12Var.getString(1), "3", "1", "0", (128 & 64) != 0 ? null : jSONObject, (128 & 128) != 0 ? "" : null);
            }
        }
    }
}
