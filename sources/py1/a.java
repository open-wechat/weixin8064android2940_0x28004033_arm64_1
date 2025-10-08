package py1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes11.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f331815d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f331816e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f331817f;

    public a(long j16, Activity activity, int i16) {
        this.f331815d = j16;
        this.f331816e = activity;
        this.f331817f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jNanoTime = System.nanoTime() - this.f331815d;
        float f16 = jNanoTime / 1000000;
        StringBuilder sb6 = new StringBuilder("oncreate costMs:");
        sb6.append(f16);
        sb6.append(" costNs:");
        sb6.append(jNanoTime);
        sb6.append(" act:");
        Activity activity = this.f331816e;
        sb6.append(activity.getClass().getName());
        m2.j("ActivityStartReportHelper", sb6.toString(), null);
        o oVar = o.f331843a;
        o.f331845c.add(new j(activity.getClass().getName(), jNanoTime, this.f331817f, -1));
        if (activity instanceof MMFragmentActivity) {
            s75.l lVar = ((MMFragmentActivity) activity).inflateXMLInfo;
            long j16 = (long) f16;
            lVar.f353720b = j16;
            if (j16 == 0 || !m2.k()) {
                return;
            }
            lVar.b();
        }
    }
}
