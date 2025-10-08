package com.tencent.mm.plugin.game.ui.chat_tab;

import android.os.Bundle;
import com.tencent.mm.plugin.game.ui.chat_tab.GameWebTabUI;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public class i1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ Bundle f132839d;

    /* renamed from: e */
    public final /* synthetic */ GameWebTabUI f132840e;

    public i1(GameWebTabUI gameWebTabUI, Bundle bundle) {
        this.f132840e = gameWebTabUI;
        this.f132839d = bundle;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        String string;
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            String string2 = bundle.getString("game_tab_red_dot_msgid");
            string = bundle.getString("game_red_dot_tab_key");
            String str = this.f132840e.f132759o;
            if (str != null && str.equals(string)) {
                this.f132839d.putInt("type", 2);
                this.f132839d.putString("msgId", string2);
                com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, this.f132839d, GameWebTabUI.a.class, null);
                return;
            }
        } else {
            string = "";
        }
        ((rd5.t0) rd5.t0.f344539d).B(new h1(this, string));
        com.tencent.mm.ipcinvoker.d0.h(this);
    }
}
