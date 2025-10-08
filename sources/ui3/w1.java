package ui3;

import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public final class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordPluginLayout f373202d;

    public w1(RecordPluginLayout recordPluginLayout) {
        this.f373202d = recordPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecordPluginLayout recordPluginLayout = this.f373202d;
        RecordConfigProvider configProvider = recordPluginLayout.getConfigProvider();
        if (configProvider != null ? kotlin.jvm.internal.o.b(configProvider.f146469u, Boolean.TRUE) : false) {
            RecordConfigProvider configProvider2 = recordPluginLayout.getConfigProvider();
            w6.h(configProvider2 != null ? configProvider2.A : null);
        }
        RecordConfigProvider configProvider3 = recordPluginLayout.getConfigProvider();
        w6.h(configProvider3 != null ? configProvider3.D : null);
    }
}
