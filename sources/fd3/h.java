package fd3;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public class h extends q3 {

    /* renamed from: a */
    public final /* synthetic */ i f227937a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Looper looper) {
        super(looper);
        this.f227937a = iVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        bo.e.c("NotificationObserver", new g(this, message.getData().getString("com.tencent.mm.notification.observer")), 500L);
    }
}
