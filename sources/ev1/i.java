package ev1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224172d;

    public i(CaptureContainer captureContainer) {
        this.f224172d = captureContainer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vu1.a presenter = this.f224172d.getPresenter();
        if (presenter != null) {
            cv1.h.a(((av1.g) presenter).f9543c, false, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
