package hu1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedHashMap;

/* loaded from: classes10.dex */
public final class k implements p {
    @Override // hu1.p
    public boolean a() {
        return true;
    }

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
    public String f(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!(context instanceof j)) {
            m2.e("MicroMsg.emoji.MMEmoticonEmojiSearchCreator", "unable to cast emojiSearch page context", null);
            return "";
        }
        j jVar = (j) context;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sessionId", jVar.f383093i);
        linkedHashMap.put("defaultTag", Integer.valueOf(jVar.f383090f));
        linkedHashMap.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(jVar.f383092h));
        linkedHashMap.put("enterTime", Long.valueOf(jVar.f383173d));
        linkedHashMap.put("searchScene", Long.valueOf(jVar.f383091g));
        linkedHashMap.put("toSendText", jVar.f383094j);
        String string = new lf0.g(linkedHashMap).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // hu1.p
    public String g() {
        return "pages/emosearch/entry";
    }

    @Override // hu1.p
    public boolean h() {
        return true;
    }

    @Override // hu1.p
    public String i() {
        return "wxalite279f07556d0da57154990988e8cfcecb";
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
