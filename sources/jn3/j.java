package jn3;

import com.tencent.mm.plugin.scanner.model.h1;
import com.tencent.mm.plugin.scanner.model.i1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class j implements i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f281481d;

    public j(q qVar) {
        this.f281481d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.ReIdAiScanImageDecodeQueue", "release on task", null);
        if (this.f281481d.f281509a) {
            h1.l();
            this.f281481d.f281509a = false;
        }
        q.f281507v = null;
        q.f281508w = null;
    }
}
