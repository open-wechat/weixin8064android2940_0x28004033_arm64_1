package wc1;

import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vt2.i1;

/* loaded from: classes6.dex */
public final class u implements i1 {

    /* renamed from: a */
    public final /* synthetic */ WAGameRecordShareUI f390452a;

    public u(WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390452a = wAGameRecordShareUI;
    }

    @Override // vt2.i1
    public void a(String str) {
        m2.e("MicroMsg.WAGameRecordShareUI", "stash error", null);
        WAGameRecordShareUI wAGameRecordShareUI = this.f390452a;
        wAGameRecordShareUI.runOnUiThread(new s(wAGameRecordShareUI, str));
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        WAGameRecordShareUI.L6(wAGameRecordShareUI, 3, 1, str);
    }

    @Override // vt2.i1
    public void onCancel() {
        m2.j("MicroMsg.WAGameRecordShareUI", "stash cancel", null);
        WAGameRecordShareUI.L6(this.f390452a, 3, 2, "user cancel");
    }

    @Override // vt2.i1
    public void onSuccess() {
        m2.j("MicroMsg.WAGameRecordShareUI", "stash success", null);
        WAGameRecordShareUI wAGameRecordShareUI = this.f390452a;
        wAGameRecordShareUI.runOnUiThread(new t(wAGameRecordShareUI));
        int i16 = WAGameRecordShareUI.f84951q;
        wAGameRecordShareUI.runOnUiThread(new o(3, wAGameRecordShareUI));
        WAGameRecordShareUI.L6(wAGameRecordShareUI, 3, 0, "ok");
    }
}
