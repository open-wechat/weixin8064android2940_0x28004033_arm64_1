package jr0;

import com.tencent.maas.camstudio.MJCamMusicDesc;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MJMusicInfo f282554d;

    /* renamed from: e */
    public final /* synthetic */ z7 f282555e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f282556f;

    /* renamed from: g */
    public final /* synthetic */ AudioCacheInfo f282557g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f282558h;

    /* renamed from: i */
    public final /* synthetic */ o f282559i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(MJMusicInfo mJMusicInfo, z7 z7Var, di5.l lVar, AudioCacheInfo audioCacheInfo, di5.l lVar2, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f282554d = mJMusicInfo;
        this.f282555e = z7Var;
        this.f282556f = lVar;
        this.f282557g = audioCacheInfo;
        this.f282558h = lVar2;
        this.f282559i = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e7(this.f282554d, this.f282555e, this.f282556f, this.f282557g, this.f282558h, this.f282559i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String musicID = this.f282554d.getMusicID();
        MJCamMusicDesc mJCamMusicDesc = this.f282555e.Q;
        boolean zB = kotlin.jvm.internal.o.b(musicID, mJCamMusicDesc != null ? mJCamMusicDesc.getMusicID() : null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zB) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchMusic >> musicSelected.", null);
            di5.l lVar = this.f282556f;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
            return f0Var;
        }
        switch (this.f282555e.f283111s.ordinal()) {
            case 0:
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchMusic >> but state is " + this.f282555e.f283111s, null);
                di5.l lVar2 = this.f282556f;
                if (lVar2 != null) {
                    lVar2.invoke(Boolean.FALSE);
                }
                return f0Var;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                kotlinx.coroutines.l.f(null, new a7(this.f282555e, null), 1, null);
                break;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = this.f282554d.getMusicID();
        this.f282555e.j0(v.f282949n);
        z7 z7Var = this.f282555e;
        z7Var.f283115u = kotlinx.coroutines.l.d(z7Var.I, null, null, new d7(this.f282557g, z7Var, this.f282554d, h0Var, this.f282556f, this.f282558h, this.f282559i, null), 3, null);
        return f0Var;
    }
}
