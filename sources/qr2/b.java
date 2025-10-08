package qr2;

import b10.x;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f339320d;

    /* renamed from: e */
    public final /* synthetic */ String f339321e;

    public b(t tVar, String str) {
        this.f339320d = tVar;
        this.f339321e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("executing clear engine: activity=");
        t tVar = this.f339320d;
        sb6.append(tVar.f339359f);
        m2.j("MicroMsg.FlutterVoipPlugin", sb6.toString(), null);
        if (tVar.f339359f == null) {
            ((a10.a) ((x) n0.c(x.class))).aa(this.f339321e);
        }
    }
}
