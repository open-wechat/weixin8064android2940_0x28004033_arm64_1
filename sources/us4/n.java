package us4;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.q f375433a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f375434b;

    public n(kotlinx.coroutines.q cont) {
        kotlin.jvm.internal.o.g(cont, "cont");
        this.f375433a = cont;
    }

    public final synchronized void a(Object obj) {
        if (!this.f375434b) {
            this.f375434b = true;
            try {
                this.f375433a.resumeWith(Result.m311constructorimpl(obj));
            } catch (Exception e16) {
                m2.n("MicroMsg.SafeResume", e16, "resume", new Object[0]);
            }
        }
    }
}
