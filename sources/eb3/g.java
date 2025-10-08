package eb3;

import com.tencent.mm.plugin.mv.ui.uic.h6;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f220092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h6 f220093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f220094f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h6 h6Var, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f220093e = h6Var;
        this.f220094f = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f220093e, this.f220094f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        ArrayList arrayList2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f220092d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f220092d = 1;
            if (j1.b(100L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        d74.c cVar = this.f220093e.f142371n;
        if (cVar != null) {
            h hVar = this.f220094f;
            int i17 = hVar.f220098d;
            long j16 = hVar.f220099e;
            u64.r rVar = ((MultiMediaEffectVideoLayout) cVar).f164571f;
            String str = rVar.f370352g;
            StringBuilder sb6 = new StringBuilder("seekToIndexTime, index:");
            sb6.append(i17);
            sb6.append(", seekTo:");
            sb6.append(j16);
            sb6.append(", renderPts:");
            sb6.append(rVar.f370362q);
            sb6.append(", playingPlayers.size:");
            sb6.append(rVar.f370356k.size());
            sb6.append(", status:");
            sb6.append(rVar.f370361p);
            sb6.append(", trackList.size:");
            u64.t tVar = rVar.f370359n;
            sb6.append((tVar == null || (arrayList2 = tVar.f370380a) == null) ? null : Integer.valueOf(arrayList2.size()));
            m2.j(str, sb6.toString(), null);
            u64.t tVar2 = rVar.f370359n;
            if (tVar2 != null && (arrayList = tVar2.f370380a) != null && i17 <= arrayList.size()) {
                Object obj2 = arrayList.get(i17);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                u64.s sVar = (u64.s) obj2;
                rVar.f370369x = sVar.f370373b + j16;
                rVar.g(sVar, j16);
            }
        }
        this.f220094f.f220100f = null;
        return f0.f319900a;
    }
}
