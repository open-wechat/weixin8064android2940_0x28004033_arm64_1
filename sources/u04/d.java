package u04;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.t4;

/* loaded from: classes4.dex */
public final class d implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f368816d;

    public d(e eVar) {
        this.f368816d = eVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc$showAddPicDialog$2");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        e eVar = this.f368816d;
        if (itemId == 0) {
            eVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getCapturePc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
            v vVar = (v) ((oh5.n) eVar.f368860e).getValue();
            SnsMethodCalculate.markEndTimeMs("getCapturePc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
            vVar.p();
        } else if (itemId == 1) {
            eVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getGoAlbumPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
            m0 m0Var = (m0) ((oh5.n) eVar.f368863h).getValue();
            SnsMethodCalculate.markEndTimeMs("getGoAlbumPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
            m0Var.p();
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc$showAddPicDialog$2");
    }
}
