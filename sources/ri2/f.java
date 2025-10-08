package ri2;

import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.List;
import ph5.n0;
import ph5.z;

/* loaded from: classes11.dex */
public final class f extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f346319d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f346320e;

    /* renamed from: f, reason: collision with root package name */
    public Display.Mode f346321f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        oh5.i iVar = oh5.i.f319903d;
        this.f346319d = oh5.h.b(iVar, d.f346315d);
        this.f346320e = oh5.h.b(iVar, new c(this));
    }

    public final void B3() {
        Display displayC3 = C3();
        if (displayC3 == null) {
            return;
        }
        float refreshRate = displayC3.getRefreshRate();
        float[] supportedRefreshRates = displayC3.getSupportedRefreshRates();
        kotlin.jvm.internal.o.f(supportedRefreshRates, "getSupportedRefreshRates(...)");
        List listC0 = n0.C0(z.r0(supportedRefreshRates));
        Display.Mode[] supportedModes = displayC3.getSupportedModes();
        StringBuilder sb6 = new StringBuilder("dumpRefreshRateInfo currentFps:");
        sb6.append(refreshRate);
        sb6.append(" supportedFpsRate:");
        sb6.append(n0.e0(listC0, ",", "[", "]", 0, null, null, 56, null));
        sb6.append(" supportedFpsRateMode:");
        kotlin.jvm.internal.o.d(supportedModes);
        ArrayList arrayList = new ArrayList(supportedModes.length);
        for (Display.Mode mode : supportedModes) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(mode);
            sb7.append(' ');
            arrayList.add(sb7.toString());
        }
        sb6.append(arrayList);
        m2.j("FinderFpsController", sb6.toString(), null);
    }

    public final Display C3() {
        return Build.VERSION.SDK_INT >= 30 ? getActivity().getWindow().getContext().getDisplay() : getActivity().getWindow().getWindowManager().getDefaultDisplay();
    }

    public final void D3(Display.Mode mode) {
        if (getActivity().isFinishing() || kotlin.jvm.internal.o.b(this.f346321f, mode)) {
            return;
        }
        WindowManager.LayoutParams attributes = getActivity().getWindow().getAttributes();
        attributes.preferredDisplayModeId = mode.getModeId();
        getActivity().getWindow().setAttributes(attributes);
        this.f346321f = mode;
        m2.j("FinderFpsController", "setDisplayRefreshRate targetFps:" + mode.getRefreshRate() + " mode:" + mode, null);
        B3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ri2.f.onCreate(android.os.Bundle):void");
    }
}
