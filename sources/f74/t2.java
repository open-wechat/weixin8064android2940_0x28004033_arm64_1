package f74;

import com.tencent.pigeon.ting.UploadLocalPhotoResult;
import kotlin.Result;

/* loaded from: classes9.dex */
public final class t2 implements s74.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f226977a;

    public t2(di5.l lVar) {
        this.f226977a = lVar;
    }

    public void a(int i16, String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        Result.Companion companion = Result.INSTANCE;
        this.f226977a.invoke(Result.m310boximpl(Result.m311constructorimpl(new UploadLocalPhotoResult(i16, msg, null, 4, null))));
    }
}
