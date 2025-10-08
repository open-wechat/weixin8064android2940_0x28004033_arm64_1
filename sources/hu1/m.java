package hu1;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2UI;
import com.tencent.mm.repairer.config.emoji.RepairerConfigEmoticonEmojiStoreLiteApp;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import v55.c1;

/* loaded from: classes9.dex */
public final class m implements p {
    @Override // hu1.p
    public boolean b(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        return ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_emoticon_emojistore_liteapp_enable_android, false) || (c1.f378898a.g(new RepairerConfigEmoticonEmojiStoreLiteApp()) == 1);
    }

    @Override // hu1.p
    public com.tencent.mm.plugin.lite.s e(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new com.tencent.mm.plugin.lite.s();
    }

    @Override // hu1.p
    public String f(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!(context instanceof l)) {
            m2.e("MicroMsg.emoji.MMEmoticonEmojiStoreCreator", "unable to cast emojiStore page context", null);
            return "";
        }
        l lVar = (l) context;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sessionId", lVar.f383103j);
        linkedHashMap.put("defaultTag", Integer.valueOf(lVar.f383099f));
        linkedHashMap.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(lVar.f383170a));
        linkedHashMap.put("enterTime", Long.valueOf(lVar.f383173d));
        linkedHashMap.put("searchScene", Long.valueOf(lVar.f383100g));
        String string = new lf0.g(linkedHashMap).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // hu1.p
    public String g() {
        return "pages/home/entry";
    }

    @Override // hu1.p
    public String i() {
        return "wxaliteb6acd493f7e02b17d6b805ccf970be5b";
    }

    @Override // hu1.p
    public boolean j() {
        return false;
    }

    @Override // hu1.p
    public void k(Context viewContext, s liteAppContext) {
        kotlin.jvm.internal.o.g(viewContext, "viewContext");
        kotlin.jvm.internal.o.g(liteAppContext, "liteAppContext");
        if (!(liteAppContext instanceof l)) {
            m2.e("MicroMsg.emoji.MMEmoticonEmojiStoreCreator", "unable to cast reward page context, can't open native view", null);
            return;
        }
        l lVar = (l) liteAppContext;
        Intent intent = new Intent();
        intent.setClass(viewContext, EmojiStoreV2UI.class);
        intent.putExtra("entrance_scene", lVar.f383101h);
        intent.putExtra("preceding_scence", lVar.f383170a);
        intent.putExtra("download_entrance_scene", lVar.f383100g);
        intent.putExtra("check_clickflag", false);
        intent.putExtra("emoji_tab", lVar.f383099f);
        intent.putExtra("to_talker_name", lVar.f383102i);
        if (lVar.f383171b) {
            oq4.l.j(viewContext, "emoji", ".ui.v2.EmojiStoreV2UI", intent, null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(viewContext, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/liteapp/MMEmoticonEmojiStoreCreator", "openNativeView", "(Landroid/content/Context;Lcom/tencent/mm/plugin/emoji/ui/liteapp/MMEmoticonLiteAppPageContext;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        viewContext.startActivity((Intent) arrayList.get(0));
        ie0.a.f(viewContext, "com/tencent/mm/plugin/emoji/ui/liteapp/MMEmoticonEmojiStoreCreator", "openNativeView", "(Landroid/content/Context;Lcom/tencent/mm/plugin/emoji/ui/liteapp/MMEmoticonLiteAppPageContext;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
