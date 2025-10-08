package km;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.e1;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f291384d;

    public j(l lVar) {
        this.f291384d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.CheckFinderManagerSwithFun", "startShowLoading", null);
        l lVar = this.f291384d;
        Context context = lVar.f291386e;
        lVar.f291387f = e1.P(context, context.getString(R.string.yv), lVar.f291386e.getString(R.string.i4v), true, true, new i(this));
    }
}
