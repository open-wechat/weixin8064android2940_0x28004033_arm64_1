package qy4;

import android.os.Bundle;
import fz4.n;
import hy4.p;
import hy4.u;
import hz4.m;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class d extends m {

    /* renamed from: m */
    public final nx4.c f340937m;

    /* renamed from: n */
    public final String f340938n;

    /* renamed from: o */
    public j f340939o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(nx4.c chattingContext, u loader) {
        super(chattingContext, loader);
        o.g(chattingContext, "chattingContext");
        o.g(loader, "loader");
        this.f340937m = chattingContext;
        this.f340938n = chattingContext.v();
    }

    @Override // hz4.m, hz4.e
    public n d(hy4.m action, Bundle bundle, p pVar) {
        o.g(action, "action");
        if (this.f340939o == null) {
            String talkUsername = this.f340938n;
            o.f(talkUsername, "talkUsername");
            this.f340939o = new j(talkUsername, new c(this));
        }
        nx4.c cVar = this.f340937m;
        j jVar = this.f340939o;
        o.d(jVar);
        return new b(cVar, jVar, action, bundle, pVar);
    }

    @Override // hz4.m
    public boolean h() {
        j jVar = this.f340939o;
        if (jVar != null) {
            return jVar.d();
        }
        return true;
    }

    @Override // hz4.m
    public boolean i(int i16, int i17) {
        if (super.i(i16, i17)) {
            return true;
        }
        j jVar = this.f340939o;
        return jVar != null && jVar.f340945e;
    }

    @Override // hz4.m
    public boolean j(int i16, int i17, long j16) {
        if (super.j(i16, i17, j16)) {
            return true;
        }
        j jVar = this.f340939o;
        return jVar != null && jVar.f340945e;
    }
}
