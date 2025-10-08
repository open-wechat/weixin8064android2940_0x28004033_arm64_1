package bz1;

import com.tencent.mm.plugin.ext.provider.ExtContentProviderBase;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;
import nt0.z9;
import rg0.j1;

/* loaded from: classes9.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xo4.b f18695d;

    public b(ExtContentProviderBase extContentProviderBase, xo4.b bVar) {
        this.f18695d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (j1.a()) {
                n8.e().g(new z9(new a(this), null));
            }
        } catch (Exception unused) {
            m2.e("MicroMsg.ExtContentProviderBase", "exception in NetSceneLocalProxy", null);
            this.f18695d.a();
        }
    }
}
