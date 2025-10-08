package la1;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f extends q3 {

    /* renamed from: a */
    public final long f296994a;

    /* renamed from: b */
    public final int f296995b;

    /* renamed from: c */
    public final /* synthetic */ g f296996c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Looper looper) {
        super(looper);
        this.f296996c = gVar;
        this.f296994a = 5000L;
        this.f296995b = 1;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if ((message != null ? message.what : 0) == this.f296995b) {
            o.d(message);
            Object obj = message.obj;
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            if (num != null) {
                int iIntValue = num.intValue();
                g gVar = this.f296996c;
                m2.j(gVar.f297000e, "timeout for requestId:" + iIntValue, null);
                gVar.b(iIntValue);
            }
        }
    }
}
