package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerBlockDetectUI;

/* loaded from: classes.dex */
public final class w implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerBlockDetectUI f24989d;

    public w(RepairerBlockDetectUI repairerBlockDetectUI) {
        this.f24989d = repairerBlockDetectUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            ah0.v.N("SharedBlockDetectList", new v(this.f24989d));
        }
    }
}
