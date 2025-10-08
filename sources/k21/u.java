package k21;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import java.util.Objects;

/* loaded from: classes8.dex */
public class u extends com.tencent.mm.plugin.appbrand.widget.halfscreen.f {
    private pb1.b orientationHandler;
    private final k6 runtime;
    private String softOrientation;

    public u(k6 k6Var, nb1.g gVar) {
        super(k6Var, gVar);
        this.runtime = k6Var;
    }

    private Display defaultDisplay() {
        Activity activityU = this.runtime.U();
        Objects.requireNonNull(activityU);
        return ((WindowManager) activityU.getSystemService("window")).getDefaultDisplay();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.halfscreen.f
    public void applyWindowConfig(AppBrandInitConfigWC appBrandInitConfigWC, com.tencent.mm.plugin.appbrand.widget.halfscreen.c cVar) {
        g gVar;
        if (t.b(this.runtime) && (gVar = this.runtime.f79178z2) != null && gVar.f285773c.ordinal() >= 3) {
            t.a(appBrandInitConfigWC);
        }
        super.applyWindowConfig(appBrandInitConfigWC, cVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.halfscreen.f, nb1.p
    public nb1.n getOrientationHandler() {
        g gVar = this.runtime.f79178z2;
        if (gVar != null && gVar.f285773c.ordinal() >= 3) {
            this.orientationHandler = null;
            return super.getOrientationHandler();
        }
        if (this.orientationHandler == null) {
            this.orientationHandler = new pb1.b(this.runtime.k0());
        }
        return this.orientationHandler;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.halfscreen.f, nb1.p
    public DisplayMetrics getVDisplayMetrics() {
        Display display;
        int i16;
        int i17;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (eo.h.c(30)) {
            try {
                Activity activityU = this.runtime.U();
                Objects.requireNonNull(activityU);
                display = activityU.getDisplay();
            } catch (UnsupportedOperationException unused) {
            }
        } else {
            display = null;
        }
        if (display == null) {
            display = defaultDisplay();
        }
        display.getRealMetrics(displayMetrics);
        if ("landscape".equals(this.softOrientation) && (i16 = displayMetrics.widthPixels) < (i17 = displayMetrics.heightPixels)) {
            displayMetrics.widthPixels = i17;
            displayMetrics.heightPixels = i16;
        }
        return displayMetrics;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.halfscreen.f, nb1.p
    public void setSoftOrientation(String str) {
        this.softOrientation = str;
    }
}
