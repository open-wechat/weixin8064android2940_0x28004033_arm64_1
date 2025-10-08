package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class m4 implements com.tencent.mm.ui.widget.dialog.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f330015a;

    public m4(di5.a aVar) {
        this.f330015a = aVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        SnsMethodCalculate.markStartTimeMs("dismiss", "com.tencent.mm.plugin.sns.SnsStarUIHelper$showFirstSettingDialog$2");
        this.f330015a.invoke();
        SnsMethodCalculate.markEndTimeMs("dismiss", "com.tencent.mm.plugin.sns.SnsStarUIHelper$showFirstSettingDialog$2");
    }
}
