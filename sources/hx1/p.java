package hx1;

import android.os.Message;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.n3;

/* loaded from: classes13.dex */
public final class p implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f265578d;

    public p(r rVar) {
        this.f265578d = rVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what == 0) {
            try {
                Object obj = it.obj;
                b bVar = obj instanceof b ? (b) obj : null;
                if (bVar != null) {
                }
            } catch (Exception unused) {
                g0.INSTANCE.idkeyStat(932L, 114L, 1L, false);
            }
        }
        return true;
    }
}
