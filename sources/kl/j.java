package kl;

import java.util.HashMap;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.o;

/* loaded from: classes7.dex */
public final class j extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ long f291240d;

    /* renamed from: e */
    public final /* synthetic */ o f291241e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(long j16, o oVar) {
        super(0);
        this.f291240d = j16;
        this.f291241e = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.g gVar = m.f291243d;
        ((HashMap) ((oh5.n) m.f291243d).getValue()).put(Long.valueOf(this.f291240d), this.f291241e);
        return f0.f319900a;
    }
}
