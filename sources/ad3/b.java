package ad3;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes11.dex */
public class b extends q3 {

    /* renamed from: a */
    public final /* synthetic */ c f2529a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, String str) {
        super(str);
        this.f2529a = cVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        try {
            this.f2529a.a(message);
        } catch (Throwable th6) {
            m2.e("MicroMsg.NormsgSensorEngine", "NormsgSensorEngineWorker handle msg error:" + th6.getMessage(), null);
        }
    }
}
