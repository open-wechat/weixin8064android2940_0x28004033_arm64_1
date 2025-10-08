package lo0;

import android.media.MediaMetadataRetriever;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class d extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f298878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f298879e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, Continuation continuation) {
        super(2, continuation);
        this.f298879e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f298879e, continuation);
        dVar.f298878d = obj;
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        String str = this.f298879e;
        try {
            Result.Companion companion = Result.INSTANCE;
            mediaMetadataRetriever.setDataSource(str);
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf(mediaMetadataRetriever.extractMetadata(23) != null));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = bool;
        }
        boolean zBooleanValue = ((Boolean) objM311constructorimpl).booleanValue();
        try {
            mediaMetadataRetriever.release();
            Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th7) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th7));
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
