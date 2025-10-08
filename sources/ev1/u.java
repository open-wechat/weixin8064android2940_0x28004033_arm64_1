package ev1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f224196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224197e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(boolean z16, CaptureContainer captureContainer) {
        super(0);
        this.f224196d = z16;
        this.f224197e = captureContainer;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f224196d;
        CaptureContainer captureContainer = this.f224197e;
        if (z16) {
            View view = captureContainer.f93105m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer$toggleFlipCamera$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer$toggleFlipCamera$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = captureContainer.f93105m;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer$toggleFlipCamera$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer$toggleFlipCamera$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
