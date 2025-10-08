package qh1;

import com.tencent.mm.plugin.backup.roambackup.ui.device.NewPcDeviceUI;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.n0;

/* loaded from: classes7.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f336988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f336989e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(WeakReference weakReference, List list) {
        super(0);
        this.f336988d = weakReference;
        this.f336989e = list;
    }

    @Override // di5.a
    public Object invoke() {
        NewPcDeviceUI newPcDeviceUI = (NewPcDeviceUI) this.f336988d.get();
        if (newPcDeviceUI != null && !newPcDeviceUI.isPaused() && !newPcDeviceUI.isFinishing() && !newPcDeviceUI.isDestroyed()) {
            newPcDeviceUI.L6((ih1.d) n0.X(this.f336989e));
        }
        return f0.f319900a;
    }
}
