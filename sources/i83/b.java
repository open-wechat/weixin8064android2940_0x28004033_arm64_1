package i83;

import android.os.Bundle;
import gf0.p;
import kotlin.jvm.internal.o;
import qq4.m;
import ui3.y;
import ui3.z;

/* loaded from: classes3.dex */
public final class b implements m {

    /* renamed from: a */
    public final /* synthetic */ g f268297a;

    public b(g gVar) {
        this.f268297a = gVar;
    }

    @Override // qq4.m
    public void a() {
    }

    @Override // qq4.m
    public void b(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        g gVar = this.f268297a;
        if (zBooleanValue) {
            z.p(gVar.f268303e, y.V, null, 2, null);
        } else {
            z.p(gVar.f268303e, y.W, null, 2, null);
        }
    }

    @Override // qq4.m
    public boolean c(p item) {
        o.g(item, "item");
        Bundle bundle = new Bundle();
        bundle.putCharSequence("PARAM_EDIT_TEXT_CONTENT", item.E);
        bundle.putInt("PARAM_EDIT_TEXT_COLOR", item.A);
        bundle.putInt("PARAM_EDIT_TEXT_COLOR_BG_INT", item.B);
        this.f268297a.f268303e.l(y.P, bundle);
        return true;
    }
}
