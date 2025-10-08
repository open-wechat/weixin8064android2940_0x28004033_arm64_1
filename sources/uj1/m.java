package uj1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;
import nt0.y7;

/* loaded from: classes7.dex */
public final class m implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f373416a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y7 f373417b;

    public m(h0 h0Var, y7 y7Var) {
        this.f373416a = h0Var;
        this.f373417b = y7Var;
    }

    @Override // nt0.y7
    public final void a(String str, boolean z16) {
        m2.j("BizFans.BizFansContactInterceptor", "[getContact] callback! succ=" + z16 + ", username=" + str + " talker=" + ((String) this.f373416a.f292782d), null);
        y7 y7Var = this.f373417b;
        if (y7Var != null) {
            y7Var.a(str, z16);
        }
    }
}
