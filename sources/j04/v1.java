package j04;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;

/* loaded from: classes4.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsAlbumPickerUI f275484d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(SnsAlbumPickerUI snsAlbumPickerUI) {
        super(0);
        this.f275484d = snsAlbumPickerUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$mSnsAlbumPickerAdapter$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$mSnsAlbumPickerAdapter$2");
        int i16 = SnsAlbumPickerUI.I;
        SnsMethodCalculate.markStartTimeMs("access$makeInstanceSnsListPickerAdapter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275484d;
        snsAlbumPickerUI.getClass();
        SnsMethodCalculate.markStartTimeMs("makeInstanceSnsListPickerAdapter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        AppCompatActivity context = snsAlbumPickerUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        g0 g0Var = new g0(context, snsAlbumPickerUI.f160213p, snsAlbumPickerUI.f160206f);
        g0Var.F(snsAlbumPickerUI.f160211n);
        SnsMethodCalculate.markStartTimeMs("setMPreloadItemCount", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        g0Var.f275426v = 4;
        SnsMethodCalculate.markEndTimeMs("setMPreloadItemCount", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        SnsMethodCalculate.markEndTimeMs("makeInstanceSnsListPickerAdapter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markEndTimeMs("access$makeInstanceSnsListPickerAdapter", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$mSnsAlbumPickerAdapter$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$mSnsAlbumPickerAdapter$2");
        return g0Var;
    }
}
