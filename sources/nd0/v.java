package nd0;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes12.dex */
public class v extends u {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f310084r = 0;

    static {
        new x(WindowInsets.CONSUMED);
    }

    public v(x xVar, v vVar) {
        super(xVar, vVar);
    }

    @Override // nd0.r, nd0.w
    public final void d(View view) {
    }

    @Override // nd0.r, nd0.w
    public l f(int i16) {
        int iStatusBars;
        int i17 = 0;
        for (int i18 = 1; i18 <= 256; i18 <<= 1) {
            if ((i16 & i18) != 0) {
                if (i18 == 1) {
                    iStatusBars = WindowInsets.Type.statusBars();
                } else if (i18 == 2) {
                    iStatusBars = WindowInsets.Type.navigationBars();
                } else if (i18 == 4) {
                    iStatusBars = WindowInsets.Type.captionBar();
                } else if (i18 == 8) {
                    iStatusBars = WindowInsets.Type.ime();
                } else if (i18 == 16) {
                    iStatusBars = WindowInsets.Type.systemGestures();
                } else if (i18 == 32) {
                    iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                } else if (i18 == 64) {
                    iStatusBars = WindowInsets.Type.tappableElement();
                } else if (i18 == 128) {
                    iStatusBars = WindowInsets.Type.displayCutout();
                }
                i17 |= iStatusBars;
            }
        }
        return l.b(this.f310075c.getInsets(i17));
    }
}
