package gc4;

import android.content.Intent;
import android.os.Bundle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;
import ui3.y;
import ui3.z;

/* loaded from: classes13.dex */
public final class l extends ki3.a implements z {

    /* renamed from: f, reason: collision with root package name */
    public final Intent f237278f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f237279g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(z status, Intent intent) {
        super(status, null);
        o.g(status, "status");
        o.g(intent, "intent");
        this.f237278f = intent;
        this.f237279g = new HashMap();
    }

    public final k A(String reportId) {
        o.g(reportId, "reportId");
        HashMap map = this.f237279g;
        if (map.get(reportId) == null) {
            return null;
        }
        Object obj = map.get(reportId);
        o.e(obj, "null cannot be cast to non-null type T of com.tencent.mm.plugin.vlog.ui.timelineeditor.report.TimelineEditorReportPlugin.getReportInfo");
        return (k) obj;
    }

    @Override // ui3.z
    public void l(y status, Bundle bundle) {
        o.g(status, "status");
        Iterator it = this.f237279g.entrySet().iterator();
        while (it.hasNext()) {
            ((k) ((Map.Entry) it.next()).getValue()).l(status, bundle);
        }
    }

    @Override // ki3.r2
    public void onPause() {
        Iterator it = this.f237279g.entrySet().iterator();
        while (it.hasNext()) {
            ((k) ((Map.Entry) it.next()).getValue()).b();
        }
    }

    @Override // ki3.r2
    public void onResume() {
        Iterator it = this.f237279g.entrySet().iterator();
        while (it.hasNext()) {
            ((k) ((Map.Entry) it.next()).getValue()).c();
        }
    }

    @Override // ki3.r2
    public void release() {
        this.f237279g.clear();
    }

    public final void z(k info) {
        o.g(info, "info");
        this.f237279g.put(info.f(), info);
        info.a(this.f237278f);
    }
}
