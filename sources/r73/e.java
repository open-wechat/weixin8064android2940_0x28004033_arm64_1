package r73;

import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import jt.r0;
import tw4.u7;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f342956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f342957e;

    public e(f fVar, r0 r0Var) {
        this.f342956d = fVar;
        this.f342957e = r0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Toast toast = this.f342956d.f342968t;
        if (toast != null) {
            toast.cancel();
        }
        this.f342956d.f342968t = u7.c(a3.f181960a, a3.f181964e.getString(R.string.f48393m21, this.f342957e.f284105b));
        Toast toast2 = this.f342956d.f342968t;
        if (toast2 != null) {
            toast2.show();
        }
    }
}
