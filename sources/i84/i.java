package i84;

import android.content.res.Resources;
import android.support.v4.media.session.y;
import bv4.n0;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService1;
import com.tencent.unit_rc.WeakPtr;
import gf5.pb0;
import java.util.Iterator;
import pa0.r3;
import vj.c9;

/* loaded from: classes9.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f268346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f268347e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pb0 f268348f;

    public i(m mVar, String str, pb0 pb0Var) {
        this.f268346d = mVar;
        this.f268347e = str;
        this.f268348f = pb0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        c9 c9Var = (c9) n0.c(c9.class);
        WeakPtr weakPtr = this.f268346d.f268355e;
        r3 r3Var = (r3) c9Var;
        r3Var.getClass();
        String listenId = this.f268347e;
        kotlin.jvm.internal.o.g(listenId, "listenId");
        Iterator it = r3Var.f326066e.iterator();
        while (it.hasNext()) {
            TingMediaBrowserService1 tingMediaBrowserService1 = (TingMediaBrowserService1) ((g84.a) it.next());
            tingMediaBrowserService1.getClass();
            if (kotlin.jvm.internal.o.b(tingMediaBrowserService1.f164718w, weakPtr)) {
                pb0 pb0Var = this.f268348f;
                tingMediaBrowserService1.B = pb0Var;
                String str = tingMediaBrowserService1.C;
                String text = tingMediaBrowserService1.D;
                if (pb0Var != null) {
                    str = tingMediaBrowserService1.C + " - " + tingMediaBrowserService1.D;
                    pb0 pb0Var2 = tingMediaBrowserService1.B;
                    kotlin.jvm.internal.o.d(pb0Var2);
                    text = pb0Var2.getText();
                    kotlin.jvm.internal.o.f(text, "getText(...)");
                }
                android.support.v4.media.q qVar = tingMediaBrowserService1.E;
                qVar.e("android.media.metadata.DISPLAY_TITLE", str);
                qVar.d("android.media.metadata.TITLE", str);
                qVar.d("android.media.metadata.ARTIST", text);
                qVar.e("android.media.metadata.DISPLAY_SUBTITLE", text);
                y yVar = tingMediaBrowserService1.f164710o;
                if (yVar == null) {
                    kotlin.jvm.internal.o.o("mSession");
                    throw null;
                }
                yVar.g(tingMediaBrowserService1.E.a());
                tingMediaBrowserService1.c1(tingMediaBrowserService1.f164720y, tingMediaBrowserService1.f164719x);
            }
        }
    }
}
