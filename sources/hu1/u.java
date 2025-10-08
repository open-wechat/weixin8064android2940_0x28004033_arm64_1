package hu1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.feature.emoji.api.c6;
import com.tencent.mm.storage.l4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class u implements p {
    @Override // hu1.p
    public boolean b(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        return true;
    }

    @Override // hu1.p
    public com.tencent.mm.plugin.lite.s e(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new com.tencent.mm.plugin.lite.s();
    }

    @Override // hu1.p
    public String f(s context) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        boolean zDa = ((l4) ((c6) n0.c(c6.class))).da();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("privacySettingPage", zDa ? 1 : 0);
        jSONObject.put("customEmoticonPage", zDa ? 1 : 0);
        jSONObject.put("selfieEmoticonPage", zDa ? 1 : 0);
        jSONObject.put("productEmoticonPage", 1);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // hu1.p
    public String g() {
        return "pages/setting";
    }

    @Override // hu1.p
    public String i() {
        return "wxalite3781e0acb99de51167d8cc934ce9f490";
    }

    @Override // hu1.p
    public boolean j() {
        return false;
    }

    @Override // hu1.p
    public void k(Context viewContext, s liteAppContext) {
        kotlin.jvm.internal.o.g(viewContext, "viewContext");
        kotlin.jvm.internal.o.g(liteAppContext, "liteAppContext");
    }
}
