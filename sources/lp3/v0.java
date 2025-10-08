package lp3;

import com.tencent.mm.autogen.events.GetSnsTagListEvent;

/* loaded from: classes7.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w0 f299162d;

    public v0(w0 w0Var) {
        this.f299162d = w0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f299162d.getClass();
        GetSnsTagListEvent getSnsTagListEvent = new GetSnsTagListEvent();
        getSnsTagListEvent.f51760g.f213834a = 3;
        getSnsTagListEvent.e();
    }
}
