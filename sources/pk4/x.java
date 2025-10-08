package pk4;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.r6;
import rd5.t0;

/* loaded from: classes6.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f328073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f328074e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f328075f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f328076g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r3 f328077h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d0 f328078i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g f328079m;

    public x(d0 d0Var, boolean z16, WebViewUI webViewUI, boolean z17, r3 r3Var, d0 d0Var2, g gVar) {
        this.f328073d = d0Var;
        this.f328074e = z16;
        this.f328075f = webViewUI;
        this.f328076g = z17;
        this.f328077h = r3Var;
        this.f328078i = d0Var2;
        this.f328079m = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        d0 d0Var = this.f328073d;
        boolean z16 = this.f328074e;
        WebViewUI context = this.f328075f;
        boolean z17 = this.f328076g;
        r3 r3Var = this.f328077h;
        d0 d0Var2 = this.f328078i;
        f fVar = (f) this.f328079m;
        d0Var.getClass();
        if (z16) {
            r6 r6VarJ = r6.j(context.getDir("webview", 0));
            if (r6VarJ != null) {
                r6VarJ.H();
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(r6VarJ != null ? r6VarJ.o() : null);
            sb6.append("/mmscreenshottemp");
            sb6.append(System.currentTimeMillis());
            sb6.append(".png");
            string = sb6.toString();
        } else {
            StringBuilder sb7 = new StringBuilder();
            ((i70.e) ((j70.o) n0.c(j70.o.class))).getClass();
            sb7.append(mt4.c.d());
            sb7.append("mmscreenshot");
            sb7.append(System.currentTimeMillis());
            sb7.append(".png");
            string = sb7.toString();
        }
        String path = string;
        s sVar = new s(z16, d0Var, path, context, z17, r3Var);
        Bitmap bitmap = fVar.f328012a;
        r rVar = new r(d0Var, context, z17, r3Var);
        d0Var2.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(path, "path");
        ((t0) t0.f344539d).g(new w(bitmap, path, sVar, rVar));
    }
}
