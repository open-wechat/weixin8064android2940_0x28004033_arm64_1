package ed;

import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsruntime.v;
import hg.i;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import ji5.k;
import kotlin.jvm.internal.o;
import wk5.h0;
import wk5.i0;
import wk5.n0;

/* loaded from: classes8.dex */
public class c extends h {

    /* renamed from: a, reason: collision with root package name */
    public final g f220481a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g bufferConfig) {
        super(bufferConfig);
        o.g(bufferConfig, "bufferConfig");
        this.f220481a = bufferConfig;
    }

    @Override // x7.c
    public String a() {
        return "NativeBuffer";
    }

    @Override // x7.c
    public boolean accept(Object obj) {
        if (obj instanceof String) {
            return i0.x((String) obj, "nativebuffer://", false, 2, null);
        }
        return false;
    }

    @Override // x7.c
    public x7.b b(Object obj, ImageDecodeConfig imageDecodeConfig) {
        x7.b bVar = new x7.b();
        o.e(obj, "null cannot be cast to non-null type kotlin.String");
        Integer numG = h0.g(n0.h0((String) obj, new k(15, r5.length() - 1)));
        if (numG != null) {
            WeakReference weakReference = ((dd.e) this.f220481a).f210127a;
            ByteBuffer byteBufferT0 = (weakReference.get() != null ? (v) ((AppBrandRuntime) weakReference.get()).g0().getF139120e().r0(v.class) : null).t0(numG.intValue(), false);
            if (byteBufferT0 == null) {
                i.f261300a.w("MicroMsg.AppBrandNativeBufferImageStreamFetcher", "hy: can not found buffer in buffer addon", new Object[0]);
                bVar.f421182b = "Not found native buffer in buffer addon!";
            } else {
                byteBufferT0.position(0);
                byte[] bArr = new byte[byteBufferT0.remaining()];
                byteBufferT0.get(bArr);
                bVar.f421181a = new ByteArrayInputStream(bArr);
            }
        } else {
            i.f261300a.w("MicroMsg.AppBrandNativeBufferImageStreamFetcher", "hy: not providing int as native buffer key!", new Object[0]);
            bVar.f421182b = "Not invalid native buffer key!";
        }
        return bVar;
    }
}
