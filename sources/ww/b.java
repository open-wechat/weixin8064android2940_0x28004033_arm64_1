package ww;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;

/* loaded from: classes7.dex */
public final class b implements oh3.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f417647a;

    public b(kotlinx.coroutines.q qVar) {
        this.f417647a = qVar;
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6, long j16) {
        m2.j("MicroMsg.AppMsgLogicFeatureService", "summerapp checkBigFileDownload signature:" + str4, null);
        Result.Companion companion = Result.INSTANCE;
        if (str4 == null) {
            str4 = "";
        }
        this.f417647a.resumeWith(Result.m311constructorimpl(str4));
    }
}
