package t81;

import android.app.Activity;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f362345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f362346e;

    public x(z zVar, Activity activity, float f16) {
        this.f362345d = activity;
        this.f362346e = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Activity activity = this.f362345d;
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        float f16 = this.f362346e;
        if (f16 < 0.01f) {
            f16 = 0.01f;
        }
        attributes.screenBrightness = f16;
        activity.getWindow().setAttributes(attributes);
        m2.s("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "setScreenBrightness, brightness:%s", Float.valueOf(attributes.screenBrightness));
    }
}
