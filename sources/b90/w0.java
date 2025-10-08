package b90;

import android.os.Handler;
import android.text.TextUtils;
import com.tencent.mm.app.r2;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public class w0 implements r2 {
    @Override // com.tencent.mm.app.r2
    public Handler getHandler() {
        return null;
    }

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        a3.q();
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (a3.q()) {
            if (!TextUtils.isEmpty(vn.w0.c()) || rg0.j1.a()) {
                a90.q.aa();
            }
        }
    }
}
