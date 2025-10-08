package rv2;

import android.os.Bundle;
import android.view.MenuItem;
import com.tencent.mm.plugin.game.api.GameShareOption;
import tw4.t4;

/* loaded from: classes10.dex */
public class c4 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ Bundle f349777d;

    /* renamed from: e */
    public final /* synthetic */ gi3.b f349778e;

    /* renamed from: f */
    public final /* synthetic */ d4 f349779f;

    public c4(d4 d4Var, Bundle bundle, gi3.b bVar) {
        this.f349779f = d4Var;
        this.f349777d = bundle;
        this.f349778e = bVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameVideoEditorProxyUI", "hy: user selected: %d", Integer.valueOf(menuItem.getItemId()));
        GameShareOption gameShareOption = (GameShareOption) this.f349779f.f349802d.f131660n.get(menuItem.getItemId());
        if (gameShareOption == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Haowan.GameVideoEditorProxyUI", "hy: non option!!", null);
            return;
        }
        this.f349777d.putInt("key_selected_item", gameShareOption.f130289d);
        this.f349778e.a();
    }
}
