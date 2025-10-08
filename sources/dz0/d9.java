package dz0;

import java.security.NoSuchAlgorithmException;

/* loaded from: classes12.dex */
public final class d9 implements rt.g0 {

    /* renamed from: a */
    public final /* synthetic */ kotlin.jvm.internal.c0 f217128a;

    /* renamed from: b */
    public final /* synthetic */ String f217129b;

    /* renamed from: c */
    public final /* synthetic */ boolean f217130c;

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.q f217131d;

    public d9(kotlin.jvm.internal.c0 c0Var, String str, boolean z16, kotlinx.coroutines.q qVar) {
        this.f217128a = c0Var;
        this.f217129b = str;
        this.f217130c = z16;
        this.f217131d = qVar;
    }

    @Override // rt.g0
    public final int a(int i16, int i17) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.c0 c0Var = this.f217128a;
        if (!c0Var.f292771d) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.y yVarDa = com.tencent.mm.modelavatar.b1.da();
            String str = this.f217129b;
            String strG = yVarDa.g(str, this.f217130c);
            kotlinx.coroutines.q qVar = this.f217131d;
            if (i16 != 0 || i17 != 0) {
                c0Var.f292771d = true;
                a aVar = new a(i16, i17, "Unable to get avatar type:" + i16 + ", code:" + i17 + " for " + str);
                kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) qVar;
                rVar.getClass();
                if (rVar.v(new kotlinx.coroutines.d0(aVar, false, 2, null), null, null) != null) {
                    rVar.g(rVar.resumeMode);
                }
            }
            if (com.tencent.mm.vfs.w6.k(strG)) {
                c0Var.f292771d = true;
                kotlinx.coroutines.r rVar2 = (kotlinx.coroutines.r) qVar;
                if (rVar2.v(strG, null, null) != null) {
                    rVar2.g(rVar2.resumeMode);
                }
            }
        }
        return 0;
    }
}
