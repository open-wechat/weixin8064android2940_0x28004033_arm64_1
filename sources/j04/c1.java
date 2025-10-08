package j04;

import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;

/* loaded from: classes4.dex */
public final class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsAlbumPickerUI f275385d;

    public c1(SnsAlbumPickerUI snsAlbumPickerUI) {
        this.f275385d = snsAlbumPickerUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$fetchNextPageRemoteSnsAlbumData$1");
        int i16 = SnsAlbumPickerUI.I;
        SnsMethodCalculate.markStartTimeMs("access$setMIsDataFetching$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275385d;
        snsAlbumPickerUI.f160208h = true;
        SnsMethodCalculate.markEndTimeMs("access$setMIsDataFetching$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("access$getMSnsServer$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        d6 d6Var = snsAlbumPickerUI.f160209i;
        SnsMethodCalculate.markEndTimeMs("access$getMSnsServer$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        if (d6Var != null) {
            int iA7 = snsAlbumPickerUI.a7();
            SnsMethodCalculate.markStartTimeMs("access$getMUserName$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            String str = snsAlbumPickerUI.f160211n;
            SnsMethodCalculate.markEndTimeMs("access$getMUserName$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            SnsMethodCalculate.markStartTimeMs("access$getMUserName$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            String str2 = snsAlbumPickerUI.f160211n;
            SnsMethodCalculate.markEndTimeMs("access$getMUserName$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            SnsMethodCalculate.markStartTimeMs("access$getMSelfName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            String strV6 = snsAlbumPickerUI.V6();
            SnsMethodCalculate.markEndTimeMs("access$getMSelfName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            boolean zB = kotlin.jvm.internal.o.b(str2, strV6);
            SnsMethodCalculate.markStartTimeMs("access$getMUserName$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            String str3 = snsAlbumPickerUI.f160211n;
            SnsMethodCalculate.markEndTimeMs("access$getMUserName$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            SnsMethodCalculate.markStartTimeMs("access$getMSelfName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            String strV62 = snsAlbumPickerUI.V6();
            SnsMethodCalculate.markEndTimeMs("access$getMSelfName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            boolean zB2 = kotlin.jvm.internal.o.b(str3, strV62);
            SnsMethodCalculate.markStartTimeMs("access$getMSnsSource$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            SnsMethodCalculate.markEndTimeMs("access$getMSnsSource$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            d6Var.f(iA7, str, zB, zB2, 0);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$fetchNextPageRemoteSnsAlbumData$1");
    }
}
