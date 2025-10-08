package md2;

import com.tencent.mm.vfs.r6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.nc;

/* loaded from: classes3.dex */
public final class t2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f304200d;

    public t2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t2(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new t2((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f304200d;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            hd2.t tVar = hd2.t.f260675a;
            hd2.h hVar = hd2.h.f260628e;
            this.f304200d = 1;
            obj = tVar.a(hVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "playClickApplaudSound path isNullOrEmpty", null);
            return f0Var;
        }
        r6 r6Var = new r6(str);
        if (!r6Var.m()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "playClickApplaudSound file not exist:".concat(str), null);
            return f0Var;
        }
        ei0.v0 v0Var = nc.f334685c;
        if (v0Var != null) {
            Integer num = new Integer(-10001);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCore", "stopLocalSoundEffect", null);
            Integer numValueOf = Integer.valueOf(num.intValue());
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                v0Var.R().getAudioEffectManager().stopPlayMusic(iIntValue);
                v0Var.R().getAudioEffectManager().setMusicObserver(iIntValue, null);
            }
        }
        ei0.v0 v0Var2 = nc.f334685c;
        if (v0Var2 != null) {
            String strO = r6Var.o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            v0Var2.i0(-10001, strO, null);
        }
        return f0Var;
    }
}
