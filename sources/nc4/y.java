package nc4;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;
import ii3.h1;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.c40;
import wq4.t95;
import wq4.wa6;

/* loaded from: classes13.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f309993d;

    /* renamed from: e */
    public Object f309994e;

    /* renamed from: f */
    public int f309995f;

    /* renamed from: g */
    public final /* synthetic */ z f309996g;

    /* renamed from: h */
    public final /* synthetic */ l53.d f309997h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, l53.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f309996g = zVar;
        this.f309997h = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f309996g, this.f309997h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        RecordConfigProvider recordConfigProvider;
        ?? r86;
        String str;
        String str2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f309995f;
        z zVar = this.f309996g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.VideoForegroundRemuxChain", "come in remux foreground chain", null);
            o0 o0Var = p1.f293214a;
            f3 f3Var = b0.f293133a;
            t tVar = new t(zVar, null);
            this.f309995f = 1;
            if (kotlinx.coroutines.l.g(f3Var, tVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f309993d = zVar;
        l53.d dVar = this.f309997h;
        this.f309994e = dVar;
        this.f309995f = 2;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
        rVar.j();
        m2.j("MicroMsg.VideoForegroundRemuxChain", "come in VideoForegroundRemux", null);
        RecordConfigProvider recordConfigProvider2 = zVar.f310000d;
        kotlin.jvm.internal.o.d(recordConfigProvider2);
        String str3 = recordConfigProvider2.B;
        if (TextUtils.isEmpty(str3)) {
            yi3.j.f437087a.o(1003);
            m2.e("MicroMsg.VideoForegroundRemuxChain", "reMux outPath is empty", null);
            Result.Companion companion = Result.INSTANCE;
            rVar.resumeWith(Result.m311constructorimpl(new MediaErrorInfo(l53.h.f296035d, 1003, "Foreground remux output path is null", null, 8, null)));
        } else {
            Bundle bundle = dVar.f296031b;
            jc4.a aVar2 = zVar.f310001e;
            r rVar2 = r.f309981a;
            RecordConfigProvider recordConfigProvider3 = zVar.f310000d;
            if (aVar2 == null) {
                kotlin.jvm.internal.o.d(recordConfigProvider3);
                recordConfigProvider = recordConfigProvider3;
                r86 = 0;
                str = "KEY_EXPORT_HEVC_HARD";
                str2 = "KEY_EXPORT_HEVC_SOFT";
                jc4.a aVarA = rVar2.a(recordConfigProvider3, zVar.f310005i, zVar.f309998b, zVar.f309999c, bundle != 0 ? bundle.getBoolean("KEY_EXPORT_HEVC_HARD", false) : false, bundle != 0 ? bundle.getBoolean("KEY_EXPORT_HEVC_SOFT", false) : false);
                zVar.f310001e = aVarA;
                vh5.b.b(aVarA.b());
            } else {
                recordConfigProvider = recordConfigProvider3;
                r86 = 0;
                str = "KEY_EXPORT_HEVC_HARD";
                str2 = "KEY_EXPORT_HEVC_SOFT";
            }
            jc4.a aVar3 = zVar.f310001e;
            if (aVar3 != null) {
                aVar3.a(recordConfigProvider != null ? recordConfigProvider.f146462n : null);
            }
            x xVar = new x(rVar, zVar, str3);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            yi3.j jVar = yi3.j.f437087a;
            m2.j("MicroMsg.VideoWidgetReporter", "setMuxStartTimeStamp >> " + jElapsedRealtime, null);
            yi3.j.f437088b.P = jElapsedRealtime;
            AudioCacheInfo audioCacheInfo = zVar.f310005i.f221679b;
            if (audioCacheInfo != null) {
                h1.f270361b.c(audioCacheInfo, new v(rVar, bundle, zVar, xVar));
            } else {
                m2.j("MicroMsg.VideoForegroundRemuxChain", "remuxImpl no audio info", null);
                int i17 = bundle != 0 ? bundle.getInt("KEY_EXPORT_TARGET_VIDEO_BITRATE", r86) : r86;
                kotlin.jvm.internal.o.d(recordConfigProvider);
                c40 c40VarF = rVar2.f(recordConfigProvider, zVar.f310005i, zVar.f310004h, bundle != 0 ? bundle.getBoolean(str2, r86) : r86, bundle != 0 ? bundle.getBoolean(str, r86) : r86, null, i17);
                if (c40VarF == null) {
                    m2.j("MicroMsg.VideoForegroundRemuxChain", "composition info is null", null);
                    Result.Companion companion2 = Result.INSTANCE;
                    rVar.resumeWith(Result.m311constructorimpl(new MediaErrorInfo(l53.h.f296035d, 1009, "ERROR_TARGET_BITRATE_ERROR remux error", null, 8, null)));
                } else {
                    LinkedList<wa6> tracks = c40VarF.f396126d;
                    kotlin.jvm.internal.o.f(tracks, "tracks");
                    for (wa6 wa6Var : tracks) {
                        jc4.x xVar2 = zVar.f310004h;
                        if (xVar2 != null) {
                            t95 cropRect = wa6Var.f413255r.f414946e;
                            kotlin.jvm.internal.o.f(cropRect, "cropRect");
                            Rect rect = xVar2.f279242i;
                            com.tencent.mm.plugin.vlog.model.x.g(rect, cropRect);
                            t95 contentRect = wa6Var.f413255r.f414948g;
                            kotlin.jvm.internal.o.f(contentRect, "contentRect");
                            com.tencent.mm.plugin.vlog.model.x.g(rect, contentRect);
                        }
                    }
                    ei3.r rVar3 = zVar.f309998b;
                    jc4.a aVar4 = zVar.f310001e;
                    int i18 = aVar4 != null ? aVar4.f279147l : r86;
                    Bundle bundle2 = recordConfigProvider.M;
                    zVar.f310008l = rVar2.c(c40VarF, recordConfigProvider, bundle2 != 0 ? bundle2.getInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", r86) : r86, rVar3, i18, i17, xVar, (128 & 128) != 0 ? "" : null, (128 & 256) != 0 ? null : new w(zVar));
                }
            }
        }
        Object objI = rVar.i();
        uh5.a aVar5 = uh5.a.f373049d;
        return objI == aVar ? aVar : objI;
    }
}
