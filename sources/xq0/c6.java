package xq0;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;

/* loaded from: classes6.dex */
public final class c6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ CropView f426266d;

    /* renamed from: e */
    public final /* synthetic */ ConstraintLayout f426267e;

    /* renamed from: f */
    public final /* synthetic */ ShootComposingPluginLayout f426268f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(CropView cropView, ConstraintLayout constraintLayout, ShootComposingPluginLayout shootComposingPluginLayout) {
        super(1);
        this.f426266d = cropView;
        this.f426267e = constraintLayout;
        this.f426268f = shootComposingPluginLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CropView cropView = this.f426266d;
        if (!zBooleanValue) {
            Context context = cropView.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = js4.m.a(cropView.getContext()).getString(R.string.jxm);
            b4Var.c();
        }
        this.f426267e.removeView(cropView);
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426268f;
        shootComposingPluginLayout.E1 = null;
        shootComposingPluginLayout.getMaterialImportPreviewUIPlugin().b();
        return oh5.f0.f319900a;
    }
}
