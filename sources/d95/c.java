package d95;

import android.media.MediaCodec;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes13.dex */
public final class c implements m {
    public r a(a codecConfig) {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(codecConfig, "codecConfig");
        try {
            Result.Companion companion = Result.INSTANCE;
            boolean z16 = codecConfig.f209315a;
            String str = codecConfig.f209316b;
            MediaCodec mediaCodecCreateEncoderByType = z16 ? MediaCodec.createEncoderByType(str) : MediaCodec.createDecoderByType(str);
            kotlin.jvm.internal.o.d(mediaCodecCreateEncoderByType);
            objM311constructorimpl = Result.m311constructorimpl(new s(mediaCodecCreateEncoderByType));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("MicroMsg.CodecProviderImpl", "get codec error ", thM314exceptionOrNullimpl);
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        return (r) objM311constructorimpl;
    }
}
