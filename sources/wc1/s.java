package wc1;

import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import tw4.u7;

/* loaded from: classes6.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f390450e;

    public s(WAGameRecordShareUI wAGameRecordShareUI, String str) {
        this.f390449d = wAGameRecordShareUI;
        this.f390450e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u7.g(this.f390449d, this.f390450e);
    }
}
