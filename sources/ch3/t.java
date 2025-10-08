package ch3;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import rg0.j1;

/* loaded from: classes8.dex */
public final class t extends q3 {
    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (msg.what == 1) {
            j1.d().g(new a(2, 0.0f, 0.0f, 0, 0, "", ""));
        }
    }
}
