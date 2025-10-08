package ar0;

import android.view.MenuItem;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import com.tencent.mm.ui.widget.dialog.i1;
import jr0.z7;
import kotlin.jvm.internal.h0;
import tw4.t4;
import xq0.z;

/* loaded from: classes6.dex */
public final class f implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f8744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaterialImportPreviewFragment f8745e;

    public f(i1 i1Var, MaterialImportPreviewFragment materialImportPreviewFragment) {
        this.f8744d = i1Var;
        this.f8745e = materialImportPreviewFragment;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        z7 f65472v;
        this.f8744d.t();
        if (menuItem.getItemId() == 1000) {
            MaterialImportPreviewFragment materialImportPreviewFragment = this.f8745e;
            ShootComposingPluginLayout shootComposingPluginLayout = materialImportPreviewFragment.f65566p;
            if (shootComposingPluginLayout != null) {
                z.i(shootComposingPluginLayout, null, 1, null);
            }
            if (shootComposingPluginLayout == null || (f65472v = shootComposingPluginLayout.getF65472v()) == null) {
                return;
            }
            kotlinx.coroutines.l.d(materialImportPreviewFragment.f65557d, materialImportPreviewFragment.f65558e, null, new n(materialImportPreviewFragment, f65472v, new h0(), null), 2, null);
        }
    }
}
