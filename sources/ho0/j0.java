package ho0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;

/* loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f263546d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(kotlinx.coroutines.q qVar) {
        super(1);
        this.f263546d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String audioFilePath = (String) obj;
        kotlin.jvm.internal.o.g(audioFilePath, "audioFilePath");
        m2.j("VideoSubtitleService", "result audioFilePath ".concat(audioFilePath), null);
        kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) this.f263546d;
        if (rVar.m()) {
            rVar.resumeWith(Result.m311constructorimpl(audioFilePath));
        }
        return oh5.f0.f319900a;
    }
}
