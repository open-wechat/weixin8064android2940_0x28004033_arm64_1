package d32;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import fk2.f3;
import fk2.i0;
import i90.t0;
import org.json.JSONException;
import sf2.j5;
import wq4.al2;

/* loaded from: classes2.dex */
public final class e implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f207754a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f207755b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j5 f207756c;

    public e(g gVar, Intent intent, j5 j5Var) {
        this.f207754a = gVar;
        this.f207755b = intent;
        this.f207756c = j5Var;
    }

    @Override // i90.t0
    public void a() {
    }

    @Override // i90.t0
    public void onSuccess() throws JSONException {
        j0 j0Var = (j0) n0.c(j0.class);
        g gVar = this.f207754a;
        j0Var.ya(gVar.f101159d, this.f207755b, 10010);
        MMActivity context = gVar.f101159d;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        if (jzVar != null) {
            al2 al2VarJ3 = jzVar.J3();
            bv4.m mVarC = n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            j5 j5Var = this.f207756c;
            f3.vb((f3) mVarC, al2VarJ3, j5Var.getItemId(), gVar.f101166n.getRecyclerView(), 0, null, 0L, null, 120, null);
            i0.f230361a.b(al2VarJ3, j5Var, 18);
        }
    }
}
