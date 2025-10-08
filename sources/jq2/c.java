package jq2;

import android.app.Activity;
import com.tencent.youtu.ytcommon.YTCommonExInterface;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f282113d;

    public c(e eVar) {
        this.f282113d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f282113d;
        Activity activity = eVar.f282123o;
        if (activity != null) {
            YTCommonExInterface.setAppBrightness(activity, eVar.f282124p);
        }
    }
}
