package xj2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f424245d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(k1 k1Var) {
        super(0);
        this.f424245d = k1Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "generator innerReplayMiniView!", null);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k1 k1Var = this.f424245d;
        ek2.t tVar = new ek2.t(context, new v0(k1Var));
        tVar.p(k1Var.f424164c);
        return tVar;
    }
}
