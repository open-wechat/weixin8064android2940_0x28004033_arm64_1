package ne;

import com.tencent.mm.plugin.appbrand.page.ea;
import com.tencent.skyline.ISkylineScrollViewChange;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class c0 implements ISkylineScrollViewChange {

    /* renamed from: a */
    public final /* synthetic */ w f310528a;

    public c0(w wVar) {
        this.f310528a = wVar;
    }

    @Override // com.tencent.skyline.ISkylineScrollViewChange
    public void onScrollViewChange(double d16, double d17, double d18, double d19, double d26, double d27) {
        if (d27 <= 0.0d) {
            Iterator it = new HashSet(this.f310528a.H).iterator();
            while (it.hasNext()) {
                ea eaVar = (ea) it.next();
                if (eaVar != null) {
                    eaVar.a(0, 0, false, true);
                }
            }
        }
    }
}
