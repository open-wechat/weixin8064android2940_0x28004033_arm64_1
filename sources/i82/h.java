package i82;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public interface h {
    static /* synthetic */ void e(h hVar, String str, int i16, String str2, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBatchGiftSend");
        }
        if ((i17 & 4) != 0) {
            str2 = null;
        }
        hVar.a(str, i16, str2);
    }

    void a(String str, int i16, String str2);

    void b(ViewGroup viewGroup, String str);

    void c(ViewGroup viewGroup, String str, boolean z16, z52.h hVar, boolean z17);

    void d(ViewGroup viewGroup, String str);

    void f(ViewGroup viewGroup, z52.h hVar);
}
