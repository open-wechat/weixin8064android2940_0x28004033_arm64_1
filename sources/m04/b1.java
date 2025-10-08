package m04;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class b1 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f301680a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f301681b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f301682c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f301683d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q84 f301684e;

    public b1(l1 l1Var, SnsInfo snsInfo, String str, boolean z16, q84 q84Var) {
        this.f301680a = l1Var;
        this.f301681b = snsInfo;
        this.f301682c = str;
        this.f301683d = z16;
        this.f301684e = q84Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$addQuickShare$1$2");
        this.f301680a.h(z16, str, this.f301681b, this.f301682c, this.f301683d, this.f301684e);
        SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$addQuickShare$1$2");
    }
}
