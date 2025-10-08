package pp1;

import android.content.Context;
import android.os.SystemClock;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;
import yp1.q;

/* loaded from: classes13.dex */
public class f implements d4 {

    /* renamed from: d */
    public final /* synthetic */ g f329378d;

    public f(g gVar) {
        this.f329378d = gVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        g gVar = this.f329378d;
        if (gVar.f329384e == -1) {
            boolean z16 = x8.f182599a;
            gVar.f329384e = SystemClock.elapsedRealtime();
        }
        long j16 = gVar.f329384e;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        if (jElapsedRealtime >= 3590000 && jElapsedRealtime <= 3600000) {
            Toast toast = gVar.f329385f;
            if (toast == null) {
                Context context = a3.f181960a;
                gVar.f329385f = co.a.makeText(context, context.getString(R.string.c_3, Integer.valueOf((int) ((3600000 - jElapsedRealtime) / 1000))), 0);
            } else {
                toast.setText(a3.f181960a.getString(R.string.c_3, Integer.valueOf((int) ((3600000 - jElapsedRealtime) / 1000))));
            }
            gVar.f329385f.show();
        }
        if (jElapsedRealtime < 3600000) {
            return true;
        }
        gVar.f329383d = true;
        gVar.b();
        rp1.a aVar = gVar.f329391l;
        if (aVar != null) {
            ((q) aVar).d(null);
        }
        return false;
    }
}
