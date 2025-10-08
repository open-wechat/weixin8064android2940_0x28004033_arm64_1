package hx1;

import android.os.Message;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public final class i extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f265563a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, String str) {
        super(str);
        this.f265563a = jVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message == null || message.what != 0) {
            return;
        }
        try {
            this.f265563a.f265565c.c((b) message.obj);
        } catch (Exception unused) {
            g0.INSTANCE.idkeyStat(932L, 114L, 1L, false);
        }
    }
}
