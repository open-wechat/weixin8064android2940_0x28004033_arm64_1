package ra3;

import android.widget.Toast;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f343828d;

    public k(String str) {
        this.f343828d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Toast.makeText(a3.f181960a, this.f343828d, 0).show();
    }
}
