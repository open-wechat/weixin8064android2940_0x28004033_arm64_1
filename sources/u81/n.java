package u81;

import com.tencent.mm.sdk.platformtools.x3;
import java.util.TimerTask;

/* loaded from: classes8.dex */
public final class n extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f371389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f371390e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f371391f;

    public n(l lVar, w wVar, p pVar) {
        this.f371389d = lVar;
        this.f371390e = wVar;
        this.f371391f = pVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        x3.h(new o(this.f371389d, this.f371390e, this.f371391f));
    }
}
