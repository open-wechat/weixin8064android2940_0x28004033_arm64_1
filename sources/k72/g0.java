package k72;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.gq1;

/* loaded from: classes9.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f286778d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f286779e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f286780f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f286781g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r0 f286782h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f286783i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(m82.h hVar, Continuation continuation, int i16, String str, String str2, r0 r0Var, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f286778d = hVar;
        this.f286779e = i16;
        this.f286780f = str;
        this.f286781g = str2;
        this.f286782h = r0Var;
        this.f286783i = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f286778d, continuation, this.f286779e, this.f286780f, this.f286781g, this.f286782h, this.f286783i);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g0 g0Var = (g0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        gq1 gq1Var = (gq1) ((m82.i) this.f286778d).f303345b;
        StringBuilder sb6 = new StringBuilder("FinderLiveKtvModSongListRequest success, modType: ");
        int i16 = this.f286779e;
        sb6.append(i16);
        sb6.append(", mid: ");
        sb6.append(this.f286780f);
        sb6.append(", uniqueId ");
        sb6.append(this.f286781g);
        m2.j("FinderLiveRequestSongController", sb6.toString(), null);
        if (i16 != 4) {
            kotlin.jvm.internal.o.d(gq1Var);
            r0.N3(this.f286782h, i16, gq1Var, "modSong");
        }
        this.f286783i.f292782d = gq1Var;
        return oh5.f0.f319900a;
    }
}
