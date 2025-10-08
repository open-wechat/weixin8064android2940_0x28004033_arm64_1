package r75;

import android.content.Context;
import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.x37;

@cv4.b
/* loaded from: classes11.dex */
public final class t0 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public de5.c f343083d;

    /* renamed from: e, reason: collision with root package name */
    public final k2 f343084e = new r0(this);

    public static final void aa(t0 t0Var) {
        t0Var.getClass();
        m2.j("MicroMsg.X2C.X2CFeatureService", "submitPreloadData", null);
        HashMap map = q0.f343072j;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            x37 x37Var = new x37();
            x37Var.f413979d = ((h0) entry.getValue()).f343038a.f413979d;
            x37Var.f413980e.addAll(((h0) entry.getValue()).f343038a.f413980e);
            arrayList.add(x37Var);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            x37 x37Var2 = (x37) it.next();
            z zVarB = q0.f343063a.b().b();
            if (zVarB != null) {
                zVarB.b(x37Var2);
            }
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f343083d = ((rd5.t0) rd5.t0.f344539d).d(new s0(this), 300000L, 600000L);
        this.f343084e.alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        de5.c cVar = this.f343083d;
        if (cVar != null) {
            cVar.cancel(true);
        }
        this.f343084e.dead();
    }
}
