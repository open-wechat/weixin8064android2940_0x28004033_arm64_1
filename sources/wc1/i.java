package wc1;

import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vt2.i1;

/* loaded from: classes6.dex */
public final class i implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390435a;

    public i(WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390435a = wAGameRecordShareUI;
    }

    @Override // vt2.i1
    public void a(String str) {
        m2.j("MicroMsg.WAGameRecordShareUI", "hy: share to friend err! " + str, null);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        WAGameRecordShareUI.L6(this.f390435a, 1, 1, str);
    }

    @Override // vt2.i1
    public void onCancel() {
        m2.j("MicroMsg.WAGameRecordShareUI", "hy: share to friend cancel!", null);
        WAGameRecordShareUI.L6(this.f390435a, 1, 2, "user cancel");
    }

    @Override // vt2.i1
    public void onSuccess() {
        m2.j("MicroMsg.WAGameRecordShareUI", "hy: share to friend done", null);
        int i16 = WAGameRecordShareUI.f84951q;
        WAGameRecordShareUI wAGameRecordShareUI = this.f390435a;
        wAGameRecordShareUI.getClass();
        wAGameRecordShareUI.runOnUiThread(new o(1, wAGameRecordShareUI));
        WAGameRecordShareUI.L6(wAGameRecordShareUI, 1, 0, "ok");
    }
}
