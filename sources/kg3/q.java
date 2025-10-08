package kg3;

import android.net.Uri;
import com.tencent.mm.plugin.appbrand.launching.oc;
import wq4.b5;
import wq4.d5;
import wq4.e5;
import wq4.h5;
import wq4.n5;

/* loaded from: classes13.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h5 f289323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f289324e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ig3.f f289325f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(h5 h5Var, d5 d5Var, ig3.f fVar) {
        super(1);
        this.f289323d = h5Var;
        this.f289324e = d5Var;
        this.f289325f = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        n5 n5Var;
        n5 n5Var2;
        e5 e5Var;
        b5 b5Var;
        int iIntValue = ((Number) obj).intValue();
        String strB = com.tencent.mm.plugin.profile.ui.tab.m.f145284a.b();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strB);
        sb6.append('_');
        h5 h5Var = this.f289323d;
        sb6.append((h5Var == null || (e5Var = h5Var.f400534i) == null || (b5Var = e5Var.f397929d) == null) ? 0 : b5Var.f395306d);
        sb6.append('_');
        d5 d5Var = this.f289324e;
        sb6.append(d5Var.f397104g);
        String string = sb6.toString();
        int i16 = d5Var.f397111p;
        if (i16 == 10 || i16 == 8) {
            str = "pages/image_editor/image_editor.html?biz=" + Uri.encode(strB) + "&msginfo=" + Uri.encode(string);
        } else {
            str = "pages/appmsg_editor/appmsg_editor.html?biz=" + Uri.encode(strB) + "&msginfo=" + Uri.encode(string);
        }
        xf3.b bVar = xf3.b.f423001a;
        Long lValueOf = (h5Var == null || (n5Var2 = h5Var.f400529d) == null) ? null : Long.valueOf(n5Var2.f405388d);
        Long lValueOf2 = Long.valueOf(d5Var.f397104g);
        ig3.f fVar = this.f289325f;
        xf3.b.b(bVar, lValueOf, lValueOf2, 105L, bVar.a(fVar), 0L, null, 48, null);
        j11.w0 w0Var = new j11.w0();
        w0Var.f275967k = 1338;
        w0Var.f275954c = iIntValue;
        w0Var.f275968l = "3";
        w0Var.f275952b = "wx0b2ec076ec39c786";
        w0Var.f275960f = str;
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(null, w0Var);
        xf3.b.b(bVar, (h5Var == null || (n5Var = h5Var.f400529d) == null) ? null : Long.valueOf(n5Var.f405388d), Long.valueOf(d5Var.f397104g), 102L, bVar.a(fVar), 0L, null, 48, null);
        return oh5.f0.f319900a;
    }
}
