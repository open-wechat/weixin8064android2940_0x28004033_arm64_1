package ch;

import android.view.MenuItem;
import android.widget.PopupMenu;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsActivity;

/* loaded from: classes11.dex */
public class a implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f23718a;

    public a(b bVar) {
        this.f23718a = bVar;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String string = menuItem.getTitle().toString();
        if (string.contains(":")) {
            String strSubstring = string.substring(string.lastIndexOf(":") + 1);
            b bVar = this.f23718a;
            bVar.f23720e.f23721a.setText(":" + strSubstring);
            c cVar = bVar.f23720e;
            y yVar = cVar.f23722b.f34035e;
            yVar.f23770e = strSubstring;
            yVar.f23769d = 0;
            yVar.f23768c.post(new w(yVar));
            cVar.f23722b.f34035e.b();
            BatteryStatsActivity.F6(cVar.f23722b, 0);
        }
        return false;
    }
}
