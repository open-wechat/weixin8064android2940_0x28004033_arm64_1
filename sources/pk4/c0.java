package pk4;

import com.tencent.mm.ui.widget.MMWebView;
import kotlin.Result;

/* loaded from: classes4.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f328005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMWebView f328006e;

    public c0(kotlinx.coroutines.q qVar, MMWebView mMWebView) {
        this.f328005d = qVar;
        this.f328006e = mMWebView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlinx.coroutines.q qVar = this.f328005d;
        if (((kotlinx.coroutines.r) qVar).m()) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(Integer.valueOf(this.f328006e.getWebScrollY())));
        }
    }
}
