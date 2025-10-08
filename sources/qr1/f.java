package qr1;

import android.content.Context;
import android.view.View;

/* loaded from: classes14.dex */
public class f implements ie0.b {

    /* renamed from: a */
    public final /* synthetic */ e f339302a;

    public f(e eVar) {
        this.f339302a = eVar;
    }

    @Override // ie0.b
    public void a(String str, String str2, String str3, String str4, String str5, Object obj, Object obj2) {
        final e eVar = this.f339302a;
        if (obj == null || !(obj instanceof View) || !ym5.l.c(str4, "setAlpha")) {
            if (obj == null || !(obj instanceof View) || !ym5.l.c(str4, "setVisibility") || ((View) obj).getVisibility() == eVar.f339264v) {
                return;
            }
            eVar.getClass();
            zr1.i.d(new Runnable() { // from class: qr1.e$$a
                @Override // java.lang.Runnable
                public final void run() {
                    eVar.Ka(0, -1, -1);
                }
            }, 300L);
            return;
        }
        View view = (View) obj;
        if (Math.abs(view.getAlpha() - eVar.f339263u) > 2.0E-9f) {
            eVar.getClass();
            Context contextG = zr1.a.g(view);
            if (contextG == null || ym5.l.c(contextG.getClass().getSimpleName(), "LauncherUI")) {
                return;
            }
            zr1.i.d(new Runnable() { // from class: qr1.e$$l
                @Override // java.lang.Runnable
                public final void run() {
                    eVar.Ka(0, -1, -1);
                }
            }, 300L);
        }
    }

    @Override // ie0.b
    public void b(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        e eVar = this.f339302a;
        if (obj != null && (obj instanceof View) && ym5.l.c(str4, "setAlpha")) {
            eVar.f339263u = ((View) obj).getAlpha();
        } else if (obj != null && (obj instanceof View) && ym5.l.c(str4, "setVisibility")) {
            eVar.f339264v = ((View) obj).getVisibility();
        }
    }
}
