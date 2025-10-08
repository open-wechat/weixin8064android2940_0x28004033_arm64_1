package wc1;

import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vt2.i1;

/* loaded from: classes6.dex */
public final class j implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390436a;

    public j(WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390436a = wAGameRecordShareUI;
    }

    @Override // vt2.i1
    public void a(String str) {
        m2.j("MicroMsg.WAGameRecordShareUI", "hy: share to sns err! " + str, null);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        WAGameRecordShareUI.L6(this.f390436a, 2, 1, str);
    }

    @Override // vt2.i1
    public void onCancel() {
        m2.j("MicroMsg.WAGameRecordShareUI", "hy: share to sns cancel!", null);
        WAGameRecordShareUI.L6(this.f390436a, 2, 2, "user cancel");
    }

    @Override // vt2.i1
    public void onSuccess() {
        m2.j("MicroMsg.WAGameRecordShareUI", "hy: share to sns done", null);
        int i16 = WAGameRecordShareUI.f84951q;
        WAGameRecordShareUI wAGameRecordShareUI = this.f390436a;
        wAGameRecordShareUI.getClass();
        wAGameRecordShareUI.runOnUiThread(new o(2, wAGameRecordShareUI));
        WAGameRecordShareUI.L6(wAGameRecordShareUI, 2, 0, "ok");
    }
}
