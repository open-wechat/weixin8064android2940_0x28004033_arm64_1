package rq0;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f348087d;

    /* renamed from: e */
    public int f348088e;

    /* renamed from: f */
    public /* synthetic */ Object f348089f;

    /* renamed from: g */
    public final /* synthetic */ boolean f348090g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f348090g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k6 k6Var = new k6(this.f348090g, continuation);
        k6Var.f348089f = obj;
        return k6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k6) create((AudioCacheInfo) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        AudioCacheInfo audioCacheInfo;
        AudioCacheInfo audioCacheInfo2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348088e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            AudioCacheInfo audioCacheInfo3 = (AudioCacheInfo) this.f348089f;
            if (this.f348090g && audioCacheInfo3 != null && !audioCacheInfo3.f146501m) {
                String str = audioCacheInfo3.f146497f;
                if (str == null || str.length() == 0) {
                    this.f348089f = audioCacheInfo3;
                    this.f348087d = audioCacheInfo3;
                    this.f348088e = 1;
                    kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
                    rVar.j();
                    rVar.l(new po0.r(audioCacheInfo3));
                    ii3.h1 h1Var = ii3.h1.f270361b;
                    ii3.h1.f270361b.c(audioCacheInfo3, new po0.s(rVar));
                    Object objI = rVar.i();
                    uh5.a aVar2 = uh5.a.f373049d;
                    if (objI == aVar) {
                        return aVar;
                    }
                    audioCacheInfo = audioCacheInfo3;
                    obj = objI;
                    audioCacheInfo2 = audioCacheInfo;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        audioCacheInfo = (AudioCacheInfo) this.f348087d;
        audioCacheInfo2 = (AudioCacheInfo) this.f348089f;
        ResultKt.throwOnFailure(obj);
        audioCacheInfo.f146500i = (String) obj;
        audioCacheInfo2.f146501m = com.tencent.mm.vfs.w6.k(audioCacheInfo2.f146500i);
        return oh5.f0.f319900a;
    }
}
