package r35;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f341834d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar) {
        super(0);
        this.f341834d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        e eVar = this.f341834d;
        eVar.getClass();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            List listC3 = eVar.C3(eVar.B3());
            m2.j("MicroMsg.ScreenShotPrintLayoutUIC", "printLayoutInfo begin", null);
            Iterator it = ((ArrayList) listC3).iterator();
            while (it.hasNext()) {
                m2.j("MicroMsg.ScreenShotPrintLayoutUIC", (String) it.next(), null);
            }
            m2.j("MicroMsg.ScreenShotPrintLayoutUIC", "printLayoutInfo end cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        } catch (Throwable th6) {
            m2.n("MicroMsg.ScreenShotPrintLayoutUIC", th6, "printLayoutInfo err", new Object[0]);
        }
        return f0.f319900a;
    }
}
