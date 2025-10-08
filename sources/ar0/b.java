package ar0;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import com.tencent.mm.ui.widget.dialog.f0;

/* loaded from: classes6.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MaterialImportPreviewFragment f8740d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(MaterialImportPreviewFragment materialImportPreviewFragment) {
        super(0);
        this.f8740d = materialImportPreviewFragment;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        MaterialImportPreviewFragment materialImportPreviewFragment = this.f8740d;
        f0 f0Var = new f0(materialImportPreviewFragment.getContext());
        f0Var.d(R.string.o80);
        f0Var.f(R.string.o82);
        int color = materialImportPreviewFragment.requireContext().getResources().getColor(R.color.Red_100);
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.W = color;
        aVar.E = new a(materialImportPreviewFragment);
        f0Var.e(R.string.o81);
        return f0Var.a();
    }
}
