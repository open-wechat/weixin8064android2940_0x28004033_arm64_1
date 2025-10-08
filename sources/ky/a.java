package ky;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.g6;
import gf5.r5;
import gf5.x5;
import jy.b;
import jy.c;
import kotlin.jvm.internal.o;
import oq4.l;

/* loaded from: classes7.dex */
public final class a extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String name) {
        super(name);
        o.g(name, "name");
    }

    @Override // jy.b
    public boolean a(np.a context, x5 jumpInfo) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        if (jumpInfo.b() == null) {
            return false;
        }
        String url = jumpInfo.b().getUrl();
        return !(url == null || url.length() == 0);
    }

    @Override // jy.b
    public void b(np.a context, x5 jumpInfo, c callback) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        if (jumpInfo.b() == null) {
            callback.b("jumpInfo.html5Info is null");
            return;
        }
        r5 r5VarB = jumpInfo.b();
        o.f(r5VarB, "getHtml5Info(...)");
        String url = r5VarB.getUrl();
        if (url == null || url.length() == 0) {
            callback.b("jumpInfo.html5Info.url is null");
            return;
        }
        m2.j("ECS_O.Router.H5", "jumpH5:url:%s", r5VarB.getUrl());
        Context context2 = context.f313045a;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", r5VarB.getUrl());
        l.j(context2, "webview", ".ui.tools.WebViewUI", intent, null);
        callback.c();
    }

    @Override // jy.b
    public void c(np.a context, x5 jumpInfo, g6 g6Var, c callback) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        callback.c();
    }
}
