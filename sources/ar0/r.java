package ar0;

import androidx.lifecycle.k0;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import wq4.ez0;
import wq4.wu0;

/* loaded from: classes6.dex */
public final class r implements k0 {

    /* renamed from: d */
    public final /* synthetic */ MaterialImportPreviewFragment f8776d;

    public r(MaterialImportPreviewFragment materialImportPreviewFragment) {
        this.f8776d = materialImportPreviewFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        cr0.a aVar = (cr0.a) obj;
        int iOrdinal = aVar.f205465a.ordinal();
        MaterialImportPreviewFragment materialImportPreviewFragment = this.f8776d;
        if (iOrdinal == 0) {
            cr0.d dVar = aVar.f205466b;
            wu0 wu0Var = dVar != null ? dVar.f205476c : null;
            if (wu0Var != null) {
                kotlinx.coroutines.l.d(materialImportPreviewFragment.f65557d, null, null, new i(wu0Var, materialImportPreviewFragment, null), 3, null);
                return;
            } else {
                int i16 = MaterialImportPreviewFragment.f65556s;
                materialImportPreviewFragment.getClass();
                return;
            }
        }
        if (iOrdinal != 1) {
            return;
        }
        cr0.c cVar = aVar.f205467c;
        ez0 ez0Var = cVar != null ? cVar.f205473c : null;
        if (ez0Var != null) {
            kotlinx.coroutines.l.d(materialImportPreviewFragment.f65557d, null, null, new j(ez0Var, materialImportPreviewFragment, null), 3, null);
        } else {
            int i17 = MaterialImportPreviewFragment.f65556s;
            materialImportPreviewFragment.getClass();
        }
    }
}
