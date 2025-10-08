package lu2;

import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* loaded from: classes9.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f300738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f300739e;

    public z(k0 k0Var, Map map) {
        this.f300739e = k0Var;
        this.f300738d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        k0 k0Var = this.f300739e;
        Map map = this.f300738d;
        if (map != null && map.containsKey(k0Var.f300668a.f300713m.from_username)) {
            k0Var.f300668a.M = (du2.h) map.get(k0Var.f300668a.f300713m.from_username);
        }
        x xVar = k0Var.f300668a;
        View viewO = xVar.o(xVar.f300714n);
        ViewGroup viewGroup = k0Var.f300668a.f300714n;
        if (viewGroup == null || viewO == null) {
            return;
        }
        viewGroup.removeAllViews();
        k0Var.f300668a.f300714n.addView(viewO);
        x xVar2 = k0Var.f300668a;
        xVar2.j(xVar2.f300713m);
        viewO.setOnClickListener(new y(this));
        k0Var.f300668a.z(viewO);
    }
}
