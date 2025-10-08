package af1;

import android.util.Size;
import com.tencent.mm.plugin.appbrand.jsruntime.h0;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import ph5.c1;

/* loaded from: classes8.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f2844d;

    /* renamed from: e */
    public final /* synthetic */ Size f2845e;

    /* renamed from: f */
    public final /* synthetic */ h7 f2846f;

    public h(s sVar, Size size, h7 h7Var) {
        this.f2844d = sVar;
        this.f2845e = size;
        this.f2846f = h7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ByteBuffer byteBufferW0;
        s sVar = this.f2844d;
        AtomicInteger atomicInteger = sVar.f2889y;
        int i16 = atomicInteger.get();
        h0 h0VarR = sVar.r();
        Integer numValueOf = (h0VarR == null || (byteBufferW0 = ((com.tencent.mm.plugin.appbrand.jsruntime.n) h0VarR).w0(i16)) == null) ? null : Integer.valueOf(byteBufferW0.capacity());
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        int i17 = sVar.f2871d.f298014d;
        Size size = this.f2845e;
        int width = size.getWidth();
        int height = size.getHeight();
        int i18 = (int) (width * 1.5f * height);
        String str = sVar.f2873f;
        m2.j(str, "doCreateSharedBufferAndNotifyIfNeed, existBufferSize: " + iIntValue + ", expectBufferSize: " + i18, null);
        if (i18 != iIntValue) {
            h0 h0VarR2 = sVar.r();
            if (h0VarR2 == null) {
                m2.e(str, "createSharedBufferThenNotify, bufferId is null", null);
                return;
            }
            int iX = ((com.tencent.mm.plugin.appbrand.jsruntime.n) h0VarR2).X(i18);
            atomicInteger.set(iX);
            h7 component = this.f2846f;
            kotlin.jvm.internal.o.g(component, "component");
            c cVar = new c();
            cVar.t(c1.j(new oh5.l("livePusherId", Integer.valueOf(i17)), new oh5.l("bufferId", Integer.valueOf(iX)), new oh5.l("width", Integer.valueOf(width)), new oh5.l("height", Integer.valueOf(height))));
            component.j(cVar, null);
            if (i16 != 0) {
                m2.j(str, "createSharedBufferThenNotify, release the existBuffer", null);
                h0 h0VarR3 = sVar.r();
                if (h0VarR3 != null) {
                    ((com.tencent.mm.plugin.appbrand.jsruntime.n) h0VarR3).Z(i16);
                }
            }
        }
    }
}
