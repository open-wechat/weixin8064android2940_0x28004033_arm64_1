package t42;

import android.content.Context;
import android.view.View;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class m1 implements com.tencent.mm.pluginsdk.ui.span.r {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f361082a;

    /* renamed from: b */
    public final /* synthetic */ y42.l0 f361083b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.span.x0 f361084c;

    /* renamed from: d */
    public final /* synthetic */ d2 f361085d;

    /* renamed from: e */
    public final /* synthetic */ View f361086e;

    public m1(c75.s0 s0Var, y42.l0 l0Var, com.tencent.mm.pluginsdk.ui.span.x0 x0Var, d2 d2Var, View view) {
        this.f361082a = s0Var;
        this.f361083b = l0Var;
        this.f361084c = x0Var;
        this.f361085d = d2Var;
        this.f361086e = view;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.r
    public void a(View view, int i16, com.tencent.mm.pluginsdk.ui.span.s obj) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(obj, "obj");
        y42.t2 t2Var = y42.t2.f429717a;
        c75.s0 s0Var = this.f361082a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = this.f361084c.getHrefInfo().e();
        y42.l0 l0Var = this.f361083b;
        t2Var.H(context, l0Var, strE, s0Var);
        y42.u2 u2Var = this.f361085d.f12662n;
        y42.b bVar = u2Var instanceof y42.b ? (y42.b) u2Var : null;
        if (bVar != null) {
            int i17 = 144;
            if (i16 != 0) {
                if (i16 == 1) {
                    i17 = 145;
                } else if (i16 == 2) {
                    i17 = 146;
                }
            }
            bVar.B(s0Var, this.f361086e, l0Var, i17);
        }
    }
}
