package ko0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f291772d;

    /* renamed from: e */
    public Object f291773e;

    /* renamed from: f */
    public int f291774f;

    /* renamed from: g */
    public final /* synthetic */ m f291775g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar, Continuation continuation) {
        super(2, continuation);
        this.f291775g = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f291775g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        m mVar;
        Object obj2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f291774f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MJAudioTaskManager", " cancel job ", null);
            m mVar2 = this.f291775g;
            o2.a(mVar2.f291793h, null, 1, null);
            m2.j("MJAudioTaskManager", " clear res ", null);
            kotlinx.coroutines.sync.d dVar = mVar2.f291788c;
            this.f291772d = dVar;
            this.f291773e = mVar2;
            this.f291774f = 1;
            kotlinx.coroutines.sync.k kVar = (kotlinx.coroutines.sync.k) dVar;
            if (kVar.b(null, this) == aVar) {
                return aVar;
            }
            mVar = mVar2;
            obj2 = kVar;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = (m) this.f291773e;
            Object obj3 = (kotlinx.coroutines.sync.d) this.f291772d;
            ResultKt.throwOnFailure(obj);
            obj2 = obj3;
        }
        try {
            mVar.f291787b.set(0);
            mVar.f291789d.clear();
            mVar.f291790e.clear();
            mVar.f291791f.clear();
            ((kotlinx.coroutines.sync.k) obj2).d(null);
            m2.j("MJAudioTaskManager", " cancel scope ", null);
            return f0.f319900a;
        } catch (Throwable th6) {
            ((kotlinx.coroutines.sync.k) obj2).d(null);
            throw th6;
        }
    }
}
