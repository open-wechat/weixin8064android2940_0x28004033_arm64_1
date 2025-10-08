package j04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMNumberCheckbox;

/* loaded from: classes4.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f275478d;

    /* renamed from: e */
    public final /* synthetic */ int f275479e;

    public u(x xVar, int i16) {
        this.f275478d = xVar;
        this.f275479e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder$onBind$3");
        MMNumberCheckbox mMNumberCheckboxH = this.f275478d.h();
        int i16 = this.f275479e;
        x8.q(mMNumberCheckboxH, i16, i16, i16, i16);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder$onBind$3");
    }
}
