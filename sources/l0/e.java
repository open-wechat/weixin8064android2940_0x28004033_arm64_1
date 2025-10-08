package l0;

import android.content.Context;
import android.view.MenuItem;
import java.util.Map;

/* loaded from: classes12.dex */
public abstract class e extends f {

    /* renamed from: e */
    public final Context f294866e;

    /* renamed from: f */
    public Map f294867f;

    public e(Context context, Object obj) {
        super(obj);
        this.f294866e = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof z3.b)) {
            return menuItem;
        }
        z3.b bVar = (z3.b) menuItem;
        if (this.f294867f == null) {
            this.f294867f = new t0.b();
        }
        MenuItem menuItem2 = (MenuItem) this.f294867f.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        b0 b0Var = new b0(this.f294866e, bVar);
        this.f294867f.put(bVar, b0Var);
        return b0Var;
    }
}
