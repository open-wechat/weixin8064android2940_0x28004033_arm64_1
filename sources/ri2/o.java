package ri2;

import ah0.v;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedDeque;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f346360a = new o();

    /* renamed from: b, reason: collision with root package name */
    public static final int f346361b = vi.d.e(a3.f181960a).f381907d;

    public final void a(String scene, JSONObject info) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(info, "info");
        String str = z.f182616a;
        g0.INSTANCE.c(26986, scene, info, 6);
    }

    public final void b(ConcurrentLinkedDeque pendingReportList) {
        kotlin.jvm.internal.o.g(pendingReportList, "pendingReportList");
        if (pendingReportList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(pendingReportList);
        pendingReportList.clear();
        v.N("Finder.FinderFpsReporter", new l(arrayList));
    }
}
