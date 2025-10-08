package m61;

import android.view.MenuItem;
import java.util.HashMap;
import java.util.Map;
import tw4.t4;

/* loaded from: classes6.dex */
public class d implements t4 {

    /* renamed from: d */
    public final /* synthetic */ Map f302772d;

    /* renamed from: e */
    public final /* synthetic */ f f302773e;

    public d(f fVar, Map map) {
        this.f302773e = fVar;
        this.f302772d = map;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        g gVar;
        HashMap map = new HashMap();
        map.put("tapIndex", Integer.valueOf(menuItem.getItemId()));
        Integer numValueOf = Integer.valueOf(i16);
        Map map2 = this.f302772d;
        if (map2.containsKey(numValueOf) && (gVar = h.f302790g) != null) {
            int iIntValue = ((Integer) map2.get(Integer.valueOf(i16))).intValue();
            ((sb1.a) gVar).getClass();
            sb1.b.a(iIntValue);
        }
        f fVar = this.f302773e;
        fVar.f302782d.a(fVar.f302788m, fVar.f302789n.r("ok", map));
    }
}
