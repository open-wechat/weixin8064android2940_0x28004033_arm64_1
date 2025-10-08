package m04;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class a1 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f301670a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f301671b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f301672c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f301673d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q84 f301674e;

    public a1(l1 l1Var, SnsInfo snsInfo, String str, boolean z16, q84 q84Var) {
        this.f301670a = l1Var;
        this.f301671b = snsInfo;
        this.f301672c = str;
        this.f301673d = z16;
        this.f301674e = q84Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$addQuickShare$1$1");
        this.f301670a.h(z16, str, this.f301671b, this.f301672c, this.f301673d, this.f301674e);
        SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$addQuickShare$1$1");
    }
}
