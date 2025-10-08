package rg0;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class u implements com.tencent.mm.network.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f345580a;

    public u(y yVar) {
        this.f345580a = yVar;
    }

    @Override // com.tencent.mm.network.l
    public com.tencent.mm.network.s a() {
        try {
            return this.f345580a.f345592b.f66669d;
        } catch (Throwable th6) {
            boolean z16 = x8.f182599a;
            m2.e("MMKernel.CoreNetwork", "%s", c4.c(th6));
            return null;
        }
    }
}
