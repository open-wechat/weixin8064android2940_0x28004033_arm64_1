package wc4;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a extends q3 {

    /* renamed from: a */
    public final /* synthetic */ b f390535a;

    public a(b bVar) {
        this.f390535a = bVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        o.g(msg, "msg");
        b bVar = this.f390535a;
        if (bVar.f390538m) {
            return;
        }
        bVar.p("record");
        bVar.n(200);
    }
}
