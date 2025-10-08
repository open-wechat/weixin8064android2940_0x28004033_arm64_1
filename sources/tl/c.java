package tl;

import com.tencent.mm.autogen.events.UINotifyEvent;

/* loaded from: classes10.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ UINotifyEvent f365371d;

    public c(f fVar, UINotifyEvent uINotifyEvent) {
        this.f365371d = uINotifyEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f365371d.e();
    }
}
