package wc1;

import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import kotlin.jvm.internal.h0;

/* loaded from: classes6.dex */
public final class n implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390440a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f390441b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f390442c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f390443d;

    public n(WAGameRecordShareUI wAGameRecordShareUI, long j16, h0 h0Var, o3 o3Var) {
        this.f390440a = wAGameRecordShareUI;
        this.f390441b = j16;
        this.f390442c = h0Var;
        this.f390443d = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        WAGameRecordShareUI wAGameRecordShareUI = this.f390440a;
        long j16 = this.f390441b;
        String str = (String) this.f390442c.f292782d;
        int i16 = WAGameRecordShareUI.f84951q;
        wAGameRecordShareUI.Q6(602L, j16, 2, 2, str);
        this.f390443d.z();
    }
}
