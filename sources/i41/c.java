package i41;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f266663d;

    /* renamed from: e */
    public final /* synthetic */ d f266664e;

    public c(d dVar, int i16) {
        this.f266664e = dVar;
        this.f266663d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.Ble.ConnectAction", "close", new Object[0]);
        d dVar = this.f266664e;
        dVar.f286112a.k(false);
        dVar.p(new k41.m(CodecError.CONFIG_SURFACE_NULL, "fail:connection fail status:" + this.f266663d, f51.c.I, null));
        dVar.m();
    }
}
