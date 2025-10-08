package k0;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.util.ArrayList;
import l0.b0;
import l0.j0;
import t0.n;

/* loaded from: classes12.dex */
public class f implements a {

    /* renamed from: a */
    public final ActionMode.Callback f285273a;

    /* renamed from: b */
    public final Context f285274b;

    /* renamed from: c */
    public final ArrayList f285275c = new ArrayList();

    /* renamed from: d */
    public final n f285276d = new n();

    public f(Context context, ActionMode.Callback callback) {
        this.f285274b = context;
        this.f285273a = callback;
    }

    @Override // k0.a
    public boolean a(b bVar, Menu menu) {
        ActionMode actionModeE = e(bVar);
        n nVar = this.f285276d;
        Menu menu2 = (Menu) nVar.getOrDefault(menu, null);
        if (menu2 == null) {
            j0 j0Var = new j0(this.f285274b, (z3.a) menu);
            nVar.put(menu, j0Var);
            menu2 = j0Var;
        }
        return this.f285273a.onPrepareActionMode(actionModeE, menu2);
    }

    @Override // k0.a
    public boolean b(b bVar, Menu menu) {
        ActionMode actionModeE = e(bVar);
        n nVar = this.f285276d;
        Menu menu2 = (Menu) nVar.getOrDefault(menu, null);
        if (menu2 == null) {
            j0 j0Var = new j0(this.f285274b, (z3.a) menu);
            nVar.put(menu, j0Var);
            menu2 = j0Var;
        }
        return this.f285273a.onCreateActionMode(actionModeE, menu2);
    }

    @Override // k0.a
    public boolean c(b bVar, MenuItem menuItem) {
        return this.f285273a.onActionItemClicked(e(bVar), new b0(this.f285274b, (z3.b) menuItem));
    }

    @Override // k0.a
    public void d(b bVar) {
        this.f285273a.onDestroyActionMode(e(bVar));
    }

    public ActionMode e(b bVar) {
        ArrayList arrayList = this.f285275c;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            g gVar = (g) arrayList.get(i16);
            if (gVar != null && gVar.f285278b == bVar) {
                return gVar;
            }
        }
        g gVar2 = new g(this.f285274b, bVar);
        arrayList.add(gVar2);
        return gVar2;
    }
}
