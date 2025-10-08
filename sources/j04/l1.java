package j04;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerUI f275451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(SnsAlbumPickerUI snsAlbumPickerUI) {
        super(0);
        this.f275451d = snsAlbumPickerUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initPickerAdapter$5");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initPickerAdapter$5");
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275451d;
        RecyclerView.LayoutManager layoutManager = SnsAlbumPickerUI.P6(snsAlbumPickerUI).getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        int iX = ((GridLayoutManager) layoutManager).x();
        if (iX == r3.getItemCount() - 2) {
            RecyclerView recyclerViewP6 = SnsAlbumPickerUI.P6(snsAlbumPickerUI);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iX + 1));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerViewP6, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerUI$initPickerAdapter$5", "invoke", "()V", "Undefined", "scrollToPosition", "(I)V");
            recyclerViewP6.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerViewP6, "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerUI$initPickerAdapter$5", "invoke", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initPickerAdapter$5");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initPickerAdapter$5");
        return f0Var;
    }
}
