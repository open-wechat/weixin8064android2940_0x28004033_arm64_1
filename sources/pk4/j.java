package pk4;

import android.webkit.ValueCallback;
import com.tencent.xweb.n2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f328024a;

    public j(Continuation continuation) {
        this.f328024a = continuation;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        this.f328024a.resumeWith(Result.m311constructorimpl((n2) obj));
    }
}
