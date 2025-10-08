package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.setting.ui.setting.SettingManageFindMoreDetailUI;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import wq4.pw2;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/q4;", "Lcom/tencent/mm/ipcinvoker/j;", "", "", "", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class q4 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        if (rVar != null) {
            if ((nt0.w1.k() & 2097152) != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiJumpToTabFind", "jumpToTabFind, force open SearchOneSearch!", null);
                ((h90.h1) ((i90.x0) bv4.n0.c(i90.x0.class))).getClass();
                com.tencent.mm.plugin.setting.ui.setting.q4 q4Var = SettingManageFindMoreDetailUI.f150833x;
                Object objL = rg0.j1.u().d().l(147457, null);
                Long l16 = objL instanceof Long ? (Long) objL : null;
                rg0.j1.u().d().w(147457, Long.valueOf((l16 != null ? l16.longValue() : 0L) & (-2097153)));
                pw2 pw2Var = new pw2();
                pw2Var.f407714d = 50;
                pw2Var.f407715e = 1;
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingManageFindMoreDetailUI", "switchChange, switch  " + pw2Var.f407714d + ' ' + pw2Var.f407715e, null);
            }
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            com.tencent.mm.sdk.platformtools.x3.i(s4.f176384d, 300L);
            if (context instanceof MMActivity) {
                ((MMActivity) context).hideVKB();
            }
            Intent intent = new Intent();
            intent.addFlags(268435456);
            intent.addFlags(67108864);
            intent.putExtra("LauncherUI.switch.tab", "tab_find_friend");
            intent.putExtra("LauncherUI.FindMore.HighLightPreference", "find_friends_by_search");
            intent.setClassName(context, "com.tencent.mm.ui.LauncherUI");
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiJumpToTabFind", "jumpToTabFind", "(Ljava/util/Map;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiJumpToTabFind", "jumpToTabFind", "(Ljava/util/Map;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            rVar.a(new IPCBoolean(true));
        }
    }
}
