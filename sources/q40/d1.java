package q40;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes6.dex */
public final class d1 {

    /* renamed from: a */
    public final di5.l f332946a;

    /* renamed from: b */
    public final String f332947b;

    /* renamed from: c */
    public boolean f332948c;

    public d1(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f332946a = callback;
        this.f332947b = "ResultCallbackHolder";
    }

    public final void a(Object obj) {
        if (this.f332948c) {
            m2.j(this.f332947b, "invoke: duplicate", null);
            return;
        }
        this.f332948c = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            this.f332946a.invoke(Result.m310boximpl(Result.m311constructorimpl(obj)));
            Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }
}
