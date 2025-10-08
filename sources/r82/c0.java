package r82;

import android.util.Base64;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import md2.j4;

/* loaded from: classes3.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f343143d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f343144e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2 f343145f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f343146g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(m82.h hVar, Continuation continuation, String str, o2 o2Var, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f343143d = hVar;
        this.f343144e = str;
        this.f343145f = o2Var;
        this.f343146g = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f343143d, continuation, this.f343144e, this.f343145f, this.f343146g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "getSongPlayDetailInfo fail songUniqueId: " + this.f343144e + " error: " + ((m82.a) ((m82.b) this.f343143d).f303333b), null);
        if (j4.f304079a.E()) {
            StringBuilder sb6 = new StringBuilder("getSongPlayDetailInfo fail cookie: ");
            byte[] bytes = this.f343145f.W3().f444314n;
            if (bytes == null) {
                bytes = "".getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            }
            sb6.append(Base64.encodeToString(bytes, 2));
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", sb6.toString(), null);
        }
        this.f343146g.f292782d = null;
        return oh5.f0.f319900a;
    }
}
