package lh4;

import com.tencent.mapsdk.rastercore.tools.IO;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f298228d;

    public r(y yVar) {
        this.f298228d = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        u3 u3VarN0 = this.f298228d.N0();
        IO.safeClose(u3VarN0 instanceof Closeable ? (Closeable) u3VarN0 : null);
    }
}
