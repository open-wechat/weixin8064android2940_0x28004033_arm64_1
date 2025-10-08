package e45;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes.dex */
public final class g0 implements p53.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f218521a;

    public g0(n0 n0Var) {
        this.f218521a = n0Var;
    }

    @Override // p53.w0
    public final void a(int i16, int i17, List resultList, byte[] bArr) {
        kotlin.jvm.internal.o.g(resultList, "resultList");
        m2.j("MicroMsg.ForwardNoteToWeWorkUIC", "onCallback() called with: errorType = [" + i16 + "], errorCode = [" + i17 + "], resultList = [" + resultList + ']', null);
        if (i16 == 0 && i17 == 0) {
            return;
        }
        this.f218521a.K3();
    }
}
