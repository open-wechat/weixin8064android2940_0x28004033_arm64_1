package u74;

import b94.e2;
import b94.x2;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObject;
import f74.v4;

/* loaded from: classes9.dex */
public final class s extends BaseObject implements x2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMediaBrowserService1 f370807d;

    public s(TingMediaBrowserService1 tingMediaBrowserService1) {
        this.f370807d = tingMediaBrowserService1;
    }

    @Override // b94.x2
    public void Q(byte[] context, int i16, byte[] msg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // b94.x2
    public void e(byte[] context, int i16, byte[] msg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // b94.x2
    public void m(long j16, long j17, long j18) {
        TingMediaBrowserService1 tingMediaBrowserService1 = this.f370807d;
        if (Math.abs(j16 - tingMediaBrowserService1.f164721z) < 1000) {
            return;
        }
        tingMediaBrowserService1.f164721z = j16;
        try {
            e2 e2VarO0 = tingMediaBrowserService1.o0();
            if (e2VarO0 != null) {
                int iA = TingMediaBrowserService.C.a(v4.b(e2VarO0));
                TingMediaBrowserService1 tingMediaBrowserService12 = this.f370807d;
                tingMediaBrowserService12.q1(iA, tingMediaBrowserService12.f164719x, j18, j16);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.TingMediaBrowserService1", "onProgressChanged Error:" + e16.getLocalizedMessage(), null);
        }
    }
}
