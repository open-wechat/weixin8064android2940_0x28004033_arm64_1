package m04;

import com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class w2 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsOnlineVideoActivity f301866a;

    public w2(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        this.f301866a = snsOnlineVideoActivity;
    }

    @Override // m04.b
    public final com.tencent.mm.ui.widget.dialog.i1 provide() {
        com.tencent.mm.ui.widget.dialog.i1 i1VarD;
        SnsMethodCalculate.markStartTimeMs("provide", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$1");
        SnsOnlineVideoActivity snsOnlineVideoActivity = this.f301866a;
        snsOnlineVideoActivity.getClass();
        SnsMethodCalculate.markStartTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        l1 l1Var = snsOnlineVideoActivity.f157558v;
        if (l1Var == null) {
            i1VarD = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "getBottomSheet, mShareSheet is null", null);
            SnsMethodCalculate.markEndTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        } else {
            i1VarD = l1Var.d();
            SnsMethodCalculate.markEndTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        }
        SnsMethodCalculate.markEndTimeMs("provide", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$1");
        return i1VarD;
    }
}
