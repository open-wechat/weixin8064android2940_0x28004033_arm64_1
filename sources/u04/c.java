package u04;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import tw4.g4;
import tw4.o4;
import yy0.o1;

/* loaded from: classes4.dex */
public final class c implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f368808d;

    public c(e eVar) {
        this.f368808d = eVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 menu) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc$showAddPicDialog$1");
        kotlin.jvm.internal.o.g(menu, "menu");
        boolean z16 = o1.f440449a;
        SnsMethodCalculate.markStartTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc");
        e eVar = this.f368808d;
        MMActivity mMActivityC = eVar.c();
        SnsMethodCalculate.markEndTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc");
        menu.f(0, mMActivityC.getString(R.string.f46378u4));
        SnsMethodCalculate.markStartTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc");
        MMActivity mMActivityC2 = eVar.c();
        SnsMethodCalculate.markEndTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc");
        menu.f(1, mMActivityC2.getString(R.string.f46386uc));
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc$showAddPicDialog$1");
    }
}
