package jh0;

import java.util.Arrays;

/* loaded from: classes8.dex */
public final class k implements j {
    public final void a(String str) {
        Object[] objArr = new Object[0];
        i.f279912a.e("WebRTC.ReportDelegate", "Should not invoke " + str + " in default way!", Arrays.copyOf(objArr, objArr.length));
    }

    @Override // jh0.j
    public void idKeyReport(int i16, int i17, int i18) {
        a("idKeyReport");
    }

    @Override // jh0.j
    public void kvReport(int i16, String str) {
        a(r61.h.NAME);
    }
}
