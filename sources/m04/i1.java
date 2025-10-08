package m04;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.g4;
import tw4.o4;

/* loaded from: classes9.dex */
public final class i1 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ l1 f301741d;

    /* renamed from: e */
    public final /* synthetic */ int[] f301742e;

    public i1(l1 l1Var, int[] iArr) {
        this.f301741d = l1Var;
        this.f301742e = iArr;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$updateSheetMenus$1$1");
        l1 l1Var = this.f301741d;
        Activity activityC = l1Var.c();
        kotlin.jvm.internal.o.d(g4Var);
        l1.a(l1Var, activityC, this.f301742e, g4Var);
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$updateSheetMenus$1$1");
    }
}
