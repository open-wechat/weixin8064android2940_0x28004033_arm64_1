package bq4;

import android.content.Context;
import com.tencent.mm.pluginsdk.model.c3;
import com.tencent.mm.pluginsdk.model.i0;
import com.tencent.mm.pluginsdk.model.l0;
import com.tencent.mm.pluginsdk.ui.otherway.e0;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes6.dex */
public final class e implements t1 {

    /* renamed from: a */
    public final /* synthetic */ l0 f17416a;

    /* renamed from: b */
    public final /* synthetic */ Context f17417b;

    /* renamed from: c */
    public final /* synthetic */ g f17418c;

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.otherway.u f17419d;

    public e(l0 l0Var, Context context, g gVar, com.tencent.mm.pluginsdk.ui.otherway.u uVar) {
        this.f17416a = l0Var;
        this.f17417b = context;
        this.f17418c = gVar;
        this.f17419d = uVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        i0 i0Var;
        if (z16) {
            this.f17416a.a(this.f17417b);
            g gVar = this.f17418c;
            a aVar = gVar.f17410b;
            if (aVar != null) {
                ((com.tencent.mm.pluginsdk.ui.otherway.t) aVar).i();
            }
            e0 e0Var = e0.f180502a;
            com.tencent.mm.pluginsdk.ui.otherway.u uVar = this.f17419d;
            e0Var.a(uVar.b(), gVar.f17411c);
            c3 c3Var = gVar.f17409a.f178988k;
            if (c3Var == null || (i0Var = c3Var.f178972c) == null) {
                return;
            }
            ((y60.f) i0Var).a(false, uVar);
        }
    }
}
