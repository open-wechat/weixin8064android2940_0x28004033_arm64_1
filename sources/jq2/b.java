package jq2;

import com.tencent.youtu.ytcommon.YTCommonExInterface;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f282112d;

    public b(e eVar) {
        this.f282112d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        YTCommonExInterface.setAppBrightness(this.f282112d.f282123o, 255);
    }
}
