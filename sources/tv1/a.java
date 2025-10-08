package tv1;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f367152d;

    /* renamed from: e, reason: collision with root package name */
    public final r6 f367153e;

    public a(String str, r6 r6Var) {
        this.f367152d = str;
        this.f367153e = r6Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        byte[] bArrT0 = x8.t0(this.f367152d);
        if (bArrT0 != null) {
            w6.T(this.f367153e.t(), bArrT0, 0, bArrT0.length);
        }
    }

    public String toString() {
        return super.toString() + "|DownloadRunnable";
    }
}
