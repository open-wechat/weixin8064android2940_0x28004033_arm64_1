package ah;

import android.view.MenuItem;
import android.widget.PopupMenu;
import android.widget.TextView;
import java.util.List;

/* loaded from: classes11.dex */
public class e implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: a */
    public final /* synthetic */ List f3220a;

    /* renamed from: b */
    public final /* synthetic */ TextView f3221b;

    /* renamed from: c */
    public final /* synthetic */ h f3222c;

    public e(h hVar, List list, TextView textView) {
        this.f3222c = hVar;
        this.f3220a = list;
        this.f3221b = textView;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String string = menuItem.getTitle().toString();
        if (!string.contains(":")) {
            return false;
        }
        String strSubstring = string.substring(string.lastIndexOf(":") + 1);
        for (f4.d dVar : this.f3220a) {
            if (string.equals("Process :" + o.c((String) dVar.f225779b))) {
                h hVar = this.f3222c;
                hVar.f3226e.f3242d = dVar;
                this.f3221b.setText(":" + strSubstring);
                hVar.f3225d.setText(String.valueOf(hVar.f3226e.f3242d.f225778a));
            }
        }
        return false;
    }
}
