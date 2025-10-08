package ns1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.w;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f313998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f313999e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f314000f;

    public a(String str, long j16, long j17) {
        this.f313998d = str;
        this.f313999e = j16;
        this.f314000f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVarJ = w.j(this.f313998d, false);
        if (mVarJ == null || !mVarJ.k()) {
            return;
        }
        g0.INSTANCE.idkeyStat(860L, this.f313999e, this.f314000f, false);
    }
}
