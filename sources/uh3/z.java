package uh3;

import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;

/* loaded from: classes13.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMRecordUI f373036d;

    public z(MMRecordUI mMRecordUI) {
        this.f373036d = mMRecordUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BasePluginLayout basePluginLayout;
        vh3.h hVar = this.f373036d.f146417i;
        if (hVar == null || (basePluginLayout = hVar.f381806g) == null) {
            return;
        }
        basePluginLayout.r();
    }
}
