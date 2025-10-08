package j04;

import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;

/* loaded from: classes4.dex */
public final class r1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsAlbumPickerUI f275469d;

    public r1(SnsAlbumPickerUI snsAlbumPickerUI) {
        this.f275469d = snsAlbumPickerUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initSnsAlbumRecyclerView$firstPageLoadRunnable$1");
        int i16 = SnsAlbumPickerUI.I;
        SnsMethodCalculate.markStartTimeMs("access$getMIsFinishing$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275469d;
        boolean z16 = snsAlbumPickerUI.f160207g;
        SnsMethodCalculate.markEndTimeMs("access$getMIsFinishing$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initSnsAlbumRecyclerView$firstPageLoadRunnable$1");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$fetchFirstPageRemoteSnsAlbumData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        snsAlbumPickerUI.getClass();
        SnsMethodCalculate.markStartTimeMs("fetchFirstPageRemoteSnsAlbumData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        d6 d6Var = snsAlbumPickerUI.f160209i;
        if (d6Var != null) {
            d6Var.w(snsAlbumPickerUI.a7(), snsAlbumPickerUI.f160211n, snsAlbumPickerUI.G);
        }
        d6 d6Var2 = snsAlbumPickerUI.f160209i;
        if (d6Var2 != null) {
            int iA7 = snsAlbumPickerUI.a7();
            String str = snsAlbumPickerUI.f160211n;
            d6Var2.e(iA7, str, kotlin.jvm.internal.o.b(str, snsAlbumPickerUI.V6()), kotlin.jvm.internal.o.b(snsAlbumPickerUI.f160211n, snsAlbumPickerUI.V6()), 0);
        }
        SnsMethodCalculate.markEndTimeMs("fetchFirstPageRemoteSnsAlbumData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markEndTimeMs("access$fetchFirstPageRemoteSnsAlbumData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initSnsAlbumRecyclerView$firstPageLoadRunnable$1");
    }
}
