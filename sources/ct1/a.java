package ct1;

import com.tencent.mm.sdk.platformtools.m2;
import ql3.f;
import rg0.j1;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a */
    public static final a f205874a = new a();

    public final void a(int i16, long j16, long j17) {
        if (j1.b().h() == 0 || j1.b().h() % 100 != 0) {
            return;
        }
        m2.j("MicroMsg.ReportQuickDownload", "report 27518, action:" + i16 + ", size:" + j16 + ", type:" + j17, null);
        f.INSTANCE.c(27518, Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17));
    }
}
