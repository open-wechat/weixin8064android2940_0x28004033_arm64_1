package bc1;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import e65.e;

/* loaded from: classes3.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f14155a;

    public c(p pVar) {
        this.f14155a = pVar;
    }

    @Override // e65.e
    public final void a(Object obj) {
        if (obj instanceof Exception) {
            m2.e("MicroMsg.CgiCheckWxaShortLink", "checkAsync exception" + ((Exception) obj).getMessage(), null);
        }
        this.f14155a.invoke(Boolean.FALSE, null);
    }
}
