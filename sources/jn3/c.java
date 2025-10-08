package jn3;

import com.tencent.mm.plugin.scanner.model.h1;
import com.tencent.mm.plugin.scanner.model.i1;

/* loaded from: classes13.dex */
public class c implements i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f281452d;

    public c(g gVar) {
        this.f281452d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f281452d;
        if (gVar.f281463d) {
            h1.l();
            gVar.f281463d = false;
        }
    }
}
