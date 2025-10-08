package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ String f176139d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f176140e;

    /* renamed from: f */
    public final /* synthetic */ WebViewUI f176141f;

    /* renamed from: g */
    public final /* synthetic */ String f176142g;

    /* renamed from: h */
    public final /* synthetic */ gj4.j f176143h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(String str, kotlin.jvm.internal.h0 h0Var, WebViewUI webViewUI, String str2, gj4.j jVar) {
        super(1);
        this.f176139d = str;
        this.f176140e = h0Var;
        this.f176141f = webViewUI;
        this.f176142g = str2;
        this.f176143h = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapS0;
        com.tencent.mm.plugin.webview.ui.tools.widget.b7 b7Var;
        String sourUserName = (String) obj;
        kotlin.jvm.internal.o.g(sourUserName, "sourUserName");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "recent forward onClick, sourUserName = ".concat(sourUserName), null);
        n4 n4Var = n4.f176254d;
        String str = this.f176139d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            bitmapS0 = null;
        } else {
            Bitmap bitmapE0 = com.tencent.mm.sdk.platformtools.x.e0(str, 140, 140, is4.a.g(com.tencent.mm.sdk.platformtools.a3.f181960a));
            int orientationInDegree = Exif.fromFile(str).getOrientationInDegree();
            if (orientationInDegree < 0) {
                orientationInDegree = 0;
            }
            bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapE0, orientationInDegree);
        }
        if (n4.f176261n && (b7Var = (com.tencent.mm.plugin.webview.ui.tools.widget.b7) this.f176140e.f292782d) != null) {
            b7Var.c();
        }
        i3 i3Var = new i3(sourUserName, this.f176141f, this.f176139d, this.f176142g, this.f176143h);
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        WebViewUI webViewUI = this.f176141f;
        if (str != null) {
            ey4.a aVar = new ey4.a();
            aVar.s(str);
            ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
            ds2.t tVar = new ds2.t();
            tVar.f215825a = i3Var;
            tVar.f215829e.f215830a = 3;
            ((b45.b0) a0Var).aa(webViewUI, aVar, sourUserName, tVar);
        } else {
            ((xp4.j1) ((qo4.o1) bv4.n0.c(qo4.o1.class))).ma(webViewUI, sourUserName, bitmapS0, webViewUI.getString(R.string.ya), 3, i3Var).show();
        }
        return oh5.f0.f319900a;
    }
}
