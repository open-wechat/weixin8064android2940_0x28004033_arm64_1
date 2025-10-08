package cn2;

import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulDetailsView;

/* loaded from: classes13.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f25447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(t tVar) {
        super(1);
        this.f25447d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_1_BOOLEAN", zBooleanValue);
        t tVar = this.f25447d;
        tVar.f25481f.l(ui3.y.f373250v, bundle);
        if (!zBooleanValue) {
            KeyEvent.Callback callbackFindViewById = tVar.e().findViewById(R.id.ept);
            vb5.p pVar = callbackFindViewById instanceof vb5.p ? (vb5.p) callbackFindViewById : null;
            KeyEvent.Callback callbackFindViewById2 = tVar.e().findViewById(R.id.epl);
            vb5.o oVar = callbackFindViewById2 instanceof vb5.o ? (vb5.o) callbackFindViewById2 : null;
            if (pVar != null) {
                pVar.setSuitMode(true);
            }
            if (oVar != null) {
                ((FinderLiveCameraOptBeautyPowerfulDetailsView) oVar).b(false);
            }
        }
        return oh5.f0.f319900a;
    }
}
