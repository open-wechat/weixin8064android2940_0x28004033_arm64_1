package xq0;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;

/* loaded from: classes6.dex */
public final class d6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CropView f426300e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f426301f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(ShootComposingPluginLayout shootComposingPluginLayout, CropView cropView, ConstraintLayout constraintLayout) {
        super(1);
        this.f426299d = shootComposingPluginLayout;
        this.f426300e = cropView;
        this.f426301f = constraintLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJCamSpatialDesc desc = (MJCamSpatialDesc) obj;
        kotlin.jvm.internal.o.g(desc, "desc");
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426299d;
        jr0.z7 z7Var = shootComposingPluginLayout.f65472v;
        c6 c6Var = new c6(this.f426300e, this.f426301f, shootComposingPluginLayout);
        z7Var.getClass();
        e1 e1Var = z7Var.M1;
        if (e1Var != null) {
            if (e1Var.f426317b != d0.f426285n) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaterialImportHelper", "exitImportCrop: importPreviewState " + e1Var.f426317b, null);
                c6Var.invoke(Boolean.FALSE);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaterialImportHelper", "exitImportCrop: importPreviewState " + e1Var.f426317b, null);
                e1Var.f(d0.f426286o);
                kotlinx.coroutines.l.d(e1Var.f426320e, null, null, new o0(e1Var, desc, c6Var, null), 3, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
