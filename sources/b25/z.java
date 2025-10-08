package b25;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f11448d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e30.d f11449e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f11450f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e30.d f11451g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(h0 h0Var, e30.d dVar, w wVar, e30.d dVar2, Continuation continuation) {
        super(2, continuation);
        this.f11448d = h0Var;
        this.f11449e = dVar;
        this.f11450f = wVar;
        this.f11451g = dVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f11448d, this.f11449e, this.f11450f, this.f11451g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z zVar = (z) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        HashSet hashSetQ3 = this.f11448d.Q3();
        h0 h0Var = this.f11448d;
        e30.d dVar = this.f11449e;
        w wVar = this.f11450f;
        e30.d dVar2 = this.f11451g;
        synchronized (hashSetQ3) {
            if (h0Var.Q3().add(dVar.f218110e)) {
                ((gs.m) ((hs.b0) bv4.n0.c(hs.b0.class))).Ca(dVar.f218110e);
                m2.j("MediaGallery.ChatLiveStateManager", "cancel download image, mediaInfo id: " + wVar.getId() + " level: " + wVar.f11438c + " downloadMediaId: " + dVar.f218110e, null);
            }
            if (h0Var.Q3().add(dVar2.f218110e)) {
                ((gs.m) ((hs.b0) bv4.n0.c(hs.b0.class))).Ca(dVar2.f218110e);
                m2.j("MediaGallery.ChatLiveStateManager", "cancel download video, mediaInfo id: " + wVar.getId() + " level: " + wVar.f11438c + " downloadMediaId: " + dVar2.f218110e, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
