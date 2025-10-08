package vh3;

import android.content.Intent;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;

/* loaded from: classes13.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f381789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f381790e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f381791f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Intent f381792g;

    public d(h hVar, int i16, int i17, Intent intent) {
        this.f381789d = hVar;
        this.f381790e = i16;
        this.f381791f = i17;
        this.f381792g = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BasePluginLayout basePluginLayout = this.f381789d.f381806g;
        if (basePluginLayout != null) {
            basePluginLayout.onActivityResult(this.f381790e, this.f381791f, this.f381792g);
        }
    }
}
