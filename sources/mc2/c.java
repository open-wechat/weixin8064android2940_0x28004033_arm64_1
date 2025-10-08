package mc2;

import androidx.lifecycle.y;
import jq1.d;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;

/* loaded from: classes2.dex */
public final class c extends rp2.a {

    /* renamed from: g, reason: collision with root package name */
    public final int f303840g;

    /* renamed from: h, reason: collision with root package name */
    public final int f303841h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(di5.a initTask, q2 q2Var, y yVar, int i16, int i17) {
        super(initTask, q2Var, yVar);
        o.g(initTask, "initTask");
        this.f303840g = i16;
        this.f303841h = i17;
    }

    @Override // iq1.l
    public d a() {
        return new b(this.f303840g, this.f303841h);
    }
}
