package xq0;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;

/* loaded from: classes6.dex */
public final class e6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ShootComposingPluginLayout f426330d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(1);
        this.f426330d = shootComposingPluginLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.l lVar = (oh5.l) obj;
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingPluginLayout", "beginCrop failed", null);
        } else {
            ShootComposingPluginLayout shootComposingPluginLayout = this.f426330d;
            ConstraintLayout rootView = shootComposingPluginLayout.getRootView();
            Context context = shootComposingPluginLayout.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            CropView cropView = new CropView(context, null, 0, 6, null);
            cropView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
            cropView.f((MJCamSpatialDesc) lVar.f319907d, (Bitmap) lVar.f319908e);
            cropView.setExitOnClickListener(new d6(shootComposingPluginLayout, cropView, rootView));
            rootView.addView(cropView);
            shootComposingPluginLayout.E1 = cropView;
        }
        return oh5.f0.f319900a;
    }
}
