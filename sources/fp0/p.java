package fp0;

import android.view.View;

/* loaded from: classes6.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u f232545d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u uVar) {
        super(1);
        this.f232545d = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        u uVar = this.f232545d;
        i iVar = uVar.U;
        if (iVar != null) {
            h hVar = (h) iVar;
            if (uVar.getUserActed$plugin_mj_template_release()) {
                hVar.f232536b.g4().c(gp0.b.f255099d, hVar.f232538d);
            }
            uVar.H();
            z16 = true;
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
