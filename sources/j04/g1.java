package j04;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class g1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsAlbumPickerUI f275428d;

    public g1(SnsAlbumPickerUI snsAlbumPickerUI) {
        this.f275428d = snsAlbumPickerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initActionBar$1");
        kotlin.jvm.internal.o.g(it, "it");
        this.f275428d.onBackPressed();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initActionBar$1");
        return true;
    }
}
