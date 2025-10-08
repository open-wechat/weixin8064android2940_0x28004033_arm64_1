package hu1;

import android.content.Context;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import wq4.fa0;

/* loaded from: classes9.dex */
public final class o implements p {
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
        try {
            n nVar = (n) context;
            fa0 fa0Var = nVar.f265224i;
            if (fa0Var == null) {
                return "";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = fa0Var.f398916f;
            kotlin.jvm.internal.o.f(str, "getTitle(...)");
            linkedHashMap.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str);
            String str2 = fa0Var.f398917g;
            kotlin.jvm.internal.o.f(str2, "getDesc(...)");
            linkedHashMap.put("desc", str2);
            String str3 = fa0Var.f398915e;
            kotlin.jvm.internal.o.f(str3, "getIconUrl(...)");
            linkedHashMap.put("iconUrl", str3);
            linkedHashMap.put("extranceScene", Integer.valueOf(nVar.f383170a));
            String str4 = fa0Var.f398914d;
            kotlin.jvm.internal.o.f(str4, "getKey(...)");
            linkedHashMap.put("setKey", str4);
            linkedHashMap.put("setType", 97);
            linkedHashMap.put("enterTime", Long.valueOf(nVar.f383173d));
            n nVar2 = (n) context;
            linkedHashMap.put("designerUin", Integer.valueOf(nVar2.f383125f));
            linkedHashMap.put("sessionID", nVar2.f383126g);
            linkedHashMap.put("pageScene", Integer.valueOf(nVar.f383127h));
            String string = new lf0.g(linkedHashMap).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        } catch (Throwable th6) {
            m2.n("MicroMsg.emoji.MMEmoticonIPPageCreator", th6, "unable to cast IPPageContext", new Object[0]);
            return "";
        }
    }

    @Override // hu1.p
    public String g() {
        return "pages/ip/entry";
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
    }
}
