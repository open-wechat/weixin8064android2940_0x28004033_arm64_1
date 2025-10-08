package px1;

import com.tencent.mm.autogen.events.SnsSessionChangeEvent;
import dl.sw;
import jy1.q;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f331641d;

    public d(f fVar) {
        this.f331641d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = q.a().f284681h;
        f fVar = this.f331641d;
        fVar.getClass();
        if (str == null || str.isEmpty()) {
            return;
        }
        SnsSessionChangeEvent snsSessionChangeEvent = new SnsSessionChangeEvent();
        sw swVar = snsSessionChangeEvent.f52178g;
        swVar.f214129b = str;
        swVar.f214128a = fVar.f331660q;
        snsSessionChangeEvent.e();
    }
}
