package ar0;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.i2;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import oh5.f0;

/* loaded from: classes6.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaterialImportPreviewFragment f8746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f8747e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(MaterialImportPreviewFragment materialImportPreviewFragment, ShootComposingPluginLayout shootComposingPluginLayout) {
        super(1);
        this.f8746d = materialImportPreviewFragment;
        this.f8747e = shootComposingPluginLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        Fragment fragment = this.f8746d;
        i2 i2VarBeginTransaction = fragment.getParentFragmentManager().beginTransaction();
        i2VarBeginTransaction.j(fragment);
        i2VarBeginTransaction.g();
        this.f8747e.u0();
        return f0.f319900a;
    }
}
