package qt2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class s5 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f340030d;

    /* renamed from: e, reason: collision with root package name */
    public ft2.g2 f340031e;

    /* renamed from: f, reason: collision with root package name */
    public t5 f340032f;

    public s5(Context context) {
        this.f340030d = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        ft2.g2 g2Var = this.f340031e;
        if (g2Var == null) {
            return 0;
        }
        return g2Var.f233410b.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        r5 r5Var = (r5) h3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryUI", "CategoryAlbumAdapter onBindViewHolder: %d.", Integer.valueOf(i16));
        ft2.g2 g2Var = this.f340031e;
        if (g2Var != null) {
            ft2.h2 h2Var = (ft2.h2) g2Var.f233409a.get(i16);
            r5Var.f340006d.setText(h2Var.f233422c);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryUI", "category id: %s, category name: %s.", h2Var.f233421b, h2Var.f233422c);
            List list = (List) this.f340031e.f233410b.get(h2Var);
            if (x8.L0(list)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SmartGalleryUI", "album info list invalid.", null);
                return;
            }
            int size = list.size();
            Context context = this.f340030d;
            GridLayoutManager gridLayoutManager = size > 4 ? new GridLayoutManager(context, 2, 0, false) : new GridLayoutManager(context, 1, 0, false);
            RecyclerView recyclerView = r5Var.f340007e;
            recyclerView.setLayoutManager(gridLayoutManager);
            q5 q5Var = new q5(context);
            t5 t5Var = this.f340032f;
            if (t5Var != null) {
                q5Var.f339989f = t5Var;
            }
            recyclerView.setAdapter(q5Var);
            ArrayList arrayList = (ArrayList) q5Var.f339988e;
            arrayList.clear();
            arrayList.addAll(list);
            q5Var.notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new r5(LayoutInflater.from(this.f340030d).inflate(R.layout.f45478co3, viewGroup, false));
    }
}
