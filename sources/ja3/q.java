package ja3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public class q implements Runnable {
    public q(r rVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = a3.f181960a;
        co.a.makeText(context, context.getString(R.string.h3v), 0).show();
    }
}
