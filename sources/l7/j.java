package l7;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.util.List;

/* loaded from: classes9.dex */
public final class j extends Handler implements b {

    /* renamed from: d, reason: collision with root package name */
    public final List f296298d;

    public j(String str, List list) {
        super(Looper.getMainLooper());
        this.f296298d = list;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        for (b bVar : this.f296298d) {
            File file = (File) message.obj;
            int i16 = message.arg1;
            j jVar = (j) bVar;
            Message messageObtainMessage = jVar.obtainMessage();
            messageObtainMessage.arg1 = i16;
            messageObtainMessage.obj = file;
            jVar.sendMessage(messageObtainMessage);
        }
    }
}
