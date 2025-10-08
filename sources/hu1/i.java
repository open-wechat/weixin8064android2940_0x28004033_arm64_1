package hu1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedHashMap;

/* loaded from: classes7.dex */
public final class i implements p {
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
        if (!(context instanceof h)) {
            m2.e("MicroMsg.emoji.MMEmoticonEmojiRelativeCreator", "unable to cast emojiRelative page context", null);
            return "";
        }
        h hVar = (h) context;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sessionId", hVar.f383069j);
        linkedHashMap.put("defaultTag", Integer.valueOf(hVar.f383065f));
        linkedHashMap.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(hVar.f383067h));
        linkedHashMap.put("enterTime", Long.valueOf(hVar.f383173d));
        linkedHashMap.put("searchScene", Long.valueOf(hVar.f383066g));
        linkedHashMap.put("chatId", hVar.f383068i);
        linkedHashMap.put("md5", hVar.f383070k);
        linkedHashMap.put("aesKey", hVar.f383071l);
        linkedHashMap.put("encryptUrl", hVar.f383072m);
        String string = new lf0.g(linkedHashMap).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // hu1.p
    public String g() {
        return "pages/emorelative/entry";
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
