package j04;

import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;
import com.tencent.mm.plugin.sns.ui.picker.view.SnsAlbumPickerFooter;

/* loaded from: classes.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsAlbumPickerUI f275400d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(SnsAlbumPickerUI snsAlbumPickerUI) {
        super(0);
        this.f275400d = snsAlbumPickerUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$footerView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$footerView$2");
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275400d;
        SnsAlbumPickerFooter snsAlbumPickerFooter = new SnsAlbumPickerFooter(snsAlbumPickerUI.getContext());
        ((Button) snsAlbumPickerFooter.findViewById(R.id.kap)).setOnClickListener(new e1(snsAlbumPickerUI));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$footerView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$footerView$2");
        return snsAlbumPickerFooter;
    }
}
