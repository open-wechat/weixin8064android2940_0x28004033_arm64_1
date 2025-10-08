package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes9.dex */
public class o {

    /* renamed from: g */
    public static o f92192g;

    /* renamed from: e */
    public String f92197e;

    /* renamed from: f */
    public String f92198f;

    /* renamed from: c */
    public boolean f92195c = false;

    /* renamed from: d */
    public boolean f92196d = false;

    /* renamed from: b */
    public String f92194b = (String) j1.u().d().m(y2.USERINFO_EMOJI_STORE_EXPT_CONFIG_STRING, "");

    /* renamed from: a */
    public String f92193a = (String) j1.u().d().m(y2.USERINFO_EMOJI_STORE_EXPT_MAIN_TAB_CONFIG_STRING, "");

    public o() {
        b();
    }

    public static synchronized o a() {
        if (f92192g == null) {
            f92192g = new o();
        }
        return f92192g;
    }

    public final void b() {
        m2.j("MicroMsg.EmojiStoreExpt", "updateExpt: %s %s", this.f92194b, this.f92193a);
        try {
            if (!x8.K0(this.f92194b)) {
                this.f92195c = x8.D0(new JSONObject(this.f92194b).optString("second_strategy", "None"), "Paid");
            }
            if (x8.K0(this.f92193a)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(this.f92193a);
            this.f92196d = x8.D0(jSONObject.optString("strategy", "Recommend"), "FriendDownloads");
            this.f92197e = jSONObject.optString("tab_wording");
            this.f92198f = jSONObject.optString("list_wording");
        } catch (Exception e16) {
            m2.n("MicroMsg.EmojiStoreExpt", e16, "", new Object[0]);
            this.f92195c = false;
            this.f92196d = false;
        }
    }
}
