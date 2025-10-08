package xq0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f426242e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s3 f426243f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f426244g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(q2 q2Var, s3 s3Var, AudioCacheInfo audioCacheInfo, Continuation continuation) {
        super(2, continuation);
        this.f426242e = q2Var;
        this.f426243f = s3Var;
        this.f426244g = audioCacheInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b2(this.f426242e, this.f426243f, this.f426244g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        jr0.o oVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426241d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        q2 q2Var = this.f426242e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ((ShootComposingPluginLayout) q2Var.f426641f).I0();
            z.i(q2Var.f426641f, null, 1, null);
            this.f426241d = 1;
            s3 s3Var = this.f426243f;
            s3Var.getClass();
            Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new r3(s3Var, 5000L, null), this);
            if (objG != aVar) {
                objG = f0Var;
            }
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((ShootComposingPluginLayout) q2Var.f426641f).z0();
        AudioCacheInfo audioCacheInfo = this.f426244g;
        String str = audioCacheInfo != null ? audioCacheInfo.f146508t : null;
        if (str == null) {
            x.u(q2Var, false, 1, null);
        } else {
            q2Var.b().setText(str);
            q2Var.b().requestFocus();
            q2Var.e(true);
        }
        if (audioCacheInfo != null) {
            if (!(audioCacheInfo.C.length() == 0)) {
                int i17 = audioCacheInfo.f146504p;
                if (i17 == 7) {
                    oVar = jr0.o.f282767d;
                } else {
                    oVar = i17 == 1 || i17 == 2 ? jr0.o.f282768e : jr0.o.f282769f;
                }
                jr0.o oVar2 = oVar;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicEntranceV2Plugin", "[selectMusic] " + audioCacheInfo.f146508t + " duration:" + audioCacheInfo.f146505q + " mirBegin:" + audioCacheInfo.E + " mirEnd:" + audioCacheInfo.F, null);
                MJMusicInfo mJMusicInfoA = ao0.u.a(audioCacheInfo, true);
                ReentrantLock reentrantLock = jr0.z7.P1;
                jr0.z7 z7Var = q2Var.f426642g;
                z7Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchMusic >> " + mJMusicInfoA.getMusicID() + ' ' + oVar2, null);
                kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new jr0.e7(mJMusicInfoA, z7Var, null, audioCacheInfo, null, oVar2, null), 3, null);
            }
        } else {
            ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) q2Var.f426641f;
            kotlinx.coroutines.l.d(shootComposingPluginLayout.getScope(), null, null, new t4(shootComposingPluginLayout, null), 3, null);
            shootComposingPluginLayout.E0(false, false);
        }
        return f0Var;
    }
}
