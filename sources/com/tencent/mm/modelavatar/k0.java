package com.tencent.mm.modelavatar;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;
import nt0.c8;
import nt0.x7;

/* loaded from: classes8.dex */
public class k0 extends i0 {

    /* renamed from: e, reason: collision with root package name */
    public final q0 f66356e;

    /* renamed from: f, reason: collision with root package name */
    public final String f66357f;

    /* renamed from: g, reason: collision with root package name */
    public final String f66358g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f66359h;

    /* renamed from: i, reason: collision with root package name */
    public final eo.j f66360i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ l0 f66361m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var, q0 q0Var) throws NoSuchAlgorithmException {
        super(l0Var.f66372i);
        this.f66361m = l0Var;
        this.f66356e = null;
        this.f66357f = null;
        this.f66359h = true;
        this.f66356e = q0Var;
        String strG = b1.da().g(q0Var.e(), true);
        this.f66357f = strG;
        this.f66358g = strG + ".tmp";
        this.f66360i = new eo.j();
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0197 A[Catch: Exception -> 0x0193, TRY_LEAVE, TryCatch #9 {Exception -> 0x0193, blocks: (B:67:0x018f, B:71:0x0197), top: B:81:0x018f }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.sdk.platformtools.k6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelavatar.k0.a():boolean");
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        l0 l0Var = this.f66361m;
        l0Var.getClass();
        if (this.f66359h || x8.K0(this.f66357f)) {
            l0Var.f66368e.a(4, -1);
            return false;
        }
        this.f66356e.getClass();
        this.f66360i.a();
        c8 c8Var = x7.f314543a;
        if (c8Var != null) {
            ((com.tencent.mm.modelstat.v0) c8Var).a((int) w6.l(this.f66358g), 0, 0);
        }
        l0 l0Var2 = this.f66361m;
        ((rd5.t0) rd5.t0.f344539d).q(new j0(l0Var2, l0Var2.f66367d, this.f66357f, this.f66358g, false), "get-hd-headimg");
        return true;
    }
}
