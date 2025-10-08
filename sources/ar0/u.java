package ar0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import com.tencent.mm.ui.widget.dialog.g0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaterialImportPreviewFragment f8779d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(MaterialImportPreviewFragment materialImportPreviewFragment) {
        super(0);
        this.f8779d = materialImportPreviewFragment;
    }

    @Override // di5.a
    public Object invoke() {
        MaterialImportPreviewFragment materialImportPreviewFragment = this.f8779d;
        ((g0) materialImportPreviewFragment.f65568r.getValue()).dismiss();
        ((g0) materialImportPreviewFragment.f65568r.getValue()).show();
        return f0.f319900a;
    }
}
