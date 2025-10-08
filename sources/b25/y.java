package b25;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f11447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f11447d = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f11447d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y yVar = (y) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        yVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        HashSet hashSetS3 = this.f11447d.S3();
        h0 h0Var = this.f11447d;
        synchronized (hashSetS3) {
            for (String str : h0Var.S3()) {
                ((gs.m) ((hs.b0) bv4.n0.c(hs.b0.class))).Ca(str);
                m2.j("MediaGallery.ChatLiveStateManager", "cancel all download task, id: " + str, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
