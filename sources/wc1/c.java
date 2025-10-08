package wc1;

import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes6.dex */
public final class c implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390427a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3 f390428b;

    public c(WAGameRecordShareUI wAGameRecordShareUI, o3 o3Var) {
        this.f390427a = wAGameRecordShareUI;
        this.f390428b = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        WAGameRecordShareUI.R6(this.f390427a, 601L, 2L, 2, 2, null, 16, null);
        WAGameRecordShareUI.M6(this.f390427a);
        this.f390428b.z();
    }
}
