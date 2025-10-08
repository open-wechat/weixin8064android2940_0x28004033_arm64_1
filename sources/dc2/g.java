package dc2;

import android.view.MenuItem;
import cc2.p8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import tw4.g4;
import tw4.h4;
import wq4.kr2;

/* loaded from: classes.dex */
public abstract class g extends e {

    /* renamed from: g, reason: collision with root package name */
    public final String f209960g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p8 helper, int i16) {
        super(helper, i16);
        o.g(helper, "helper");
        this.f209960g = "MoreActionMenuItem";
    }

    public static void v(g gVar, int i16, int i17, String str, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: insertRedDot");
        }
        if ((i18 & 2) != 0) {
            i17 = 1;
        }
        if ((i18 & 4) != 0) {
            str = null;
        }
        int i19 = gVar.f209954b;
        String str2 = i19 != 0 ? i19 != 1 ? i19 != 2 ? "assistant.more" : "audience.more" : "startlive.more" : "anchorlive.bottom.tools";
        ArrayList arrayList = new ArrayList();
        kr2 kr2Var = new kr2();
        kr2Var.f403372d = i17;
        kr2Var.f403376h = 1;
        kr2Var.f403377i = gVar.g();
        kr2Var.f403378m = str2;
        kr2Var.f403385t = 1;
        arrayList.add(kr2Var);
        kr2 kr2Var2 = new kr2();
        kr2Var2.f403376h = 2;
        kr2Var2.f403377i = str2;
        arrayList.add(kr2Var2);
        xc2.e.f422337a.i(i16, arrayList, str);
    }

    public final void o(g4 g4Var, int i16, int i17, int i18) {
        o.g(g4Var, "<this>");
        y(g4Var.b(i16, i17, i18));
    }

    public final void p(g4 g4Var, int i16, CharSequence title, int i17) {
        o.g(g4Var, "<this>");
        o.g(title, "title");
        y(g4Var.g(i16, title, i17));
    }

    public final void q(g4 g4Var, int i16, CharSequence title, int i17, int i18) {
        o.g(g4Var, "<this>");
        o.g(title, "title");
        y(g4Var.h(i16, title, i17, i18));
    }

    public final void r(g4 g4Var, int i16, CharSequence title, int i17, CharSequence desc, int i18) {
        o.g(g4Var, "<this>");
        o.g(title, "title");
        o.g(desc, "desc");
        h4 h4Var = new h4(g4Var.f367634f, i16, 0);
        h4Var.f367656i = title;
        h4Var.setIcon(i17);
        h4Var.f367660p = desc;
        h4Var.f367661q = i18;
        ((ArrayList) g4Var.f367632d).add(h4Var);
        y(h4Var);
    }

    public abstract void s(p8 p8Var, g4 g4Var);

    public final void t(g4 menu) throws JSONException {
        o.g(menu, "menu");
        if (l()) {
            s(this.f209953a, menu);
            n();
            xc2.e.f422337a.j(g(), false);
        } else {
            String str = "add menuItem " + u() + " failed, as it is not enabled";
            int i16 = uk.b.f373543a;
            m2.j(this.f209960g, str, null);
        }
    }

    public abstract int u();

    public final void w() {
        x(this.f209953a);
        e.e(this, false, 1, null);
    }

    public abstract void x(p8 p8Var);

    public final void y(MenuItem menuItem) {
        if (menuItem instanceof h4) {
            this.f209957e = new f(menuItem);
        }
    }
}
