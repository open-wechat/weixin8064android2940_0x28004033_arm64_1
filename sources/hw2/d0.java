package hw2;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.y7;

/* loaded from: classes7.dex */
public final class d0 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f265412a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y7 f265413b;

    public d0(kotlin.jvm.internal.h0 h0Var, y7 y7Var) {
        this.f265412a = h0Var;
        this.f265413b = y7Var;
    }

    @Override // nt0.y7
    public final void a(String str, boolean z16) {
        m2.j("GameLife.GetContactInterceptor", "[getContact] callback! succ=" + z16 + ", username=" + str + " talker=" + ((String) this.f265412a.f292782d), null);
        y7 y7Var = this.f265413b;
        if (y7Var != null) {
            y7Var.a(str, z16);
        }
    }
}
