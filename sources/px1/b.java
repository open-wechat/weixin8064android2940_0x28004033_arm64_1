package px1;

import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import jy1.q;

/* loaded from: classes14.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f331636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f331637e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f331638f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f331639g;

    public b(f fVar, boolean z16, String str, String str2) {
        this.f331639g = fVar;
        this.f331636d = z16;
        this.f331637e = str;
        this.f331638f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        WeakReference weakReference;
        ViewGroup viewGroup;
        f fVar = this.f331639g;
        f.f(fVar);
        int i16 = fVar.f331646c;
        if (i16 == 0) {
            q qVarA = q.a();
            qVarA.getClass();
            String str = fVar.f331660q;
            if ("com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI".equals(str) || "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI".equals(str)) {
                String str2 = "123_" + System.currentTimeMillis();
                qVarA.f284681h = str2;
                m2.j("HABBYGE-MALI.SnsMonitor", "curTimeSessionId update %s", str2);
            }
        }
        if (this.f331636d) {
            fVar.m(this.f331637e, this.f331638f);
            if (i16 != 0 || (weakReference = fVar.f331667x) == null || (viewGroup = (ViewGroup) weakReference.get()) == null) {
                return;
            }
            fVar.d(viewGroup, fVar.f331668y, fVar.f331669z);
        }
    }
}
