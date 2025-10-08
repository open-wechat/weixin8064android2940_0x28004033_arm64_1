package xh0;

import android.content.Context;
import com.tencent.rtmp.TXLivePlayer;

/* loaded from: classes3.dex */
public class u extends t {
    /* JADX WARN: Illegal instructions before constructor call */
    public u(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.o.f(applicationContext, "getApplicationContext(...)");
        super(applicationContext);
    }

    @Override // xh0.t
    public TXLivePlayer c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new TXLivePlayer(context);
    }
}
