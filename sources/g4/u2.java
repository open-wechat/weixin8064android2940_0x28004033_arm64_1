package g4;

import android.view.WindowInsets;

/* loaded from: classes12.dex */
public abstract class u2 {
    public static int a(int i16) {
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
        return i17;
    }
}
