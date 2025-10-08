package hx1;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import zk5.w;
import zk5.z;

/* loaded from: classes13.dex */
public final class r extends a {

    /* renamed from: b */
    public final x0 f265580b = y0.a(new k());

    /* renamed from: c */
    public final w f265581c = z.a(10, null, null, 6, null);

    /* renamed from: d */
    public final oh5.g f265582d = oh5.h.a(new q(this));

    @Override // hx1.a
    public void a() {
        y0.e(this.f265580b, null, 1, null);
    }

    @Override // hx1.a
    public void b(b bVar) {
        if (bVar == null) {
            return;
        }
        oh5.g gVar = this.f265582d;
        Message messageObtainMessage = ((q3) ((oh5.n) gVar).getValue()).obtainMessage();
        messageObtainMessage.what = 0;
        messageObtainMessage.obj = bVar;
        ((q3) ((oh5.n) gVar).getValue()).sendMessage(messageObtainMessage);
    }
}
