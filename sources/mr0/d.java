package mr0;

import com.tencent.mm.api.IEmojiInfo;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class d implements yp.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f306291a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f306292b;

    public d(kotlinx.coroutines.q qVar, IEmojiInfo iEmojiInfo) {
        this.f306291a = qVar;
        this.f306292b = iEmojiInfo;
    }

    @Override // yp.p
    public void a(boolean z16) {
        kotlinx.coroutines.q qVar = this.f306291a;
        if (!z16) {
            qVar.resumeWith(Result.m311constructorimpl(null));
        } else {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(this.f306292b));
        }
    }
}
