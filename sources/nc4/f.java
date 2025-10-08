package nc4;

import android.os.Bundle;
import com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f309932d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f309933e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f309934f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Continuation continuation, j jVar, Bundle bundle) {
        super(2);
        this.f309932d = continuation;
        this.f309933e = jVar;
        this.f309934f = bundle;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        yi3.j.f437087a.d(strValueOf);
        Continuation continuation = this.f309932d;
        if (zBooleanValue) {
            m2.j("MicroMsg.VideoBackgroundRemuxChain", "download music success, " + str, null);
            j jVar = this.f309933e;
            ei3.r rVar = jVar.f309949b;
            jc4.a aVar = jVar.f309952e;
            int i16 = aVar != null ? aVar.f279147l : 0;
            Bundle bundle = this.f309934f;
            boolean z16 = bundle != null ? bundle.getBoolean("KEY_EXPORT_HEVC_HARD", false) : false;
            boolean z17 = bundle != null ? bundle.getBoolean("KEY_EXPORT_HEVC_SOFT", false) : false;
            jc4.x xVar = jVar.f309955h;
            int i17 = bundle != null ? bundle.getInt("KEY_EXPORT_TARGET_VIDEO_BITRATE", 0) : 0;
            ei3.s sVar = jVar.f309956i;
            RecordConfigProvider recordConfigProvider = jVar.f309951d;
            kotlin.jvm.internal.o.d(recordConfigProvider);
            j jVar2 = this.f309933e;
            j.f(jVar2, z17, z16, str, i17, rVar, i16, recordConfigProvider, xVar, sVar, strValueOf, new e(continuation, jVar2, strValueOf));
        } else {
            m2.e("MicroMsg.VideoBackgroundRemuxChain", "download music failed", null);
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new MediaErrorInfo(l53.h.f296035d, 1008, "Background remux audio error", null, 8, null)));
        }
        return f0.f319900a;
    }
}
