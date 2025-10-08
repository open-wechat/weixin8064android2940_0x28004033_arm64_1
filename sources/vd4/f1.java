package vd4;

import com.tencent.mm.plugin.voip.video.render.VoIPRenderEvent;

/* loaded from: classes12.dex */
public final class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f381016d;

    public f1(p1 p1Var) {
        this.f381016d = p1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p1 p1Var = this.f381016d;
        p1Var.f381096j = true;
        di5.a aVar = p1Var.f381095i;
        if (aVar != null) {
            aVar.invoke();
        }
        new VoIPRenderEvent(1).e();
    }
}
