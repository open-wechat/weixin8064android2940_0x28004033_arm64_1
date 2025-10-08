package hu1;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import wq4.xf0;

/* loaded from: classes10.dex */
public final class b0 implements p {
    @Override // hu1.p
    public boolean b(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        return true;
    }

    @Override // hu1.p
    public com.tencent.mm.plugin.lite.s e(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        if (!(context instanceof a0)) {
            m2.e("MicroMsg.emoji.MMEmoticonStoreDetailPageCreator", "unable to cast storeDetailContext", null);
            return sVar;
        }
        a0 a0Var = (a0) context;
        i0 i0Var = new i0(sVar, a0Var.f265192o);
        i0Var.f265223h = a0Var.f383170a;
        sVar.f135536d = i0Var;
        return sVar;
    }

    @Override // hu1.p
    public String f(s context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!(context instanceof a0)) {
            m2.e("MicroMsg.emoji.MMEmoticonStoreDetailPageCreator", "unable to cast store detail page context", null);
            return "";
        }
        a0 a0Var = (a0) context;
        xf0 xf0VarA = a0Var.f265193p;
        if (xf0VarA == null) {
            pt1.i iVar = a0Var.f265194q;
            xf0VarA = iVar != null ? iVar.a(true) : null;
        }
        String strEncodeToString = xf0VarA != null ? Base64.encodeToString(xf0VarA.toByteArray(), 2) : "";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pid", a0Var.f265192o);
        linkedHashMap.put("emotionDetail", strEncodeToString);
        linkedHashMap.put("needScrollToBottom", Boolean.TRUE);
        linkedHashMap.put("fastManagement", Boolean.valueOf(a0Var.f383230m));
        linkedHashMap.put("precedingScene", Integer.valueOf(a0Var.f383223f));
        linkedHashMap.put("extranceScene", Integer.valueOf(a0Var.f383170a));
        linkedHashMap.put("customBackText", null);
        linkedHashMap.put("fromDesigner", Boolean.valueOf(a0Var.f383225h));
        linkedHashMap.put("requestID", a0Var.c());
        linkedHashMap.put("enterTime", Long.valueOf(a0Var.f383173d));
        String string = new lf0.g(linkedHashMap).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // hu1.p
    public String g() {
        return "pages/album/detail/entry";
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
