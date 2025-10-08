package ah1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f3483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3484e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3485f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f3486g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(a1 a1Var, long j16, int i16, Context context) {
        super(1);
        this.f3483d = a1Var;
        this.f3484e = j16;
        this.f3485f = i16;
        this.f3486g = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Context viewContext = (Context) obj;
        kotlin.jvm.internal.o.g(viewContext, "viewContext");
        String str = this.f3483d.f3309a;
        StringBuilder sb6 = new StringBuilder("Enter RoamBackupActivity from force notify. pkgId=");
        long j16 = this.f3484e;
        sb6.append(j16);
        m2.j(str, sb6.toString(), null);
        if (this.f3485f == 0) {
            tt.x xVar = (tt.x) bv4.n0.c(tt.x.class);
            Context context = this.f3486g;
            kotlin.jvm.internal.o.f(context, "$context");
            ((com.tencent.mm.plugin.backup.roambackup.o1) xVar).Fa(context, null, tt.a0.f366863e);
        } else {
            tt.a0 a0Var = tt.a0.f366863e;
            ((com.tencent.mm.plugin.backup.roambackup.o1) ((tt.x) bv4.n0.c(tt.x.class))).Ca(viewContext, ph5.c1.i(new oh5.l("home", null), new oh5.l("edit_package", ph5.c1.k(new oh5.l("packageId", Long.valueOf(j16))))));
        }
        return oh5.f0.f319900a;
    }
}
