package wm1;

import com.tencent.mm.autogen.events.ScreenCastEvent;

/* loaded from: classes7.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f393559d;

    public l(n nVar) {
        this.f393559d = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f393559d;
        if (nVar.da()) {
            ScreenCastEvent screenCastEvent = new ScreenCastEvent();
            screenCastEvent.f52088g.f212862a = true;
            screenCastEvent.e();
        } else {
            ScreenCastEvent screenCastEvent2 = new ScreenCastEvent();
            screenCastEvent2.f52088g.f212862a = false;
            screenCastEvent2.e();
            nVar.aa();
        }
    }
}
