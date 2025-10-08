package r93;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.multitask.ui.panel.MultiTaskContainerView;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes9.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTaskUIC f343596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f343597e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f343598f;

    public l0(MultiTaskUIC multiTaskUIC, int i16, boolean z16) {
        this.f343596d = multiTaskUIC;
        this.f343597e = i16;
        this.f343598f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f343597e;
        MultiTaskUIC multiTaskUIC = this.f343596d;
        multiTaskUIC.f141777h = i16;
        MultiTaskContainerView multiTaskContainerView = multiTaskUIC.f141783q;
        if (multiTaskContainerView != null) {
            multiTaskContainerView.f141768q = 0;
            multiTaskContainerView.invalidate();
        }
        multiTaskUIC.e4();
        j93.e eVar = multiTaskUIC.f141773d;
        if (eVar != null) {
            eVar.i(0, this.f343598f);
        }
        if (multiTaskUIC.getActivity() instanceof MMActivity) {
            AppCompatActivity activity = multiTaskUIC.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).hideVKB();
        } else if (multiTaskUIC.getActivity() instanceof MMFragmentActivity) {
            AppCompatActivity activity2 = multiTaskUIC.getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            ((MMFragmentActivity) activity2).hideVKB();
        }
    }
}
