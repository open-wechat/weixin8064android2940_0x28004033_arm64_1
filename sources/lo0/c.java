package lo0;

import androidx.exifinterface.media.ExifInterface;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class c extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f298876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f298877e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, Continuation continuation) {
        super(2, continuation);
        this.f298877e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f298877e, continuation);
        cVar.f298876d = obj;
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String str = this.f298877e;
        try {
            Result.Companion companion = Result.INSTANCE;
            ExifInterface exifInterface = new ExifInterface(str);
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf((exifInterface.getAttribute(ExifInterface.TAG_FOCAL_LENGTH) == null || exifInterface.getAttribute(ExifInterface.TAG_F_NUMBER) == null) ? false : true));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        return Result.m317isFailureimpl(objM311constructorimpl) ? Boolean.FALSE : objM311constructorimpl;
    }
}
