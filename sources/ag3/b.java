package ag3;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d4;
import tw4.e1;

/* loaded from: classes4.dex */
public class b implements d4 {

    /* renamed from: d */
    public final /* synthetic */ c f3173d;

    public b(c cVar) {
        this.f3173d = cVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        c cVar = this.f3173d;
        if (cVar.f3177g.isFinishing()) {
            return false;
        }
        Activity activity = cVar.f3177g;
        cVar.f3175e = e1.P(activity, activity.getString(R.string.yv), cVar.f3177g.getString(R.string.zq), false, true, new a(this));
        return false;
    }
}
