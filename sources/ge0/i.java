package ge0;

import android.os.Handler;
import com.tencent.mm.app.r2;

/* loaded from: classes6.dex */
public class i implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean[] f237678d = {false};

    @Override // com.tencent.mm.app.r2
    public Handler getHandler() {
        return null;
    }

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        boolean[] zArr = f237678d;
        synchronized (zArr) {
            zArr[0] = false;
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        boolean[] zArr = f237678d;
        synchronized (zArr) {
            zArr[0] = true;
        }
    }
}
