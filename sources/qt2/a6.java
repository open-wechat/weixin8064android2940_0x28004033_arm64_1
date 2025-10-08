package qt2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class a6 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f339727d;

    /* renamed from: f, reason: collision with root package name */
    public t5 f339729f;

    /* renamed from: g, reason: collision with root package name */
    public String f339730g;

    /* renamed from: h, reason: collision with root package name */
    public final View.OnClickListener f339731h = new w5(this);

    /* renamed from: e, reason: collision with root package name */
    public final List f339728e = new ArrayList();

    public a6(Context context) {
        this.f339727d = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f339728e;
        if (((ArrayList) list).size() == 0) {
            ((ArrayList) list).add(new ft2.j2());
        }
        return ((ArrayList) list).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((ft2.l2) ((ArrayList) this.f339728e).get(i16)).f233453a;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        boolean z16 = h3Var instanceof y5;
        List list = this.f339728e;
        if (z16) {
            ((y5) h3Var).f340102d.setText(((ft2.h2) ((ArrayList) list).get(i16)).f233422c);
            return;
        }
        if (!(h3Var instanceof x5)) {
            if (h3Var instanceof z5) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryUI", "no search result.", null);
                return;
            }
            return;
        }
        ft2.e2 e2Var = (ft2.e2) ((ArrayList) list).get(i16);
        h3Var.itemView.setOnClickListener(this.f339731h);
        h3Var.itemView.setTag(e2Var);
        ft2.f2 f2Var = e2Var.f233396h;
        int i17 = (f2Var == null || !f2Var.f233404c) ? 1 : 2;
        x5 x5Var = (x5) h3Var;
        ImageView imageView = x5Var.f340088d;
        String str = e2Var.f233395g;
        g6.c(imageView, i17, str, str, e2Var.f233394f, -1, null, f2Var != null ? f2Var.f233403b : null, 0L);
        x5Var.f340089e.setText(es2.q.c(this.f339727d, e2Var.f233392d, this.f339730g));
        x5Var.f340090f.setText(String.valueOf(e2Var.f233393e));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        Context context = this.f339727d;
        return i16 == 0 ? new y5(LayoutInflater.from(context).inflate(R.layout.co6, viewGroup, false)) : 1 == i16 ? new x5(LayoutInflater.from(context).inflate(R.layout.f45480co5, viewGroup, false)) : new z5(LayoutInflater.from(context).inflate(R.layout.co7, viewGroup, false));
    }
}
