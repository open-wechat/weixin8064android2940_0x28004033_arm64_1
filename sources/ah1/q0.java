package ah1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f3451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3452e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(a1 a1Var, long j16) {
        super(1);
        this.f3451d = a1Var;
        this.f3452e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Context viewContext = (Context) obj;
        kotlin.jvm.internal.o.g(viewContext, "viewContext");
        String str = this.f3451d.f3309a;
        StringBuilder sb6 = new StringBuilder("Enter RoamBackupActivity from force notify. pkgId=");
        long j16 = this.f3452e;
        sb6.append(j16);
        m2.j(str, sb6.toString(), null);
        tt.a0 a0Var = tt.a0.f366863e;
        ((com.tencent.mm.plugin.backup.roambackup.o1) ((tt.x) bv4.n0.c(tt.x.class))).Ca(viewContext, ph5.c1.i(new oh5.l("home", null), new oh5.l("edit_package", ph5.c1.k(new oh5.l("packageId", Long.valueOf(j16))))));
        return oh5.f0.f319900a;
    }
}
