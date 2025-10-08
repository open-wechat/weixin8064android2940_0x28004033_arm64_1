package ko1;

import android.content.Intent;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingTabsUI;

/* loaded from: classes10.dex */
public final class t4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanChattingBaseUI f292461d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanChattingTabsUI f292462e;

    public t4(CleanChattingBaseUI cleanChattingBaseUI, CleanChattingTabsUI cleanChattingTabsUI) {
        this.f292461d = cleanChattingBaseUI;
        this.f292462e = cleanChattingTabsUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent resultData;
        CleanChattingBaseUI cleanChattingBaseUI = this.f292461d;
        if (cleanChattingBaseUI.getResultCode() == -1 && (resultData = cleanChattingBaseUI.getResultData()) != null) {
            long longExtra = resultData.getLongExtra("tds", 0L);
            CleanChattingTabsUI cleanChattingTabsUI = this.f292462e;
            cleanChattingTabsUI.f90363e += longExtra;
            cleanChattingTabsUI.setResult(-1, new Intent().putExtra("tds", cleanChattingTabsUI.f90363e));
        }
    }
}
