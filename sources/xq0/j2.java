package xq0;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;

/* loaded from: classes6.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q2 f426447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(q2 q2Var) {
        super(0);
        this.f426447d = q2Var;
    }

    @Override // di5.a
    public Object invoke() {
        q2 q2Var = this.f426447d;
        RecordConfigProvider recordConfigProvider = q2Var.f426655w;
        if (recordConfigProvider == null) {
            kotlin.jvm.internal.o.o("configProvider");
            throw null;
        }
        Context context = q2Var.f426639d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        s3 s3Var = new s3(recordConfigProvider, context, new a2(q2Var));
        ei3.k kVar = new ei3.k();
        kVar.f221642f = ei3.v.f221700h;
        kVar.f221640d = false;
        x3 x3Var = s3Var.f426697a;
        x3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingMusicPickerDrawerImpl", "setup: ", null);
        x3Var.e().s(new jj3.b(new jj3.a(kVar.f221642f.ordinal(), true, null, null, 0L, 0L, false, 124, null), false, kVar, false), false);
        s3Var.f426702f = new c2(q2Var, s3Var);
        s3Var.f426703g = new d2(q2Var);
        s3Var.f426704h = new e2(s3Var, q2Var);
        kotlin.jvm.internal.o.f(bv4.n0.c(m00.k0.class), "getService(...)");
        s3Var.f426705i = new f2(q2Var, !((dz0.a7) ((m00.k0) r3)).Ca(m00.j0.f301607m), null);
        return s3Var;
    }
}
