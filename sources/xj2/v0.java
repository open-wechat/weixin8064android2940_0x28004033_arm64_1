package xj2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveReplayUI;
import com.tencent.mm.sdk.platformtools.a3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class v0 implements ek2.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f424241a;

    public v0(k1 k1Var) {
        this.f424241a = k1Var;
    }

    @Override // ek2.d0
    public void a(boolean z16) {
    }

    @Override // ek2.d0
    public void b() {
        Context context;
        ek2.a0 a0Var;
        StringBuilder sb6 = new StringBuilder("miniWindowClickListener onClick, ");
        u0 u0Var = k1.f424159r;
        k1 k1Var = this.f424241a;
        sb6.append(k1Var.i());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        if (jVar != null) {
            jVar.S3(vh0.m.f381719d);
        }
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if ((weakReferenceK != null ? (Activity) weakReferenceK.get() : null) == null) {
            weakReferenceK = com.tencent.mm.app.x.INSTANCE.j();
        }
        if (weakReferenceK == null || (context = (Activity) weakReferenceK.get()) == null) {
            context = a3.f181960a;
        }
        Intent intent = new Intent(context, (Class<?>) FinderLiveReplayUI.class);
        intent.putExtra("route_to_maximize", true);
        if (context instanceof Activity) {
            intent.addFlags(603979776);
        } else {
            intent.addFlags(872415232);
        }
        ek2.a0 a0Var2 = k1Var.f424176o;
        if (((a0Var2 == null || a0Var2.f221889a.isPlaying()) ? false : true) && (a0Var = k1Var.f424176o) != null) {
            a0Var.e(null);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        Context context2 = context;
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/FinderLiveReplayService", "startReplayUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/finder/replay/FinderLiveReplayService", "startReplayUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        dk2.j jVar2 = (dk2.j) k1Var.e(dk2.j.class);
        int i16 = jVar2 != null ? jVar2.f212128q : 0;
        dk2.j jVar3 = (dk2.j) k1Var.e(dk2.j.class);
        k1Var.m(i16, jVar3 != null ? jVar3.B3() : 0L);
        qi0.c.f337184b.c();
    }

    @Override // ek2.d0
    public void c(xb5.o mode) throws JSONException {
        kotlin.jvm.internal.o.g(mode, "mode");
        StringBuilder sb6 = new StringBuilder("mini window close,");
        u0 u0Var = k1.f424159r;
        k1 k1Var = this.f424241a;
        sb6.append(k1Var.i());
        sb6.append(",mode:");
        sb6.append(mode);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        ek2.b0 b0Var = k1Var.f424166e;
        if (b0Var != null) {
            b0Var.x();
        }
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        k1Var.l(2, jVar != null ? jVar.B3() : 0L, true);
    }
}
