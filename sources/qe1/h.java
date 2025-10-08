package qe1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class h extends w {
    public h(t tVar) {
    }

    @Override // qe1.w
    public void a(String str, y yVar) {
        super.a(str, yVar);
        m2.e("IconLoadErrorHandler ", "load icon fail: " + str, null);
    }
}
