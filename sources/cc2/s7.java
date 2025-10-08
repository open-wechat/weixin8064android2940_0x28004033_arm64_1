package cc2;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class s7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f22635d;

    public s7(e8 e8Var) {
        this.f22635d = e8Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        RecyclerView recyclerView;
        g4Var.clear();
        e8 e8Var = this.f22635d;
        Iterator it = e8Var.f22215p.iterator();
        while (it.hasNext()) {
            ((dc2.g) it.next()).t(g4Var);
        }
        if (g4Var.z()) {
            i6 i6Var = e8Var.f22205f;
            TextView textView = i6Var != null ? i6Var.f22332n : null;
            if (textView != null) {
                textView.setVisibility(8);
            }
            i6 i6Var2 = e8Var.f22205f;
            recyclerView = i6Var2 != null ? i6Var2.f22327i : null;
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(8);
            return;
        }
        i6 i6Var3 = e8Var.f22205f;
        TextView textView2 = i6Var3 != null ? i6Var3.f22332n : null;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        i6 i6Var4 = e8Var.f22205f;
        recyclerView = i6Var4 != null ? i6Var4.f22327i : null;
        if (recyclerView == null) {
            return;
        }
        recyclerView.setVisibility(0);
    }
}
