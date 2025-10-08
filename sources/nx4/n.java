package nx4;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.WeakHashMap;

/* loaded from: classes7.dex */
public class n extends q3 {
    static {
        e eVar = e.f315280a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n() throws Exception {
        Looper looperMyLooper = Looper.myLooper();
        super(looperMyLooper);
        new WeakHashMap();
        if (!kotlin.jvm.internal.o.b(Looper.getMainLooper(), looperMyLooper)) {
            throw new Exception("ChattingMMHandler can only be created for mainThread");
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void afterDispatchMessage(Message message) {
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void beforeDispatchMessage(Message message) {
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void beforeSendMessage(Message message, long j16) {
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void postUI(Runnable runnable) {
        post(runnable);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void postUIDelayed(Runnable runnable, long j16) {
        postDelayed(runnable, j16);
    }
}
