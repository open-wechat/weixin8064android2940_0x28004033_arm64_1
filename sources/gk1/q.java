package gk1;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.s6;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r6 f247878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f247879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f247880f;

    public q(r6 r6Var, String str, String str2) {
        this.f247878d = r6Var;
        this.f247879e = str;
        this.f247880f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r6 r6Var = this.f247878d;
        try {
            if (!r6Var.m()) {
                r6Var.H();
            }
            r6 r6Var2 = new r6(this.f247879e + "/LocalDraft");
            if (!r6Var2.m()) {
                r6Var2.k();
            }
            String text = this.f247880f;
            Charset charsetForName = Charset.forName(rv.f32703b);
            kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
            kotlin.jvm.internal.o.g(text, "text");
            byte[] bytes = text.getBytes(charsetForName);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            s6.c(r6Var2, bytes);
        } catch (Exception e16) {
            m2.n("BizPersonalDraftFeatureService", e16, "writeDraft exception", new Object[0]);
        }
    }
}
