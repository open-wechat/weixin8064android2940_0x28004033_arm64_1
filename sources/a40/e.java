package a40;

import android.os.Handler;
import com.tencent.mm.app.r2;
import com.tencent.mm.ipcinvoker.wx_extension.o0;
import com.tencent.mm.ipcinvoker.wx_extension.p0;
import com.tencent.mm.sdk.platformtools.a3;
import rd5.t0;

/* loaded from: classes6.dex */
public class e implements r2 {
    @Override // com.tencent.mm.app.r2
    public Handler getHandler() {
        return null;
    }

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        int i16 = p0.f64441e;
        if (a3.q()) {
            ((t0) t0.f344539d).g(new o0());
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
    }
}
