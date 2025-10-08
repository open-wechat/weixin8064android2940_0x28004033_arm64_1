package hu1;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.LinkedHashMap;
import wq4.af0;

/* loaded from: classes10.dex */
public final class e implements p {
    @Override // hu1.p
    public boolean b(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        return true;
    }

    @Override // hu1.p
    public Object c(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!(context instanceof d)) {
            m2.e("MicroMsg.emoji.MMEmoticonBrowsePageCreator", "unable to cast browseContext", null);
            return null;
        }
        d dVar = (d) context;
        EmojiInfo emojiInfo = dVar.f265200n;
        if (emojiInfo == null) {
            return null;
        }
        h0 h0Var = new h0(emojiInfo);
        h0Var.f383251a = dVar.f383170a;
        h0Var.f383254d = String.valueOf(dVar.f265201o);
        h0Var.f383252b = dVar.f265200n;
        h0Var.f383253c = dVar.f383007h;
        String str = dVar.f383011l;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        h0Var.f383256f = str;
        h0Var.f383257g = dVar.f383008i;
        String str2 = dVar.f383009j;
        kotlin.jvm.internal.o.g(str2, "<set-?>");
        h0Var.f383258h = str2;
        h0Var.f383255e = dVar.f383010k;
        return h0Var;
    }

    @Override // hu1.p
    public String d() {
        return "EmotionMsgBrowseLogicData";
    }

    @Override // hu1.p
    public com.tencent.mm.plugin.lite.s e(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        if (!(context instanceof d)) {
            m2.e("MicroMsg.emoji.MMEmoticonBrowsePageCreator", "unable to cast browseContext", null);
            return sVar;
        }
        d dVar = (d) context;
        EmojiInfo emojiInfo = dVar.f265200n;
        if (emojiInfo != null) {
            h0 h0Var = new h0(emojiInfo);
            h0Var.f383251a = dVar.f383170a;
            h0Var.f383254d = String.valueOf(dVar.f265201o);
            h0Var.f383252b = dVar.f265200n;
            h0Var.f383253c = dVar.f383007h;
            String str = dVar.f383011l;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            h0Var.f383256f = str;
            h0Var.f383257g = dVar.f383008i;
            String str2 = dVar.f383009j;
            kotlin.jvm.internal.o.g(str2, "<set-?>");
            h0Var.f383258h = str2;
            h0Var.f383255e = dVar.f383010k;
            sVar.f135536d = h0Var;
        }
        return sVar;
    }

    @Override // hu1.p
    public String f(s context) {
        String strEncodeToString = "";
        kotlin.jvm.internal.o.g(context, "context");
        try {
            d dVar = (d) context;
            EmojiInfo emojiInfo = dVar.f265200n;
            if (emojiInfo != null) {
                af0 af0Var = new af0();
                if (emojiInfo != null) {
                    af0Var.f394713d = emojiInfo.getMd5();
                    af0Var.f394719m = emojiInfo.field_groupId;
                    af0Var.f394716g = emojiInfo.field_designerID;
                    af0Var.f394722p = emojiInfo.field_activityid;
                    af0Var.f394723q = emojiInfo.field_attachedText;
                    af0Var.f394724r = emojiInfo.field_attachTextColor;
                    af0Var.f394714e = emojiInfo.field_cdnUrl;
                    af0Var.f394718i = emojiInfo.field_aeskey;
                    af0Var.f394721o = emojiInfo.field_externMd5;
                    af0Var.f394720n = emojiInfo.field_externUrl;
                    af0Var.f394717h = emojiInfo.field_encrypturl;
                    af0Var.f394727u = emojiInfo.field_linkId;
                    af0Var.f394725s = emojiInfo.field_lensId;
                    af0Var.f394715f = emojiInfo.field_thumbUrl;
                    af0Var.f394728v = emojiInfo.f183372w2;
                }
                strEncodeToString = Base64.encodeToString(af0Var.toByteArray(), 2);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("emojiInfo", strEncodeToString);
            linkedHashMap.put("emotionScene", Integer.valueOf(dVar.f383170a));
            linkedHashMap.put("requestID", dVar.c());
            linkedHashMap.put("enterTime", Long.valueOf(dVar.f383173d));
            String string = new lf0.g(linkedHashMap).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        } catch (Throwable th6) {
            m2.n("MicroMsg.emoji.MMEmoticonBrowsePageCreator", th6, "unable to cast browseContext", new Object[0]);
            return "";
        }
    }

    @Override // hu1.p
    public String g() {
        return "pages/view/emoticon";
    }

    @Override // hu1.p
    public String i() {
        return "wxalite70a1e8c60370e23abcc1bde4e2c32f6f";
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
