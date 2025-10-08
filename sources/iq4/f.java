package iq4;

import android.widget.TextView;

/* loaded from: classes3.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final void a(TextView textView, int i16) {
        if (textView == null) {
            return;
        }
        if (i16 < 0) {
            textView.setText("--:--");
            return;
        }
        int iRound = Math.round(i16 / 1000.0f);
        String strValueOf = String.valueOf(iRound % 60);
        if (strValueOf.length() < 2) {
            strValueOf = "0".concat(strValueOf);
        }
        textView.setText((iRound / 60) + ':' + strValueOf);
    }
}
