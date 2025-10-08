package p04;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes4.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseSelectVisibleRangeUI f323572d;

    public i(BaseSelectVisibleRangeUI baseSelectVisibleRangeUI) {
        this.f323572d = baseSelectVisibleRangeUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$6");
        int i17 = BaseSelectVisibleRangeUI.E;
        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        BaseSelectVisibleRangeUI baseSelectVisibleRangeUI = this.f323572d;
        baseSelectVisibleRangeUI.f160822v = true;
        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        lz2.b bVarA = lz2.a.a();
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        ArrayList arrayList = baseSelectVisibleRangeUI.C;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        ((kz2.b) bVarA).a(arrayList);
        r3 r3VarP = e1.P(baseSelectVisibleRangeUI, null, baseSelectVisibleRangeUI.getString(R.string.jbl), false, false, null);
        SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        baseSelectVisibleRangeUI.f160824x = r3VarP;
        SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$6");
    }
}
