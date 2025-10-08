package ja3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes7.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f278952d;

    public k(l lVar) {
        this.f278952d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        l lVar = this.f278952d;
        if (jCurrentTimeMillis - lVar.f278953a > 10000) {
            lVar.f278953a = System.currentTimeMillis();
            Context context = a3.f181960a;
            co.a.makeText(context, context.getString(R.string.h3v), 0).show();
        }
    }
}
