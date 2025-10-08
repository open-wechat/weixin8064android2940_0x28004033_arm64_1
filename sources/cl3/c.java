package cl3;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.BaseRepairerPrefUI;
import com.tencent.mm.plugin.repairer.ui.RepairerSearchUI;
import wq4.ad5;

/* loaded from: classes.dex */
public final class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseRepairerPrefUI f24774d;

    public c(BaseRepairerPrefUI baseRepairerPrefUI) {
        this.f24774d = baseRepairerPrefUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws ClassNotFoundException {
        ol3.b bVar;
        ad5 ad5Var;
        kotlin.jvm.internal.o.g(it, "it");
        BaseRepairerPrefUI baseRepairerPrefUI = this.f24774d;
        ft4.f stateCenter = baseRepairerPrefUI.getStateCenter();
        if (stateCenter == null || (bVar = (ol3.b) stateCenter.getState()) == null || (ad5Var = bVar.f320521f) == null) {
            return false;
        }
        baseRepairerPrefUI.startActivityForResult(new Intent((Context) baseRepairerPrefUI, (Class<?>) RepairerSearchUI.class).putExtra("key_config_item_list", ad5Var.toByteArray()), 1);
        return false;
    }
}
