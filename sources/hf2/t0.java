package hf2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import wq4.nn0;

/* loaded from: classes2.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f261208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f261209e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f261210f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(Context context, Intent intent, String str) {
        super(1);
        this.f261208d = context;
        this.f261209e = intent;
        this.f261210f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        nn0 nn0Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        String str = this.f261210f;
        if (fVar != null) {
            ff2.f.f228669a.g(str, fVar);
        }
        if (ff2.f.f228669a.d((fVar == null || (nn0Var = (nn0) fVar.f66523d) == null) ? null : Integer.valueOf(nn0Var.f405819e))) {
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context = this.f261208d;
            j0Var.gf(context, this.f261209e, str);
            ((MMFinderUI) context).finish();
        }
        return oh5.f0.f319900a;
    }
}
