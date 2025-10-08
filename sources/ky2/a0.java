package ky2;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;
import java.io.IOException;

/* loaded from: classes11.dex */
public class a0 extends ye5.a {
    @Override // ye5.a, ye5.c
    public void b(int i16, Throwable th6) {
        super.b(i16, th6);
        int i17 = uk.b.f373543a;
        m2.n("Tinker.TinkerPatchSimpleLoadReporter", th6, "onLoadInterpret", new Object[0]);
    }

    @Override // ye5.a, ye5.c
    public void d(File file, int i16) throws IOException {
        super.d(file, i16);
    }

    @Override // ye5.a, ye5.c
    public void e(Throwable th6, int i16) throws Throwable {
        super.e(th6, i16);
        int i17 = uk.b.f373543a;
        m2.n("Tinker.TinkerPatchSimpleLoadReporter", th6, "onLoadException", new Object[0]);
    }
}
