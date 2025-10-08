package ho0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;

/* loaded from: classes.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f263539d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(kotlinx.coroutines.q qVar) {
        super(1);
        this.f263539d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Exception it = (Exception) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.e("VideoSubtitleService", "extractAudio: " + it.getMessage(), it);
        kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) this.f263539d;
        if (rVar.m()) {
            rVar.resumeWith(Result.m311constructorimpl(null));
        }
        return oh5.f0.f319900a;
    }
}
