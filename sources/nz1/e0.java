package nz1;

import android.view.MenuItem;
import com.tencent.mm.plugin.facedetect.ui.SettingsFacePrintManagerUI;

/* loaded from: classes.dex */
public class e0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsFacePrintManagerUI f315558d;

    public e0(SettingsFacePrintManagerUI settingsFacePrintManagerUI) {
        this.f315558d = settingsFacePrintManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f315558d.finish();
        return true;
    }
}
