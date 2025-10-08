package o02;

import android.content.Intent;
import android.view.MenuItem;
import tw4.t4;
import vz1.o1;

/* loaded from: classes9.dex */
public class f implements t4 {

    /* renamed from: d */
    public final /* synthetic */ g f315860d;

    public f(g gVar) {
        this.f315860d = gVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        Intent intent = new Intent();
        int itemId = menuItem.getItemId();
        g gVar = this.f315860d;
        if (itemId == 0) {
            intent.putExtra("key_fav_scene", 4);
            intent.putExtra("key_fav_item_id", gVar.f315861d.f94719g.field_localId);
            o1.C0(gVar.f315861d.getContext(), ".ui.FavTagEditUI", intent, null);
        } else {
            if (itemId != 1) {
                return;
            }
            o1.l(gVar.f315861d.f94719g, null, 3);
            gVar.f315861d.finish();
        }
    }
}
