package wc1;

import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vt2.i1;

/* loaded from: classes6.dex */
public final class h implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390434a;

    public h(WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390434a = wAGameRecordShareUI;
    }

    @Override // vt2.i1
    public void a(String str) {
        m2.e("MicroMsg.WAGameRecordShareUI", "share to wegame error", null);
        WAGameRecordShareUI wAGameRecordShareUI = this.f390434a;
        wAGameRecordShareUI.runOnUiThread(new f(wAGameRecordShareUI, str));
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        WAGameRecordShareUI.L6(wAGameRecordShareUI, 0, 1, str);
    }

    @Override // vt2.i1
    public void onCancel() {
        m2.j("MicroMsg.WAGameRecordShareUI", "share to wegame center cancel", null);
        WAGameRecordShareUI.L6(this.f390434a, 0, 2, "user cancel");
    }

    @Override // vt2.i1
    public void onSuccess() {
        WAGameRecordShareUI wAGameRecordShareUI = this.f390434a;
        wAGameRecordShareUI.runOnUiThread(new g(wAGameRecordShareUI));
        WAGameRecordShareUI.L6(wAGameRecordShareUI, 0, 0, "ok");
    }
}
