package jh4;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public interface c extends b {
    static /* synthetic */ void v(c cVar, String str, String str2, ValueCallback valueCallback, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatch");
        }
        if ((i16 & 2) != 0) {
            str2 = "{}";
        }
        if ((i16 & 4) != 0) {
            valueCallback = null;
        }
        cVar.u(str, str2, valueCallback);
    }

    void u(String str, String str2, ValueCallback valueCallback);
}
