package ql2;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.a3;
import oh5.f0;
import tw4.u7;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final r f338020d = new r();

    public r() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        Activity activity = (Activity) obj;
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder("\u77ed\u89c6\u9891\u5f55\u5236:");
        a20 a20Var = a20.f118939a;
        sb7.append(a20Var.g1());
        sb7.append("\n-----------------\n");
        sb6.append(sb7.toString());
        sb6.append("\u77ed\u89c6\u9891\u76f8\u518c:" + a20Var.f1() + "\n-----------------\n");
        StringBuilder sb8 = new StringBuilder("\u957f\u89c6\u9891:");
        sb8.append(s.f338021a.a());
        sb6.append(sb8.toString());
        if (activity != null) {
            jl2.j jVar = jl2.j.f280882a;
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            jVar.a(activity, string, "");
        } else {
            u7.makeText(a3.f181960a, sb6.toString(), 1).show();
        }
        return f0.f319900a;
    }
}
