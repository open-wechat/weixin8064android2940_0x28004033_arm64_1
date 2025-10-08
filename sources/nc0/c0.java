package nc0;

import com.tencent.mm.app.x2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class c0 implements x2 {
    public c0(d0 d0Var, boolean z16) {
    }

    @Override // com.tencent.mm.app.x2
    public void a(String str) {
    }

    @Override // com.tencent.mm.app.x2
    public void b(int i16, String str) {
        m2.j(d0.f309779d, "Upload canceled(%s, %s)", Integer.valueOf(i16), str);
    }

    @Override // com.tencent.mm.app.x2
    public void c(String str, int i16, long j16, long j17) {
        if (i16 == 100) {
            m2.j(d0.f309779d, "Upload finished.", null);
        }
    }
}
