package wt0;

import java.io.IOException;

/* loaded from: classes8.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f417026d;

    public h(i iVar) {
        this.f417026d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        i iVar = this.f417026d;
        byte[] bArrG = iVar.f417031f.g(iVar.f417029d);
        t tVar = iVar.f417030e;
        if (tVar != null) {
            tVar.a(bArrG);
        }
    }
}
