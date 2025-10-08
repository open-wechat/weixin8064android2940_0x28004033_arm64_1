package wq;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import yo.s0;

/* loaded from: classes3.dex */
public final class b implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f394266a;

    public b(Continuation continuation) {
        this.f394266a = continuation;
    }

    @Override // f4.a
    public void accept(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Continuation continuation = this.f394266a;
        if (zBooleanValue) {
            m2.j("MicroMsg.LivePhotoExportPermissionChain", "permission is granted", null);
            continuation.resumeWith(Result.m311constructorimpl(new s0(true, 0)));
        } else {
            m2.s("MicroMsg.LivePhotoExportPermissionChain", "export permission is error", null);
            continuation.resumeWith(Result.m311constructorimpl(new s0(true, 100)));
        }
    }
}
