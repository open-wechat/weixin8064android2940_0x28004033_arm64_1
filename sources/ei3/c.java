package ei3;

import com.tencent.mm.sdk.platformtools.r4;
import v55.c1;
import v55.y;
import v63.f0;
import v63.w;

/* loaded from: classes13.dex */
public final class c implements fn0.a {

    /* renamed from: a */
    public final /* synthetic */ e f221614a;

    public c(e eVar) {
        this.f221614a = eVar;
    }

    @Override // fn0.a
    public String b() {
        String thumbPath = this.f221614a.f221616d.C;
        kotlin.jvm.internal.o.f(thumbPath, "thumbPath");
        return thumbPath;
    }

    @Override // fn0.a
    public int c() {
        if (r4.G().getBoolean("mediacodec_create_error", false)) {
            return 1;
        }
        if (!t.f221692e) {
            return this.f221614a.f221616d.f146458g;
        }
        Object objD = c1.f378898a.d(y.RepairerConfig_Media_CaptureSoft_Int, 0);
        if (!kotlin.jvm.internal.o.b(objD, 0)) {
            return kotlin.jvm.internal.o.b(objD, 1) ? 1 : 2;
        }
        f0 f0Var = w.f379439d;
        if (f0Var == null || !t.f221692e) {
            return 2;
        }
        return f0Var.f379369a;
    }

    @Override // fn0.a
    public String getFilePath() {
        String inputVideoPath = this.f221614a.f221616d.A;
        kotlin.jvm.internal.o.f(inputVideoPath, "inputVideoPath");
        return inputVideoPath;
    }
}
