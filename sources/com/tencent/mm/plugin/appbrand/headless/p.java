package com.tencent.mm.plugin.appbrand.headless;

/* loaded from: classes8.dex */
public interface p {
    static /* synthetic */ void b(p pVar, int i16, String str, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
        }
        if ((i17 & 2) != 0) {
            str = null;
        }
        pVar.a(i16, str);
    }

    void a(int i16, String str);

    void onSuccess(String str);
}
