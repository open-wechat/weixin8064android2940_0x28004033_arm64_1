package ww;

import kotlin.Result;

/* loaded from: classes7.dex */
public final class e implements mp4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f417674a;

    public e(kotlinx.coroutines.q qVar) {
        this.f417674a = qVar;
    }

    @Override // mp4.d
    public final void a(String str, String str2, String str3, String str4, String str5, String str6, long j16) {
        Result.Companion companion = Result.INSTANCE;
        if (str4 == null) {
            str4 = "";
        }
        this.f417674a.resumeWith(Result.m311constructorimpl(str4));
    }
}
