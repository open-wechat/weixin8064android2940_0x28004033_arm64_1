package x75;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class b extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ boolean f421338d;

    /* renamed from: e */
    public final /* synthetic */ int f421339e;

    /* renamed from: f */
    public final /* synthetic */ int f421340f;

    /* renamed from: g */
    public final /* synthetic */ int f421341g;

    /* renamed from: h */
    public final /* synthetic */ k85.b f421342h;

    /* renamed from: i */
    public final /* synthetic */ c f421343i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(boolean z16, int i16, int i17, int i18, k85.b bVar, c cVar, Continuation continuation) {
        super(2, continuation);
        this.f421338d = z16;
        this.f421339e = i16;
        this.f421340f = i17;
        this.f421341g = i18;
        this.f421342h = bVar;
        this.f421343i = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f421338d, this.f421339e, this.f421340f, this.f421341g, this.f421342h, this.f421343i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalStateException {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalStateException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("startPlay() called with: speakerOn = ");
        boolean z16 = this.f421338d;
        sb6.append(z16);
        sb6.append(", sampleRate = ");
        int i16 = this.f421339e;
        sb6.append(i16);
        sb6.append(", channels = ");
        int i17 = this.f421340f;
        sb6.append(i17);
        sb6.append(", frameDuration = ");
        int i18 = this.f421341g;
        sb6.append(i18);
        sb6.append(", audioDataGetter = ");
        k85.b bVar = this.f421342h;
        sb6.append(bVar);
        m2.j("MicroMsg.AudioPlayerImpl", sb6.toString(), null);
        com.tencent.mm.plugin.voip.model.e eVar = new com.tencent.mm.plugin.voip.model.e();
        eVar.c(i16, i17, i18, 0);
        eVar.b(a3.f181960a, z16);
        c cVar = this.f421343i;
        eVar.f166373q = new a(cVar, bVar);
        cVar.f421345b = eVar;
        eVar.S = cVar.f421347d;
        eVar.d();
        return f0.f319900a;
    }
}
