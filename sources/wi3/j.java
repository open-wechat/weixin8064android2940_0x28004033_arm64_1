package wi3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j implements w63.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f392245d;

    public j(Continuation continuation) {
        this.f392245d = continuation;
    }

    @Override // w63.k
    public final void b(int i16) {
        m2.e("MicroMsg.CameraKitRecorder", "stopRecord >> errorCallback: " + i16, null);
        Result.Companion companion = Result.INSTANCE;
        this.f392245d.resumeWith(Result.m311constructorimpl(new oh5.l(-2, null)));
    }
}
