package nn3;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f312861d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f312862e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Bitmap bitmap, String str, Continuation continuation) {
        super(2, continuation);
        this.f312861d = bitmap;
        this.f312862e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f312861d, this.f312862e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean zZ0;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            zZ0 = com.tencent.mm.sdk.platformtools.x.z0(this.f312861d, 100, Bitmap.CompressFormat.JPEG, this.f312862e, true);
        } catch (Throwable th6) {
            m2.j("MicroMsg.AIScanImageCdnUploadUtil", "save bitmap to image fail:" + th6.getLocalizedMessage(), null);
            zZ0 = false;
        }
        return Boolean.valueOf(zZ0);
    }
}
