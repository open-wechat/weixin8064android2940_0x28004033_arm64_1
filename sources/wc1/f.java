package wc1;

import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import tw4.u7;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f390432e;

    public f(WAGameRecordShareUI wAGameRecordShareUI, String str) {
        this.f390431d = wAGameRecordShareUI;
        this.f390432e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u7.g(this.f390431d, this.f390432e);
    }
}
