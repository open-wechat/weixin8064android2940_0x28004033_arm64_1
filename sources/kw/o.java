package kw;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import bv4.w;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import lw.e0;

@cv4.b
/* loaded from: classes7.dex */
public final class o extends w implements e0 {
    public void aa(Context activity, String talkerName, Intent extraData) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(talkerName, "talkerName");
        kotlin.jvm.internal.o.g(extraData, "extraData");
        extraData.putExtra("Chat_User", talkerName);
        if (!extraData.hasExtra("Chat_BackBtnStyle")) {
            extraData.putExtra("Chat_BackBtnStyle", 1);
        }
        ((gx4.m) ((wm.o) n0.c(wm.o.class))).ga(activity, talkerName, extraData);
    }

    public void da(String talkerName, Intent intent) {
        kotlin.jvm.internal.o.g(talkerName, "talkerName");
        m2.j("HalfScreenChattingService", "startHalfChatting inner called with: talkerName = ".concat(talkerName), null);
        if (wk5.n0.K(talkerName)) {
            return;
        }
        Intent intent2 = new Intent("com.tencent.mm.Intent.ACTION_HALF_SCREEN_CHATTING");
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("Chat_User", talkerName);
        intent2.setPackage(a3.f181961b);
        intent2.putExtra(WxaLiteAppInfo.KEY_EXTRA_DATA, intent);
        a3.f181960a.sendBroadcast(intent2);
    }
}
