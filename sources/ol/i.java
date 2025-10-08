package ol;

import android.app.Application;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rd5.t0;
import v55.d1;

/* loaded from: classes11.dex */
public final class i {

    /* renamed from: g, reason: collision with root package name */
    public static final d1 f320405g = new d();

    /* renamed from: a, reason: collision with root package name */
    public final h f320406a = new h(this, null);

    /* renamed from: b, reason: collision with root package name */
    public final g f320407b = new g(this);

    /* renamed from: c, reason: collision with root package name */
    public final Application[] f320408c = {null};

    /* renamed from: d, reason: collision with root package name */
    public final Boolean[] f320409d = {null};

    /* renamed from: e, reason: collision with root package name */
    public final List f320410e = new ArrayList(32);

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f320411f = false;

    public static void a(i iVar) {
        m2.j("MicroMsg.FirstScreenArrangement2", "[+] performAndCleanPendingActionsLocked: pending action count: %s.", Integer.valueOf(((ArrayList) iVar.f320410e).size()));
        Iterator it = ((ArrayList) iVar.f320410e).iterator();
        while (it.hasNext()) {
            ((t0) t0.f344539d).h((Runnable) it.next(), "FirstScreenArrangedTasks");
        }
        ((ArrayList) iVar.f320410e).clear();
    }
}
