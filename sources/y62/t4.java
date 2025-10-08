package y62;

import java.util.regex.Pattern;
import kotlin.Result;

/* loaded from: classes.dex */
public final class t4 implements i62.f {

    /* renamed from: a */
    public final /* synthetic */ u4 f431757a;

    /* renamed from: b */
    public final /* synthetic */ boolean f431758b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.c0 f431759c;

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.q f431760d;

    public t4(u4 u4Var, boolean z16, kotlin.jvm.internal.c0 c0Var, kotlinx.coroutines.q qVar) {
        this.f431757a = u4Var;
        this.f431758b = z16;
        this.f431759c = c0Var;
        this.f431760d = qVar;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        int i17;
        u4 u4Var = this.f431757a;
        zd2.v0 v0Var = (zd2.v0) u4Var.business(zd2.v0.class);
        if (this.f431758b) {
            int i18 = ((zd2.v0) u4Var.business(zd2.v0.class)).f444195p;
            Pattern pattern = ah0.v.f3296a;
            i17 = i18 | 131072;
        } else {
            int i19 = ((zd2.v0) u4Var.business(zd2.v0.class)).f444195p;
            Pattern pattern2 = ah0.v.f3296a;
            i17 = i19 & (-131073);
        }
        v0Var.n5(i17);
        kotlin.jvm.internal.c0 c0Var = this.f431759c;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        Result.Companion companion = Result.INSTANCE;
        this.f431760d.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        kotlin.jvm.internal.c0 c0Var = this.f431759c;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        Result.Companion companion = Result.INSTANCE;
        this.f431760d.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }
}
