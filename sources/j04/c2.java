package j04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;

/* loaded from: classes4.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsAlbumPickerUI f275386d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(SnsAlbumPickerUI snsAlbumPickerUI) {
        super(0);
        this.f275386d = snsAlbumPickerUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsFileSaveHelper$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsFileSaveHelper$2");
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275386d;
        snsAlbumPickerUI.getClass();
        SnsMethodCalculate.markStartTimeMs("getDownLoadCallback", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        b bVar = snsAlbumPickerUI.F;
        SnsMethodCalculate.markEndTimeMs("getDownLoadCallback", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        g gVar = new g(bVar);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsFileSaveHelper$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsFileSaveHelper$2");
        return gVar;
    }
}
