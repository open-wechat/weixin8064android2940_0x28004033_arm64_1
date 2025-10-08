package hu1;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class g implements p {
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
        String strEncodeToString = "";
        kotlin.jvm.internal.o.g(context, "context");
        try {
            f fVar = (f) context;
            zv4 zv4Var = fVar.f265207o;
            if (zv4Var != null) {
                zv4 zv4Var2 = new zv4();
                if (zv4Var != null) {
                    zv4Var2.f416409d = zv4Var.f416409d;
                    zv4Var2.f416410e = zv4Var.f416410e;
                    zv4Var2.f416411f = zv4Var.f416411f;
                    zv4Var2.f416412g = zv4Var.f416412g;
                    zv4Var2.f416413h = zv4Var.f416413h;
                    zv4Var2.f416414i = zv4Var.f416414i;
                    zv4Var2.f416415m = zv4Var.f416415m;
                }
                strEncodeToString = Base64.encodeToString(zv4Var2.toByteArray(), 2);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("designerID", fVar.f383047f);
            linkedHashMap.put("designerUin", zv4Var != null ? new oh5.u(zv4Var.f416409d) : null);
            linkedHashMap.put("needLeftNavReturn", Boolean.valueOf(fVar.f383054m));
            linkedHashMap.put("extranceScene", Integer.valueOf(fVar.f383170a));
            linkedHashMap.put("oldRedirectUrl", fVar.f383053l);
            linkedHashMap.put("needJmp2SingleEmoji", Boolean.valueOf(fVar.f383055n));
            linkedHashMap.put("enterTime", Long.valueOf(fVar.f383173d));
            linkedHashMap.put("requestID", fVar.f383172c);
            linkedHashMap.put("personalDesigner", strEncodeToString);
            String string = new lf0.g(linkedHashMap).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        } catch (Throwable th6) {
            m2.n("MicroMsg.emoji.MMEmoticonDesignerProfileCreator", th6, "unable to cast DesignerProfileContext", new Object[0]);
            return "";
        }
    }

    @Override // hu1.p
    public String g() {
        return "pages/profile/entry";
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
