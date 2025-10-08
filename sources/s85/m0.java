package s85;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f353922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f353923e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ de4.t f353924f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f353925g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f353926h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f353927i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f353928m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f353929n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(p0 p0Var, int i16, de4.t tVar, long j16, int i17, String str, ArrayList arrayList, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f353922d = p0Var;
        this.f353923e = i16;
        this.f353924f = tVar;
        this.f353925g = j16;
        this.f353926h = i17;
        this.f353927i = str;
        this.f353928m = arrayList;
        this.f353929n = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f353922d, this.f353923e, this.f353924f, this.f353925g, this.f353926h, this.f353927i, this.f353928m, this.f353929n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        m0 m0Var = (m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p0 p0Var = this.f353922d;
        x85.h hVar = p0Var.f353954n;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        long j16 = this.f353925g;
        int i16 = this.f353926h;
        hVar.getClass();
        de4.t roomType = this.f353924f;
        kotlin.jvm.internal.o.g(roomType, "roomType");
        String toUser = this.f353927i;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        x85.m mVar = hVar.f421547c;
        mVar.getClass();
        mVar.f14636x = false;
        boolean z16 = this.f353929n;
        mVar.f14662r = z16 ? 3 : 1;
        mVar.H = roomType;
        mVar.f14638z = roomType == de4.t.MP_ROOM_TYPE_VIDEO;
        mVar.D = this.f353923e;
        mVar.A = roomType == de4.t.MP_ROOM_TYPE_TRANS_MUTLTI || roomType == de4.t.MP_ROOM_TYPE_MULTI_TALK;
        mVar.G = this.f353928m;
        mVar.x(context, new Intent(), j16, i16, mVar.f14638z, toUser, false, mVar.f14662r);
        if (!z16) {
            ((s95.o) bv4.n0.c(s95.o.class)).Wg(toUser, mVar.f14638z);
        }
        z75.j0.f442609b.a().getClass();
        com.tencent.mm.plugin.vqm.a aVar2 = com.tencent.mm.plugin.vqm.a.f167286b;
        kotlin.jvm.internal.o.f(aVar2, "getInstance(...)");
        aVar2.d(com.tencent.mm.plugin.vqm.d.DidAppearFloatingBannerInApp, new com.tencent.mm.plugin.vqm.c().toByteArrayOrNull());
        p0Var.f353954n.f421545a = new h0(p0Var, z16);
        return oh5.f0.f319900a;
    }
}
