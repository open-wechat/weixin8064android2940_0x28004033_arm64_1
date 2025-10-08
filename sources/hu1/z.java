package hu1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;

/* loaded from: classes9.dex */
public final class z implements p {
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
        if (!(context instanceof y)) {
            m2.e("MicroMsg.emoji.MMEmoticonRewardPageCreator", "unable to cast reward page context", null);
            return "";
        }
        y yVar = (y) context;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pid", yVar.f265236g);
        linkedHashMap.put("rewardScene", Integer.valueOf(yVar.f383183f));
        linkedHashMap.put("extranceScene", Integer.valueOf(yVar.f383170a));
        linkedHashMap.put("enterTime", Long.valueOf(yVar.f383173d));
        String string = new lf0.g(linkedHashMap).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // hu1.p
    public String g() {
        return "pages/album/reward/entry";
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
