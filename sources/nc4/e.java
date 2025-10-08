package nc4;

import com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f309929d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f309930e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f309931f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Continuation continuation, j jVar, String str) {
        super(2);
        this.f309929d = continuation;
        this.f309930e = jVar;
        this.f309931f = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        Continuation continuation = this.f309929d;
        if (zBooleanValue) {
            j jVar = this.f309930e;
            jVar.getClass();
            gi3.e eVar = gi3.e.f247261c;
            eVar.f247263b.putString("key_background_remux_work_id", this.f309931f);
            eVar.f247263b.putBoolean("key_is_background_video", true);
            r.f309981a.g(jVar.f309950c);
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new MediaErrorInfo(iIntValue == 0 ? l53.h.f296036e : l53.h.f296035d, iIntValue, "go to background remux", null, 8, null)));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new MediaErrorInfo(iIntValue == 0 ? l53.h.f296036e : l53.h.f296035d, iIntValue, "ERROR_TARGET_BITRATE_ERROR remux error", null, 8, null)));
        }
        return f0.f319900a;
    }
}
