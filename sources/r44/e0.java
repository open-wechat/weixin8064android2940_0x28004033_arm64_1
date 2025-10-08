package r44;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.y7;

/* loaded from: classes9.dex */
public final class e0 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f341983a;

    public e0(String str) {
        this.f341983a = str;
    }

    @Override // nt0.y7
    public final void a(String str, boolean z16) {
        m2.j("MicroMsg.StatusLogicManager", "getContactFromServer:" + str, null);
        if (z16) {
            t54.c0 c0Var = t54.c0.f361611a;
            String userName = this.f341983a;
            kotlin.jvm.internal.o.g(userName, "userName");
            t54.c0.c(c0Var, userName, null, false, 6, null);
        }
    }
}
