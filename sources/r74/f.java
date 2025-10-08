package r74;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.kb0;

/* loaded from: classes9.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f342980a = new f();

    public final String a(kb0 kb0Var) {
        String strK = kb0Var.d().j().k();
        kotlin.jvm.internal.o.f(strK, "getMusicWeburl(...)");
        return strK;
    }

    public final void b(Context context, String str, String str2) {
        m2.j("MicroMsg.Ting3rdJumperHelper", "launch H5 appId: %s, url:%s", str, str2);
        if (kotlin.jvm.internal.o.b(str, "wx5aa333606550dfd5")) {
            zi4.f fVar = new zi4.f(context);
            fVar.f445103b = "mmdownloadapp_G5AaIuNdPtZyH1oCL8";
            ((yi4.l) ((zi4.g) n0.c(zi4.g.class))).aa(fVar, null);
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str2);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }
}
