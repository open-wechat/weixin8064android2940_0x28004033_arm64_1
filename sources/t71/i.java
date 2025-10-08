package t71;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;

/* loaded from: classes14.dex */
public class i implements m71.h {

    /* renamed from: a */
    public final /* synthetic */ Runnable f361973a;

    /* renamed from: b */
    public final /* synthetic */ AbstractVideoTextureView f361974b;

    public i(AbstractVideoTextureView abstractVideoTextureView, Runnable runnable) {
        this.f361974b = abstractVideoTextureView;
        this.f361973a = runnable;
    }

    public void a() {
        int i16 = AbstractVideoTextureView.Q;
        AbstractVideoTextureView abstractVideoTextureView = this.f361974b;
        abstractVideoTextureView.e("onDataSourceSet#openVideo", new Object[0]);
        Looper mainLooper = Looper.getMainLooper();
        Looper looperMyLooper = Looper.myLooper();
        Runnable runnable = this.f361973a;
        if (mainLooper == looperMyLooper) {
            runnable.run();
        } else {
            abstractVideoTextureView.post(runnable);
        }
    }
}
