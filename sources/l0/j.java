package l0;

import android.os.SystemClock;
import android.view.MenuItem;
import androidx.appcompat.widget.m1;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class j implements m1 {

    /* renamed from: d */
    public final /* synthetic */ l f294887d;

    public j(l lVar) {
        this.f294887d = lVar;
    }

    @Override // androidx.appcompat.widget.m1
    public void a(r rVar, MenuItem menuItem) {
        this.f294887d.f294896m.removeCallbacksAndMessages(rVar);
    }

    @Override // androidx.appcompat.widget.m1
    public void b(r rVar, MenuItem menuItem) {
        l lVar = this.f294887d;
        lVar.f294896m.removeCallbacksAndMessages(null);
        int size = ((ArrayList) lVar.f294898o).size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                i16 = -1;
                break;
            } else if (rVar == ((k) ((ArrayList) lVar.f294898o).get(i16)).f294889b) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 == -1) {
            return;
        }
        int i17 = i16 + 1;
        lVar.f294896m.postAtTime(new i(this, i17 < ((ArrayList) lVar.f294898o).size() ? (k) ((ArrayList) lVar.f294898o).get(i17) : null, menuItem, rVar), rVar, SystemClock.uptimeMillis() + 200);
    }
}
