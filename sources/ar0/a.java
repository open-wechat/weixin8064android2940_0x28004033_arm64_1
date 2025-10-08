package ar0;

import android.content.DialogInterface;
import androidx.fragment.app.i2;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;

/* loaded from: classes6.dex */
public final class a implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaterialImportPreviewFragment f8739d;

    public a(MaterialImportPreviewFragment materialImportPreviewFragment) {
        this.f8739d = materialImportPreviewFragment;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        MaterialImportPreviewFragment materialImportPreviewFragment = this.f8739d;
        i2 i2VarBeginTransaction = materialImportPreviewFragment.getParentFragmentManager().beginTransaction();
        i2VarBeginTransaction.j(materialImportPreviewFragment);
        i2VarBeginTransaction.g();
        ShootComposingPluginLayout shootComposingPluginLayout = materialImportPreviewFragment.f65566p;
        if (shootComposingPluginLayout != null) {
            shootComposingPluginLayout.H0();
        }
    }
}
