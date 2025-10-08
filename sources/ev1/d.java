package ev1;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import com.tencent.mm.plugin.xlabeffect.XLabEffectSettingView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class d implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f224161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224162e;

    public d(Context context, CaptureContainer captureContainer) {
        this.f224161d = context;
        this.f224162e = captureContainer;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Context context = this.f224161d;
        o9.i iVar = new o9.i(context, 0);
        Window window = iVar.getWindow();
        if (window != null) {
            window.clearFlags(2);
        }
        XLabEffectSettingView xLabEffectSettingView = new XLabEffectSettingView(context);
        xLabEffectSettingView.setCameraView(this.f224162e.f93101f);
        iVar.setContentView(xLabEffectSettingView);
        iVar.show();
        ie0.a.i(true, this, "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
