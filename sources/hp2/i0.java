package hp2;

import java.util.Map;
import ph5.b1;

/* loaded from: classes2.dex */
public final class i0 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ p0 f264185a;

    public i0(p0 p0Var) {
        this.f264185a = p0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        return b1.d(new oh5.l("video_duration_time", Integer.valueOf((int) (this.f264185a.s() / 1000))));
    }
}
