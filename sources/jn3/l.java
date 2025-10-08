package jn3;

import com.tencent.mm.plugin.scanner.model.b1;
import com.tencent.mm.plugin.scanner.model.h1;
import com.tencent.mm.plugin.scanner.model.i1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class l implements i1 {

    /* renamed from: d */
    public final /* synthetic */ q f281483d;

    public l(q qVar) {
        this.f281483d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f281483d.f281509a && h1.f149569k == b1.f149491e) {
            m2.e("MicroMsg.ScanFastFocusEngineManager", "resetNoBoxCount", null);
            h1.f149568j.resetNoBoxCount();
        }
    }
}
